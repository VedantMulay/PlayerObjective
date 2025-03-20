package lol.vedant.playerobjective.listener;

import com.cryptomorin.xseries.XSound;
import com.cryptomorin.xseries.messages.Titles;
import lol.vedant.playerobjective.event.ObjectiveStartEvent;
import lol.vedant.playerobjective.event.TaskStartEvent;
import lol.vedant.playerobjective.objective.Objective;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ObjectiveListener implements Listener {

    @EventHandler
    public void objectiveStartEvent(ObjectiveStartEvent e) {
        Objective objective = e.getObjective();
        Player player = e.getPlayer();
        Titles.sendTitle(player, objective.getName(), objective.getDescription());
        XSound.ENTITY_EXPERIENCE_ORB_PICKUP.play(player);
    }

    @EventHandler
    public void taskStartEvent(TaskStartEvent e) {
        Task task = e.getTask();
        Player player = e.getPlayer();
        Titles.sendTitle(player, task.getName(), task.getDescription());
        XSound.ENTITY_EXPERIENCE_ORB_PICKUP.play(player);
    }


}
