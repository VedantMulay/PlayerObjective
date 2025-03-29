package lol.vedant.playerobjective.objective.task;

import org.bukkit.configuration.ConfigurationSection;

import java.util.List;

public class Task {

    private int id;
    private final String name;
    private final String description;
    private final TaskType type;
    private final List<String> completeAction;

    public Task(ConfigurationSection config) {
        this.name = config.getString("name");
        this.description = config.getString("description");
        this.type = TaskType.valueOf(config.getString("type"));
        this.completeAction = config.getStringList("action");
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public TaskType getType() {
        return type;
    }

    public List<String> getCompleteAction() {
        return completeAction;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
