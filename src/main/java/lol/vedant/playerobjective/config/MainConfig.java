package lol.vedant.playerobjective.config;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class MainConfig extends ConfigManager {

    public MainConfig(JavaPlugin plugin, String name, String dir) {
        super(plugin, name, dir);
        YamlConfiguration yml = getYml();

        yml.addDefault(Config.ENABLE_BSTATS, true);
        yml.options().copyDefaults(true);
        save();
    }



}
