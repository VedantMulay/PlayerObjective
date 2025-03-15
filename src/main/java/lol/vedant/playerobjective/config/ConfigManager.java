package lol.vedant.playerobjective.config;

import lol.vedant.playerobjective.PlayerObjective;

public class ConfigManager {

    private PlayerObjective plugin;
    private Config config;
    private Config messages;

    public ConfigManager(PlayerObjective plugin) {
        this.plugin = plugin;

        config = new Config(plugin, "config.yml");
        config.checkDefaults("config.yml");
        messages = new Config(plugin , "messages.yml");
        messages.checkDefaults("messages.yml");
    }


    public Config getConfig() {
        return  config;
    }

    public Config getMessages() {
        return messages;
    }
}
