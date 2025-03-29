package lol.vedant.playerobjective.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Subcommand;
import lol.vedant.playerobjective.PlayerObjective;
import org.bukkit.entity.Player;

@CommandAlias("objective|obj")
public class ObjectiveStartCommand extends BaseCommand {

    private PlayerObjective plugin = PlayerObjective.instance;

    @Subcommand("start")
    @Description("Start and objective")
    public void start(Player player, String[] args) {
        plugin.getObjectiveTracker().startObjective(player, "test-objective");
    }



}
