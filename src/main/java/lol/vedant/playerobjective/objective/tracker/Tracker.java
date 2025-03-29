package lol.vedant.playerobjective.objective.tracker;

import lol.vedant.playerobjective.objective.Objective;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.entity.Player;

public interface Tracker {

    void startObjective(Player player, String objectiveId);

    Task getNextTask(Player player);

    boolean hasNextTask(Player player);

    void completeCurrentTask(Player player);

    void completeCurrentObjective(Player player);

}
