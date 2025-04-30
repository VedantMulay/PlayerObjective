package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.ObjectiveCompleteEvent;
import lol.vedant.playerobjective.event.TaskCompleteEvent;
import lol.vedant.playerobjective.objective.task.Task;
import lol.vedant.playerobjective.objective.tracker.ObjectiveTracker;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class TaskCompleteListener implements Listener {

    private PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onTaskComplete(TaskCompleteEvent e) {
        Player player = e.getPlayer();
        Task currentTask = e.getTask();

        //No next task then objective has been completed
        if(e.getNextTask() == null) {
            plugin.getActionManager().executeActions(player, currentTask.getCompleteAction());
            Bukkit.getServer().getPluginManager().callEvent(new ObjectiveCompleteEvent(player, plugin.getObjectiveTracker().getCurrentObjective(player)));
            plugin.getObjectiveTracker().clearCurrentObjective(player);

            return;
        }

        plugin.getObjectiveTracker().setCurrentTask(player, e.getNextTask());
        plugin.getActionManager().executeActions(player, currentTask.getCompleteAction());
    }


}
