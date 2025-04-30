package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.entity.Player;

public class CloseInventoryAction implements Action {
    @Override
    public String getIdentifier() {
        return "CLOSE";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        player.closeInventory();
    }
}
