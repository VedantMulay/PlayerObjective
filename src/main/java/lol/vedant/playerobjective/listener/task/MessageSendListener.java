package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.objective.task.MessageSendTask;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class MessageSendListener implements Listener {

    PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onPlayerMessage(AsyncPlayerChatEvent e) {
        Player player = e.getPlayer();
        Object playerTask = plugin.getObjectiveTracker().getCurrentTask(player);
        String msg = e.getMessage();

        if(playerTask instanceof MessageSendTask) {
            MessageSendTask task = (MessageSendTask) playerTask;

            if (task.getMessage().equalsIgnoreCase(msg)) {
               player.sendMessage("Task Completed");
            }
        }

    }

}
