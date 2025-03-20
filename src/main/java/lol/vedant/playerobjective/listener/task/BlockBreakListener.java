package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.objective.task.BlockBreakTask;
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
            }

            if(task.getTargetAmount() == task.getAchievedAmount()) {
                player.sendMessage("Task Completed");
            }

        }



    }

}
