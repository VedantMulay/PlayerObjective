package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class ConsoleCommandAction implements Action {
    @Override
    public String getIdentifier() {
        return "CONSOLE";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), data);
    }
}
