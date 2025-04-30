package lol.vedant.playerobjective.command.debug;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Subcommand;
import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.objective.Objective;
import lol.vedant.playerobjective.objective.task.Task;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

@CommandAlias("po-debug")
public class DebugCommand extends BaseCommand {

    PlayerObjective plugin = PlayerObjective.instance;

    @Subcommand("objective")
    @Description("Print info about the current objective of the player")
    public void objective(Player player, String[] args) {
        Objective obj = plugin.getObjectiveTracker().getCurrentObjective(player);

        player.sendMessage(ChatColor.GREEN + "Task List");
        for (Task t : obj.taskList.values()) {
            player.sendMessage("Task ID: " + t.getId());
            player.sendMessage("Task Name: " + t.getName());
            player.sendMessage("Task Type: " + t.getType().toString());

            player.sendMessage(ChatColor.GREEN + "Task Complete Actions");
            for (String a : t.getCompleteAction()) {
                player.sendMessage(a);
            }
        }

    }

}
