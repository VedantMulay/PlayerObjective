package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.ObjectiveStartEvent;
import lol.vedant.playerobjective.event.TaskCompleteEvent;
import lol.vedant.playerobjective.objective.task.BlockBreakTask;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockBreakListener implements Listener {

    private PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onBlockBreak(BlockBreakEvent e) {
        Player player = e.getPlayer();
        Object playerTask = plugin.getObjectiveTracker().getCurrentTask(player);


        if(playerTask instanceof BlockBreakTask) {
            BlockBreakTask task = (BlockBreakTask) playerTask;
            Material blockBroken = e.getBlock().getType();

            if(blockBroken.equals(task.getBlock())) {
                task.setAchievedAmount(task.getTargetAmount() + 1);
                //Update the current task in memory
                plugin.getObjectiveTracker().setCurrentTask(player, task);
                plugin.getObjectiveTracker().getCurrentObjective(player).getTaskList().replace(task.getId(), task);
            }

            if(task.getTargetAmount() <= task.getAchievedAmount()) {
                Task nextTask = plugin.getObjectiveTracker().getNextTask(player);
                boolean hasNextTask = nextTask == null;
                Bukkit.getServer().getPluginManager().callEvent(new TaskCompleteEvent(player, task, nextTask, hasNextTask));
            }

        }



    }

}
