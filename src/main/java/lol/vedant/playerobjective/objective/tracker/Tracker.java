package lol.vedant.playerobjective.objective.tracker;

import lol.vedant.playerobjective.objective.Objective;
import org.bukkit.entity.Player;

public interface Tracker {

    void startObjective(Player player, String objectiveId);

    Objective getNextTask(Player player);

    boolean hasNextTask(Player player);

    void completeCurrentTask(Player player);

    void completeCurrentObjective(Player player);

}
