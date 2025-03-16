package lol.vedant.playerobjective;

import lol.vedant.playerobjective.lib.DependencyManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerObjective extends JavaPlugin {

    public static PlayerObjective instance;
    private DependencyManager dependencyManager;

    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("Installing Plugin Dependencies...");
        dependencyManager = new DependencyManager(this);
        dependencyManager.installDependencies();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
