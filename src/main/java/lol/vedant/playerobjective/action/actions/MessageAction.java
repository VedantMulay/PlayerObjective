package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.entity.Player;

public class MessageAction implements Action {
    @Override
    public String getIdentifier() {
        return "MESSAGE";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        player.sendMessage(data);
    }
}
