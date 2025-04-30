package lol.vedant.playerobjective.event;

import lol.vedant.playerobjective.objective.Objective;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ObjectiveCompleteEvent extends Event {

    static HandlerList handlerList = new HandlerList();
    private final Player player;
    private final Objective objective;

    public ObjectiveCompleteEvent(Player player, Objective objective) {
        this.player = player;
        this.objective = objective;
    }

    public Player getPlayer() {
        return player;
    }

    public Objective getObjective() {
        return objective;
    }

    @Override
    public HandlerList getHandlers() {
        return handlerList;
    }
}
