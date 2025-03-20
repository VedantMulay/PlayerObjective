package lol.vedant.playerobjective.objective.task;

import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;


public class LocationReachTask extends Task {

    private final Location location;
    private final int triggerRadius;

    public LocationReachTask(ConfigurationSection config) {
        super(config);
        this.location = config.getLocation("location");
        this.triggerRadius = config.getInt("trigger_radius");
    }

    public Location getLocation() {
        return location;
    }

    public int getTriggerRadius() {
        return triggerRadius;
    }
}
