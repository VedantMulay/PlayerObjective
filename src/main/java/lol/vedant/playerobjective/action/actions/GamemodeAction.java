package lol.vedant.playerobjective.action.actions;

import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.action.Action;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class GamemodeAction implements Action {
    @Override
    public String getIdentifier() {
        return "GAMEMODE";
    }

    @Override
    public void execute(PlayerObjective plugin, Player player, String data) {
        try {
            player.setGameMode(GameMode.valueOf(data.toUpperCase()));
        } catch (IllegalArgumentException ex) {
            Bukkit.getLogger().warning("[Player Objective] Invalid gamemode name: " + data.toUpperCase());
        }
    }
}
