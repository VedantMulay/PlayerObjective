/*
Credits: https://github.com/andrei1058/BedWars1058/
*/

package lol.vedant.playerobjective.config;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class ConfigManager {

    private YamlConfiguration yml;
    private File config;
    private String name;
    private boolean firstTime = false;

    public ConfigManager(JavaPlugin plugin, String name, String dir) {
        File di = new File(dir);

        if(!di.exists()) {
            if(!di.mkdirs()) {
                plugin.getLogger().severe("Could not create file: " + di.getPath());
                return;
            }
        }

        config = new File(dir, name + ".yml");
        if (!config.exists()) {
            firstTime = true;
            plugin.getLogger().info("Creating " + config.getPath());
            try {
                if (!config.createNewFile()) {
                    plugin.getLogger().severe("Could not create " + config.getPath());
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            yml = YamlConfiguration.loadConfiguration(config);
            yml.options().copyDefaults(true);
            this.name = name;
        }
    }

    public void reload() {
        yml = YamlConfiguration.loadConfiguration(config);
    }

    public void set(String path, Object value) {
        yml.set(path, value);
        save();
    }

    public YamlConfiguration getYml() {
        return yml;
    }

    public List<String> getList(String path) {
        return yml.getStringList(path).stream().map(s -> s.replace("&", "§")).collect(Collectors.toList());
    }

    public boolean getBoolean(String path) {
        return yml.getBoolean(path);
    }

    public int getInt(String path) {
        return yml.getInt(path);
    }

    public double getDouble(String path) {
        return yml.getDouble(path);
    }

    public String getString(String path) {
        return yml.getString(path);
    }

    public void save() {
        try {
            yml.save(config);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
