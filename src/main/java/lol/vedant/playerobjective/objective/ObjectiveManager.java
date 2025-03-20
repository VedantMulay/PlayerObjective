package lol.vedant.playerobjective.objective;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.objective.task.*;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ObjectiveManager {

    private final PlayerObjective plugin;
    public Map<String, Objective> loadedObjectives = new HashMap<>();

    public ObjectiveManager(PlayerObjective plugin) {
        this.plugin = plugin;
    }

    public void load() {
        File dir = new File(plugin.getDataFolder(), "objectives");
        File[] objs = dir.listFiles();

        if(objs == null) {
            return;
        }

        for (File obj : objs) {
            YamlConfiguration config = YamlConfiguration.loadConfiguration(obj);
            Objective objective = new Objective(config);
            ConfigurationSection tasks = config.getConfigurationSection("tasks");
            int taskCounter = 0;
            for (String key : tasks.getKeys(false)) {

                ConfigurationSection task = tasks.getConfigurationSection(key);
                TaskType type = TaskType.valueOf(task.getString("type"));
                switch(type) {
                    case BLOCK_BREAK:
                        objective.taskList.put(taskCounter, new BlockBreakTask(task));
                        break;
                    case BLOCK_PLACE:
                        objective.taskList.put(taskCounter, new BlockPlaceTask(task));
                        break;
                    case MESSAGE_SEND:
                        objective.taskList.put(taskCounter, new MessageSendTask(task));
                        break;
                    case LOCATION_REACH:
                        objective.taskList.put(taskCounter, new LocationReachTask(task));
                        break;
                }
                taskCounter++;
            }

            objective.setTaskAmount(taskCounter);
            String id = obj.getName().replace(".yml", "");
            plugin.getLogger().info("Loaded Objective with ID: " + id);
            loadedObjectives.put(id, objective);
        }
    }

    public Objective getObjective(String id) {
        return loadedObjectives.get(id);
    }

}
