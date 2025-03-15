package lol.vedant.playerobjective;

import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerObjective extends JavaPlugin {

    public static PlayerObjective instance;

    @Override
    public void onEnable() {
        instance = this;

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
