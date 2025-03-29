package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.TaskCompleteEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class TaskCompleteListener implements Listener {

    private PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onTaskComplete(TaskCompleteEvent e) {
        Player player = e.getPlayer();
        plugin.getObjectiveTracker().setCurrentTask(player, e.getNextTask());
        System.out.println(e.getNextTask());
    }


}
