package lol.vedant.playerobjective.action;

import lol.vedant.playerobjective.PlayerObjective;
import org.bukkit.entity.Player;

public interface Action {

    String getIdentifier();

    void execute(PlayerObjective plugin, Player player, String data);
}
