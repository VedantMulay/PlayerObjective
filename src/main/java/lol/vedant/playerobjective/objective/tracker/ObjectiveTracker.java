package lol.vedant.playerobjective.objective.tracker;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.event.ObjectiveStartEvent;
import lol.vedant.playerobjective.event.TaskStartEvent;
import lol.vedant.playerobjective.objective.Objective;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class ObjectiveTracker implements Tracker {

    private PlayerObjective plugin = PlayerObjective.instance;
    public Map<Player, Objective> activeObjectives = new HashMap<>();
    public Map<Player, Task> currentTask = new HashMap<>();

    //Start the objective and also start the first task for the player
    @Override
    public void startObjective(Player player, String objectiveId) {
        Objective objective = plugin.getObjectiveManager().getObjective(objectiveId);
        activeObjectives.put(player, objective);

        //get the first task in the task list
        Task firstTask = objective.getTaskList().get(1);
        currentTask.put(player, firstTask);

        //fire events for further proceedings
        Bukkit.getServer().getPluginManager().callEvent(new TaskStartEvent(player, firstTask));
        Bukkit.getServer().getPluginManager().callEvent(new ObjectiveStartEvent(player, objective));

    }

    public Task getCurrentTask(Player player) {
        return currentTask.get(player);
    }

    public Objective getCurrentObjective(Player player) {
        return activeObjectives.get(player);
    }

    public void setCurrentObjective(Player player, Objective objective) {
        if(activeObjectives.get(player) == null) {
            return;
        }
        activeObjectives.replace(player, objective);
    }

    public void setCurrentTask(Player player, Task task) {
        if(currentTask.get(player) == null) {
            return;
        }
        currentTask.replace(player, task);
    }

    @Override
    public Objective getNextTask(Player player) {
        return null;
    }

    @Override
    public boolean hasNextTask(Player player) {
        return false;
    }

    @Override
    public void completeCurrentTask(Player player) {

    }

    @Override
    public void completeCurrentObjective(Player player) {

    }
}
