package lol.vedant.playerobjective.objective.task;

import org.bukkit.configuration.ConfigurationSection;


public class MessageSendTask extends Task {

    private final String message;

    public MessageSendTask(ConfigurationSection config) {
        super(config);
        this.message = config.getString("message");
    }

    public String getMessage() {
        return message;
    }
}
