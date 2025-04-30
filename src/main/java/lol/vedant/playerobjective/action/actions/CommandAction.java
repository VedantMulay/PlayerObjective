package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.entity.Player;

public class CommandAction implements Action {
    @Override
    public String getIdentifier() {
        return "COMMAND";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        player.chat(data.contains("/") ? data : "/" + data);
    }
}
