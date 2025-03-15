package lol.vedant.playerobjective.objective;

import lol.vedant.playerobjective.action.Action;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Objective {

    private String name;
    private String description;
    private Action action;
    private Map<String, Task> taskList = new HashMap<>();

    public Objective(ConfigurationSection config) {
        this.name = config.getString("name");
        this.description = config.getString("description");
        //Init the action variable
    }

    public Map<String, Task> getTaskList() {
        return taskList;
    }

    public Task getTask(String id) {
        return taskList.get(id);
    }
}
