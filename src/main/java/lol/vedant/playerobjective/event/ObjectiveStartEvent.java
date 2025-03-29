package lol.vedant.playerobjective.event;

import lol.vedant.playerobjective.objective.Objective;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ObjectiveStartEvent extends Event {

    static HandlerList handlerList = new HandlerList();
    private final Player player;
    private final Objective objective;

    public ObjectiveStartEvent(Player player, Objective objective) {
        this.player = player;
        this.objective = objective;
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

    public Objective getObjective() {
        return objective;
    }
}
