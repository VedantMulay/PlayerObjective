package lol.vedant.playerobjective.config;


import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    JavaPlugin plugin;

    private Path file;

    private Path dir;

    private YamlConfiguration yaml;

    public Config(JavaPlugin plugin, String name) {
        this.plugin = plugin;

        dir = plugin.getDataFolder().toPath();

        if (!Files.exists(dir)) {
            try {
                dir = Files.createDirectory(dir);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        plugin.saveResource(name, false);

        file = dir.resolve(name);

        yaml = new YamlConfiguration();

        try {
            yaml.load(file.toString());
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    public void checkDefaults(String name) {
        InputStream defaultConfigStream = plugin.getResource(name);
        if (defaultConfigStream != null) {
            YamlConfiguration defaultConfig = YamlConfiguration.loadConfiguration(new InputStreamReader(defaultConfigStream));

            for (String key : defaultConfig.getKeys(true)) {
                if (!yaml.contains(key)) {
                    yaml.set(key, defaultConfig.get(key));
                }
            }
            save();
        } else {
            plugin.getLogger().warning("Unable to find default configuration file: " + name);
        }
    }

    public void save() {
        try {
            yaml.save(file.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public YamlConfiguration getYaml() {
        return yaml;
    }

    public void reload() {
        try {
            yaml.load(file.toString());
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    public Path getDataPath() {
        return dir;
    }
}