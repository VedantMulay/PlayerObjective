package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.TaskCompleteEvent;
import lol.vedant.playerobjective.objective.task.LocationReachTask;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class LocationReachListener implements Listener {

    PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent e) {
        Player player = e.getPlayer();
        Location location = e.getTo();

        // Get the current task for the player
        Object playerTask = plugin.getObjectiveTracker().getCurrentTask(player);

        if (playerTask instanceof LocationReachTask) {
            LocationReachTask task = (LocationReachTask) playerTask;

            Location locationPoint = task.getLocation();
            int triggerRadius = task.getTriggerRadius();

            double distanceSquared = location.distanceSquared(locationPoint);
            double triggerRadiusSquared = triggerRadius * triggerRadius;

            if (distanceSquared <= triggerRadiusSquared) {
                Task nextTask = plugin.getObjectiveTracker().getNextTask(player);
                boolean hasNextTask = nextTask == null;
                Bukkit.getServer().getPluginManager().callEvent(new TaskCompleteEvent(player, task, nextTask, hasNextTask));

            }
        }
    }
}
