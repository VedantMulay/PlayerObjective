package lol.vedant.playerobjective.objective;

import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Objective {

    private final String name;
    private final String description;
    public final List<String> action;
    public Map<Integer, Task> taskList = new HashMap<>();
    public int taskAmount = 0;

    public Objective(ConfigurationSection config) {
        this.name = config.getString("name");
        this.description = config.getString("description");
        this.action = config.getStringList("action");
    }

    public Map<Integer, Task> getTaskList() {
        return taskList;
    }

    public Task getTask(String id) {
        return taskList.get(id);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getAction() {
        return action;
    }

    public void setTaskAmount(int taskAmount) {
        this.taskAmount = taskAmount;
    }
}
