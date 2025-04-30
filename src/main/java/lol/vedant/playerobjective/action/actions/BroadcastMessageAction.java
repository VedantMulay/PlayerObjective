package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class BroadcastMessageAction implements Action {

    @Override
    public String getIdentifier() {
        return "BROADCAST";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(data);
        }
    }


}
