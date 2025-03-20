package lol.vedant.playerobjective.objective.task;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;


public class BlockBreakTask extends Task {

    private final Material block;
    private final int targetAmount;
    private int achievedAmount;


    public BlockBreakTask(ConfigurationSection config) {
        super(config);
        this.block = Material.valueOf(config.getString("material"));
        this.targetAmount = config.getInt("amount");
        this.achievedAmount = 0;
    }

    public Material getBlock() {
        return block;
    }

    public int getTargetAmount() {
        return targetAmount;
    }

    public int getAchievedAmount() {
        return achievedAmount;
    }

    public void setAchievedAmount(int amount) {
        achievedAmount = amount;
    }
}
