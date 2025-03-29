package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.TaskCompleteEvent;
import lol.vedant.playerobjective.objective.task.BlockPlaceTask;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class BlockPlaceListener implements Listener {

    PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onPlayerBlockPlace(BlockPlaceEvent e) {
        Player player = e.getPlayer();
        Object playerTask = plugin.getObjectiveTracker().getCurrentTask(player);
        Material block = e.getBlock().getType();


        if(playerTask instanceof BlockPlaceTask) {
            BlockPlaceTask task = (BlockPlaceTask) playerTask;
            if(task.getMaterial().equals(block)) {
                task.setAchievedAmount(task.getAchievedAmount() + 1);
                plugin.getObjectiveTracker().setCurrentTask(player, task);
                plugin.getObjectiveTracker().getCurrentObjective(player).getTaskList().replace(task.getId(), task);

            }

            if(task.getAmount() <= task.getAchievedAmount()) {
                Task nextTask = plugin.getObjectiveTracker().getNextTask(player);
                boolean hasNextTask = nextTask == null;
                Bukkit.getServer().getPluginManager().callEvent(new TaskCompleteEvent(player, task, nextTask, hasNextTask));
            }

        }


    }

}
