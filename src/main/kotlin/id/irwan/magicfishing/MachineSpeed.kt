package id.irwan.magicfishing

import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import java.io.File

/**
 * Base times of the machines. The speed of a machine is set in `machine-speed.yml` of the Slimefun fork
 * (or with `/sf tick speed`), see [SpeedHook]: a multiplier, 1 = the base time, 2 = twice as fast.
 * The base time never changes the item: the lore always shows it.
 */
object MachineSpeed {

    /** Base time in real seconds at speed 1, per machine id. */
    val BASE_SECONDS: Map<String, Double> = linkedMapOf(
        "MF_FISH_REFINERY_1" to 15.0,
        "MF_FISH_REFINERY_2" to 10.0,
        "MF_FISH_REFINERY_3" to 5.0,
        "MF_MAGIC_AQUARIUM" to 180.0
    )

    fun baseSeconds(id: String): Double = BASE_SECONDS[id] ?: 1.0

    /**
     * Registers the machines in machine-speed.yml, moves the speed values of the old speed.yml there (once) and
     * removes the old config.yml option machines.<id>.seconds-per-output.
     */
    fun load(plugin: MagicFishing, mainConfig: FileConfiguration) {
        for (id in BASE_SECONDS.keys) {
            mainConfig.set("machines.$id.seconds-per-output", null)
            SpeedHook.register(id)
        }

        val old = File(plugin.dataFolder, "speed.yml")
        if (!old.exists()) return
        val cfg = YamlConfiguration.loadConfiguration(old)
        var moved = 0
        for (id in BASE_SECONDS.keys) {
            val raw = cfg.get(id)
            val speed = (raw as? Number)?.toDouble() ?: raw?.toString()?.toDoubleOrNull() ?: continue
            // keep a value which was already set in machine-speed.yml
            if (speed > 0.0 && speed.isFinite() && speed != 1.0 && SpeedHook.multiplier(id) == 1.0 &&
                SpeedHook.setMultiplier(id, speed)
            ) {
                moved++
            }
        }
        if (old.renameTo(File(plugin.dataFolder, "speed.yml.old"))) {
            plugin.logger.info(
                "speed.yml is replaced by machine-speed.yml of Slimefun ($moved speeds moved, " +
                    "the old file was renamed to speed.yml.old). Use /sf tick speed to change the speed."
            )
        }
    }

    /** "2" for whole numbers, "1.5" / "2.25" otherwise. */
    fun format(value: Double): String =
        if (value == Math.rint(value)) value.toLong().toString()
        else String.format(java.util.Locale.ROOT, "%.2f", value).trimEnd('0').trimEnd('.')
}
