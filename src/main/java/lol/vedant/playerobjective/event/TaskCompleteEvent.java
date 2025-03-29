package lol.vedant.playerobjective.event;

import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class TaskCompleteEvent extends Event {

    public static HandlerList handlerList = new HandlerList();
    private final Player player;
    private final Task task;
    private final Task nextTask;
    private final boolean hasNextTask;

    public TaskCompleteEvent(Player player, Task task, Task nextTask, boolean hasNextTask) {
        this.player = player;
        this.task = task;
        this.nextTask = nextTask;
        this.hasNextTask = hasNextTask;
    }

    @Override
    public HandlerList getHandlers() {
        return handlerList;
    }

    public static HandlerList getHandlerList() {
        return handlerList;
    }

    public Player getPlayer() {
        return player;
    }

    public Task getTask() {
        return task;
    }

    public Task getNextTask() {
        return nextTask;
    }

    public boolean isHasNextTask() {
        return hasNextTask;
    }
}
