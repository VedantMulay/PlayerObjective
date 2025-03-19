package lol.vedant.playerobjective.objective;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.objective.task.*;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class ObjectiveManager {

    private final PlayerObjective plugin;

    public ObjectiveManager(PlayerObjective plugin) {
        this.plugin = plugin;
    }

    public void load() {
        File dir = new File(plugin.getDataFolder() + "/objectives");
        File[] objs = dir.listFiles();

        for (File obj : objs) {
            YamlConfiguration config = YamlConfiguration.loadConfiguration(obj);
            Objective objective = new Objective(config);
            ConfigurationSection tasks = config.getConfigurationSection("tasks");

            for (String key : tasks.getKeys(false)) {
                ConfigurationSection task = tasks.getConfigurationSection(key);
                TaskType type = TaskType.valueOf(task.getString("type"));
                switch(type) {
                    case BLOCK_BREAK:
                        objective.taskList.put(key, new BlockBreakTask(task));
                    case BLOCK_PLACE:
                        objective.taskList.put(key, new BlockPlaceTask(task));
                    case MESSAGE_SEND:
                        objective.taskList.put(key, new MessageSendTask(task));
                    case LOCATION_REACH:
                        objective.taskList.put(key, new LocationReachTask(task));
                }
            }
        }
    }

}
