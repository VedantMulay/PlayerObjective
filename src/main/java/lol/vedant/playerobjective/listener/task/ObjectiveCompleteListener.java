package lol.vedant.playerobjective.listener.task;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.ObjectiveCompleteEvent;
import lol.vedant.playerobjective.objective.Objective;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ObjectiveCompleteListener implements Listener {

    PlayerObjective plugin = PlayerObjective.instance;

    @EventHandler
    public void onObjectiveComplete(ObjectiveCompleteEvent e) {
        Player player = e.getPlayer();
        Objective objective = e.getObjective();

        plugin.getActionManager().executeActions(player, objective.getAction());
    }

}
