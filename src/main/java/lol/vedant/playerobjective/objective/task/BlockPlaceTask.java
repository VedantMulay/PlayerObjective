package lol.vedant.playerobjective.objective.task;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;

import java.util.List;

public class BlockPlaceTask extends Task {

    private final Material material;
    private final int amount;
    private final int acheivedAmount;


    public BlockPlaceTask(ConfigurationSection config) {
        super(config);
        this.material = Material.valueOf(config.getString("material"));
        this.amount = config.getInt("amount");
        this.acheivedAmount = 0;
    }


    public Material getMaterial() {
        return material;
    }

    public int getAmount() {
        return amount;
    }

    public int getAcheivedAmount() {
        return acheivedAmount;
    }
}
