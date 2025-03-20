package lol.vedant.playerobjective.event;

import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class TaskStartEvent extends Event {

    private final HandlerList handlerList = new HandlerList();
    private final Player player;
    private final Task task;

    public TaskStartEvent(Player player, Task task) {
        this.player = player;
        this.task = task;
    }

    @Override
    public HandlerList getHandlers() {
        return handlerList;
    }

    public Player getPlayer() {
        return player;
    }

    public Task getTask() {
        return task;
    }
}
