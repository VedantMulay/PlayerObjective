package lol.vedant.playerobjective.objective.task;

import lol.vedant.playerobjective.objective.ObjectiveType;
import org.bukkit.configuration.ConfigurationSection;

public abstract class Task {


    private final String name;
    private final String description;
    private final ObjectiveType type;


    public Task(ConfigurationSection config) {
        this.name = config.getString("name");
        this.description = config.getString("description");
        this.type = ObjectiveType.valueOf(config.getString("type"));
    }
}
