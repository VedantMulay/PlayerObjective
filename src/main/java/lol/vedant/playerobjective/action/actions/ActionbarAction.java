package lol.vedant.playerobjective.action.actions;

import com.cryptomorin.xseries.messages.ActionBar;
import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.entity.Player;

public class ActionbarAction implements Action {

    @Override
    public String getIdentifier() {
        return "ACTIONBAR";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        ActionBar.sendActionBar(player, data);
    }
}
