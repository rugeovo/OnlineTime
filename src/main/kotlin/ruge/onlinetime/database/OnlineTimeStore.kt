package ruge.onlinetime.database

import ruge.onlinetime.PlayerDay
import taboolib.expansion.persistentContainer
import java.sql.Connection
import java.sql.SQLException
import javax.sql.DataSource

internal class OnlineTimeStore private constructor(
    private val source: DataSource,
    private val tableName: String,
    private val mysql: Boolean,
    private val closeContainer: () -> Unit
) : AutoCloseable {

    // Keep the ORM schema compatible with tables created by earlier releases.
    private data class OnlineTimeRow(val uuid: String, val time: String, val second: Int)

    private val table = tableName.split('.').joinToString(".") { identifier(it) }
    private val uuid = identifier("uuid")
    private val time = identifier("time")
    private val second = identifier("second")

    fun addSeconds(batch: Map<PlayerDay, Int>): Map<PlayerDay, Int> {
        var commitAttempted = false
        try {
            return source.connection.use { connection ->
                connection.autoCommit = false
                try {
                    val totals = mutableMapOf<PlayerDay, Int>()
                    batch.keys.groupBy { it.date }.toSortedMap().values.forEach { day ->
                        day.sortedBy { it.uuid }.chunked(BATCH_SIZE).forEach { keys ->
                            increment(connection, keys, batch)
                            readTotals(connection, keys, totals)
                        }
                    }
                    commitAttempted = true
                    connection.commit()
                    totals
                } catch (exception: Exception) {
                    try {
                        connection.rollback()
                    } catch (rollback: SQLException) {
                        exception.addSuppressed(rollback)
                    }
                    throw exception
                }
            }
        } catch (exception: Exception) {
            if (commitAttempted) throw UncertainCommitException(exception)
            throw exception
        }
    }

    private fun increment(connection: Connection, keys: List<PlayerDay>, batch: Map<PlayerDay, Int>) {
        val values = keys.joinToString(",") { "(?, ?, ?)" }
        val update = if (mysql) {
            "ON DUPLICATE KEY UPDATE $second = $second + VALUES($second)"
        } else {
            val tablePart = identifier(tableName.substringAfterLast('.'))
            "ON CONFLICT ($uuid, $time) DO UPDATE SET $second = $tablePart.$second + excluded.$second"
        }
        connection.prepareStatement("INSERT INTO $table ($uuid, $time, $second) VALUES $values $update").use { statement ->
            keys.forEachIndexed { index, key ->
                statement.setString(index * 3 + 1, key.uuid.toString())
                statement.setString(index * 3 + 2, key.date.toString())
                statement.setInt(index * 3 + 3, batch.getValue(key))
            }
            statement.executeUpdate()
        }
    }

    private fun readTotals(connection: Connection, keys: List<PlayerDay>, totals: MutableMap<PlayerDay, Int>) {
        val uuids = keys.associateBy { it.uuid.toString() }
        val placeholders = keys.joinToString(",") { "?" }
        val sql = "SELECT $uuid, $second FROM $table WHERE $time = ? AND $uuid IN ($placeholders)"
        connection.prepareStatement(sql).use { statement ->
            statement.setString(1, keys.first().date.toString())
            uuids.keys.forEachIndexed { index, value -> statement.setString(index + 2, value) }
            statement.executeQuery().use { rows ->
                while (rows.next()) {
                    totals[uuids.getValue(rows.getString(1))] = rows.getInt(2)
                }
            }
        }
    }

    private fun ensureUniquePlayerDay(connection: Connection) {
        val index = identifier("${tableName.substringAfterLast('.')}_uuid_time")
        if (mysql && hasPlayerDayIndex(connection)) return
        val ifMissing = if (mysql) "" else " IF NOT EXISTS"
        try {
            connection.createStatement().use {
                it.executeUpdate("CREATE UNIQUE INDEX$ifMissing $index ON $table ($uuid, $time)")
            }
        } catch (exception: SQLException) {
            // Another child server may have created the index since the metadata check.
            if (mysql && exception.errorCode == 1061 && hasPlayerDayIndex(connection)) return
            throw SQLException("Could not create the unique (uuid, time) index on $table. Check index permissions and duplicate player-day rows.", exception)
        }
    }

    private fun hasPlayerDayIndex(connection: Connection): Boolean {
        val indexes = mutableMapOf<String, MutableList<String>>()
        connection.metaData.getIndexInfo(connection.catalog, null, tableName, true, false).use { rows ->
            while (rows.next()) {
                val name = rows.getString("INDEX_NAME") ?: continue
                val column = rows.getString("COLUMN_NAME") ?: continue
                indexes.getOrPut(name) { mutableListOf() }.add(column)
            }
        }
        return indexes.values.any { it.size == 2 && it.toSet() == setOf("uuid", "time") }
    }

    private fun identifier(value: String): String {
        val quote = if (mysql) "`" else "\""
        return quote + value.replace(quote, quote + quote) + quote
    }

    override fun close() = closeContainer()

    companion object {
        private const val TABLE_NAME = "onlineTime"
        private const val BATCH_SIZE = 250

        fun open(): OnlineTimeStore {
            val container = persistentContainer { new<OnlineTimeRow>(TABLE_NAME) }
            try {
                val operator = container[TABLE_NAME]
                return operator.dataSource.connection.use { connection ->
                    val product = connection.metaData.databaseProductName
                    val mysql = product.equals("MySQL", true) || product.equals("MariaDB", true)
                    OnlineTimeStore(operator.dataSource, operator.table.name, mysql, container::close).also {
                        it.ensureUniquePlayerDay(connection)
                    }
                }
            } catch (exception: Exception) {
                try {
                    container.close()
                } catch (close: Exception) {
                    exception.addSuppressed(close)
                }
                throw exception
            }
        }
    }
}

internal class UncertainCommitException(cause: Exception) : Exception(cause)
