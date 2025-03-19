package lol.vedant.playerobjective.objective.task;

import org.bukkit.configuration.ConfigurationSection;

import java.util.List;

public class MessageSendTask extends Task {

    private final String message;

    public MessageSendTask(ConfigurationSection config) {
        super(config);
        this.message = config.getString("message");
    }


}
