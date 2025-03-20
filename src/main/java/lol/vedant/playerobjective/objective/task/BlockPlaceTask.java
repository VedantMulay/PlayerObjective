package lol.vedant.playerobjective.objective.task;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;

public class BlockPlaceTask extends Task {

    private final Material material;
    private final int amount;
    private int achievedAmount;


    public BlockPlaceTask(ConfigurationSection config) {
        super(config);
        this.material = Material.valueOf(config.getString("material"));
        this.amount = config.getInt("amount");
        this.achievedAmount = 0;
    }


    public Material getMaterial() {
        return material;
    }

    public int getAmount() {
        return amount;
    }

    public int getAchievedAmount() {
        return achievedAmount;
    }

    public void setAchievedAmount(int achievedAmount) {
        this.achievedAmount = achievedAmount;
    }
}
