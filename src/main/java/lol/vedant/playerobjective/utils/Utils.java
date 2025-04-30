package lol.vedant.playerobjective.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

public class Utils {

    public static Location getLocation(String loc) {
        //STRING FORMAT X, Y, Z, WORLD
        String[] locs = loc.split(", ");
        return new Location(
                Bukkit.getServer().getWorld(locs[3]),
                Double.parseDouble(locs[0]),
                Double.parseDouble(locs[1]),
                Double.parseDouble(locs[2]));
    }

    public static String getLocation(Location location) {
        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();
        World world = location.getWorld();

        return x + ", " + y + ", " + z + ", " + world;
    }

}
