package lol.vedant.playerobjective;

import lol.vedant.playerobjective.lib.DependencyManager;
import lol.vedant.playerobjective.listener.task.BlockBreakListener;
import lol.vedant.playerobjective.listener.task.BlockPlaceListener;
import lol.vedant.playerobjective.listener.task.LocationReachListener;
import lol.vedant.playerobjective.listener.task.MessageSendListener;
import lol.vedant.playerobjective.objective.ObjectiveManager;
import lol.vedant.playerobjective.objective.tracker.ObjectiveTracker;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerObjective extends JavaPlugin {

    public static PlayerObjective instance;
    public DependencyManager dependencyManager;
    public ObjectiveManager objectiveManager;
    public ObjectiveTracker objectiveTracker;

    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("Installing Plugin Dependencies...");
        dependencyManager = new DependencyManager(this);
        dependencyManager.installDependencies();

        getLogger().info("Registering Events...");
        registerEvents(
                new BlockBreakListener(),
                new BlockPlaceListener(),
                new LocationReachListener(),
                new MessageSendListener()
        );

        getLogger().info("Loading Objectives...");
        objectiveManager = new ObjectiveManager(this);
        objectiveManager.load();
        objectiveTracker = new ObjectiveTracker();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public ObjectiveManager getObjectiveManager() {
        return objectiveManager;
    }

    public ObjectiveTracker getObjectiveTracker() {
        return objectiveTracker;
    }

    public void registerEvents(Listener... listeners) {
        for (Listener listener: listeners) {
            Bukkit.getPluginManager().registerEvents(listener, this);
        }
    }
}
