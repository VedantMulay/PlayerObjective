package lol.vedant.playerobjective.objective.task;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;


public class BlockBreakTask extends Task {

    private Player player;
    private final Material block;
    private final int targetAmount;
    private final int acheivedAmount;


    public BlockBreakTask(ConfigurationSection config) {
        super(config);
        this.block = Material.valueOf(config.getString("material"));
        this.targetAmount = config.getInt("amount");
        this.acheivedAmount = 0;
    }

    public Player getPlayer() {
        return player;
    }

    public Material getBlock() {
        return block;
    }

    public int getTargetAmount() {
        return targetAmount;
    }

    public int getAcheivedAmount() {
        return acheivedAmount;
    }
}
