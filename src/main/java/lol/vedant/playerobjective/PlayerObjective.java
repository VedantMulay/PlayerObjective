package lol.vedant.playerobjective;


import co.aikar.commands.BukkitCommandManager;
import lol.vedant.playerobjective.action.ActionManager;
import lol.vedant.playerobjective.command.ObjectiveStartCommand;
import lol.vedant.playerobjective.command.debug.DebugCommand;
import lol.vedant.playerobjective.lib.DependencyManager;
import lol.vedant.playerobjective.listener.ObjectiveListener;
import lol.vedant.playerobjective.listener.task.*;
import lol.vedant.playerobjective.objective.ObjectiveManager;
import lol.vedant.playerobjective.objective.tracker.ObjectiveTracker;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerObjective extends JavaPlugin {

    public DependencyManager dependencyManager;
    public BukkitCommandManager commandManager;
    public static PlayerObjective instance;
    public ObjectiveManager objectiveManager;
    public ObjectiveTracker objectiveTracker;
    public ActionManager actionManager;


    @Override
    public void onEnable() {
        instance = this;
        commandManager = new BukkitCommandManager(this);
        actionManager = new ActionManager(this);
        registerCommand();

        getLogger().info("Registering Events...");
        registerEvents(
                new BlockBreakListener(),
                new BlockPlaceListener(),
                new LocationReachListener(),
                new MessageSendListener(),
                new TaskCompleteListener(),
                new ObjectiveListener()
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


    public void registerCommand() {
        commandManager.registerCommand(new ObjectiveStartCommand());
        commandManager.registerCommand(new DebugCommand());
    }

    public ActionManager getActionManager() {
        return actionManager;
    }
}
