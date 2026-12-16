package ruge.onlinetime

import org.bukkit.Bukkit
import ruge.onlinetime.database.OnlineTimeStore
import taboolib.common.platform.Plugin
import taboolib.common.platform.function.submit
import taboolib.common.platform.service.PlatformExecutor.PlatformTask
import taboolib.module.configuration.Config
import taboolib.module.configuration.ConfigFile
import java.util.UUID

object OnlineTime : Plugin() {

    @Config("config.yml")
    lateinit var config: ConfigFile

    @Volatile
    private var tracker: OnlineTimeTracker? = null

    private var samplingTask: PlatformTask? = null

    override fun onActive() {
        val activeTracker = OnlineTimeTracker(OnlineTimeStore.open(), Bukkit.getLogger())
        tracker = activeTracker
        samplingTask = submit(delay = 20, period = 20) {
            activeTracker.sample(Bukkit.getOnlinePlayers().mapTo(HashSet()) { it.uniqueId })
        }
    }

    override fun onDisable() {
        samplingTask?.cancel()
        samplingTask = null
        val activeTracker = tracker
        tracker = null
        activeTracker?.close()
    }

    internal fun todaySeconds(uuid: UUID): Int? = tracker?.todaySeconds(uuid)
}
