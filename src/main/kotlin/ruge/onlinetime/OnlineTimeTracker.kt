package ruge.onlinetime

import ruge.onlinetime.database.OnlineTimeStore
import ruge.onlinetime.database.UncertainCommitException
import java.time.LocalDate
import java.time.ZoneId
import java.util.UUID
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.logging.Level
import java.util.logging.Logger

internal data class PlayerDay(val date: LocalDate, val uuid: UUID)

internal class OnlineTimeTracker(
    private val store: OnlineTimeStore,
    private val logger: Logger
) : AutoCloseable {

    private val lock = Any()
    private var pending = HashMap<PlayerDay, Int>()

    @Volatile
    private var online = emptySet<UUID>()

    @Volatile
    private var committed = emptyMap<PlayerDay, Int>()

    private var flushFailed = false
    private val writer = Executors.newSingleThreadScheduledExecutor { task ->
        Thread(task, "OnlineTime database writer").apply { isDaemon = true }
    }
    private val periodicFlush = writer.scheduleWithFixedDelay(::flush, 1, 1, TimeUnit.SECONDS)

    fun sample(players: Set<UUID>) {
        online = players
        val date = LocalDate.now(TIME_ZONE)
        synchronized(lock) {
            players.forEach { pending.merge(PlayerDay(date, it), 1, Int::plus) }
        }
        if (players.isEmpty()) committed = emptyMap()
    }

    fun todaySeconds(uuid: UUID): Int? {
        if (uuid !in online) return null
        return committed[PlayerDay(LocalDate.now(TIME_ZONE), uuid)]
    }

    private fun flush() {
        val batch = synchronized(lock) {
            if (pending.isEmpty()) return
            pending.also { pending = HashMap() }
        }
        try {
            val totals = store.addSeconds(batch)
            val date = LocalDate.now(TIME_ZONE)
            val players = online
            committed = totals.filterKeys { it.date == date && it.uuid in players }
            flushFailed = false
        } catch (exception: UncertainCommitException) {
            logger.log(Level.SEVERE, "[OnlineTime] Database commit outcome is unknown. The batch will not be replayed.", exception)
        } catch (exception: Exception) {
            synchronized(lock) {
                batch.forEach { (key, seconds) -> pending.merge(key, seconds, Int::plus) }
            }
            if (!flushFailed) {
                logger.log(Level.WARNING, "[OnlineTime] Could not save online time. Retrying pending samples.", exception)
            }
            flushFailed = true
        }
    }

    override fun close() {
        periodicFlush.cancel(false)
        val lastFlush = writer.submit {
            try {
                flush()
                synchronized(lock) {
                    if (pending.isNotEmpty()) {
                        logger.warning("[OnlineTime] Pending online time could not be saved before shutdown.")
                    }
                }
            } finally {
                store.close()
            }
        }
        writer.shutdown()
        try {
            lastFlush.get(5, TimeUnit.SECONDS)
        } catch (exception: InterruptedException) {
            Thread.currentThread().interrupt()
            logger.warning("[OnlineTime] Interrupted while waiting for the final database write.")
        } catch (exception: Exception) {
            logger.log(Level.WARNING, "[OnlineTime] Could not confirm completion of the final database write.", exception)
        }
    }

    private companion object {
        val TIME_ZONE: ZoneId = ZoneId.of("Asia/Shanghai")
    }
}
