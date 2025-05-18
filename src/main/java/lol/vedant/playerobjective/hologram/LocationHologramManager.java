package lol.vedant.playerobjective.hologram;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.WrappedDataWatcher;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

import java.util.*;

public class LocationHologramManager implements Listener {

    private final Plugin plugin;
    private final Map<UUID, NavigationHologram> activeHolograms = new HashMap<>();

    private static class NavigationHologram {
        List<Integer> entityIds = new ArrayList<>();
        Location targetLocation;
        String[] lines;

        public NavigationHologram(Location targetLocation) {
            this.targetLocation = targetLocation;
            this.lines = new String[] {"§6§lObjective", "§aDirection: §fLoading...", "§aDistance: §f0.0 blocks"};
        }
    }

    public LocationHologramManager(Plugin plugin) {
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public void spawnHologram(Player player, Location targetLocation) {
        NavigationHologram hologram = new NavigationHologram(targetLocation);
        activeHolograms.put(player.getUniqueId(), hologram);
        updateHologramPosition(player, hologram);
    }

    public void removeHologram(Player player) {
        NavigationHologram hologram = activeHolograms.remove(player.getUniqueId());
        if (hologram != null) {
            sendDestroyPacket(player, hologram.entityIds);
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        NavigationHologram hologram = activeHolograms.get(player.getUniqueId());

        if (hologram != null && shouldUpdate(event)) {
            updateHologramPosition(player, hologram);
        }
    }

    private boolean shouldUpdate(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();
        return to != null && (
                Math.abs(from.getX() - to.getX()) > 0.5 ||
                        Math.abs(from.getY() - to.getY()) > 0.5 ||
                        Math.abs(from.getZ() - to.getZ()) > 0.5
        );
    }

    private void updateHologramPosition(Player player, NavigationHologram hologram) {
        Location playerLoc = player.getLocation();
        Location targetLoc = hologram.targetLocation;

        Vector direction = targetLoc.toVector().subtract(playerLoc.toVector()).normalize();
        Location hologramLoc = playerLoc.clone().add(direction.multiply(5));
        hologramLoc.setY(playerLoc.getY() + 1);
        hologramLoc.setDirection(playerLoc.subtract(hologramLoc).toVector());

        updateHologramContent(player, hologram, hologramLoc, targetLoc);

        if (hologram.entityIds.isEmpty()) {
            createHologramEntities(player, hologram, hologramLoc);
        } else {
            teleportHologramEntities(player, hologram, hologramLoc);
        }
    }

    private void updateHologramContent(Player player, NavigationHologram hologram, Location hologramLoc, Location targetLoc) {
        double distance = hologramLoc.distance(targetLoc);
        String direction = getDirectionArrow(player.getLocation(), targetLoc);

        hologram.lines[0] = "§6§lObjective";
        hologram.lines[1] = "§aDirection: §f" + direction;
        hologram.lines[2] = "§aDistance: §f" + String.format("%.1f blocks", distance);
    }

    private String getDirectionArrow(Location from, Location to) {
        Vector direction = to.toVector().subtract(from.toVector());
        Vector playerDir = from.getDirection();

        double angle = Math.toDegrees(Math.atan2(direction.getZ(), direction.getX())) - 90;
        double playerAngle = Math.toDegrees(Math.atan2(playerDir.getZ(), playerDir.getX())) - 90;
        double relativeAngle = (angle - playerAngle + 360) % 360;

        if (relativeAngle < 22.5) return "↑";
        if (relativeAngle < 67.5) return "↗";
        if (relativeAngle < 112.5) return "→";
        if (relativeAngle < 157.5) return "↘";
        if (relativeAngle < 202.5) return "↓";
        if (relativeAngle < 247.5) return "↙";
        if (relativeAngle < 292.5) return "←";
        if (relativeAngle < 337.5) return "↖";
        return "↑";
    }

    private void createHologramEntities(Player player, NavigationHologram hologram, Location baseLoc) {
        List<Integer> entityIds = new ArrayList<>();
        double yOffset = 0.5;

        for (int i = 0; i < hologram.lines.length; i++) {
            int entityId = EntityIdProvider.getNextId();
            entityIds.add(entityId);
            Location lineLoc = baseLoc.clone().add(0, yOffset, 0);
            yOffset -= 0.25;
            sendArmorStandPacket(player, entityId, lineLoc, hologram.lines[i]);
        }

        hologram.entityIds = entityIds;
    }

    private void teleportHologramEntities(Player player, NavigationHologram hologram, Location baseLoc) {
        double yOffset = 0.5;

        for (int i = 0; i < hologram.entityIds.size(); i++) {
            int entityId = hologram.entityIds.get(i);
            Location lineLoc = baseLoc.clone().add(0, yOffset, 0);
            yOffset -= 0.25;
            updateHologramLine(player, entityId, lineLoc, hologram.lines[i]);
        }
    }

    private void updateHologramLine(Player player, int entityId, Location location, String text) {
        sendTeleportPacket(player, entityId, location);
        sendNameUpdatePacket(player, entityId, text);
    }

    private static class EntityIdProvider {
        private static int nextId = -100000;
        public static synchronized int getNextId() { return nextId--; }
    }

    private void sendArmorStandPacket(Player player, int entityId, Location loc, String text) {
        try {
            PacketContainer spawnPacket = new PacketContainer(PacketType.Play.Server.SPAWN_ENTITY);
            spawnPacket.getIntegers()
                    .write(0, entityId)
                    .write(1, (int) (loc.getX() * 32))
                    .write(2, (int) (loc.getY() * 32))
                    .write(3, (int) (loc.getZ() * 32));

            spawnPacket.getUUIDs().write(0, UUID.randomUUID());
            spawnPacket.getEntityTypeModifier().write(0, EntityType.ARMOR_STAND);

            WrappedDataWatcher watcher = new WrappedDataWatcher();
            // Proper initialization with default values
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(0, WrappedDataWatcher.Registry.get(Byte.class)), (byte) 0x20);
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(2, WrappedDataWatcher.Registry.getChatComponentSerializer(true)), WrappedChatComponent.fromText(text).getHandle());
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(3, WrappedDataWatcher.Registry.get(Boolean.class)), true);
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(5, WrappedDataWatcher.Registry.get(Boolean.class)), true);
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(15, WrappedDataWatcher.Registry.get(Byte.class)), (byte) 0x0C);

            PacketContainer metaPacket = new PacketContainer(PacketType.Play.Server.ENTITY_METADATA);
            metaPacket.getIntegers().write(0, entityId);
            metaPacket.getWatchableCollectionModifier().write(0, watcher.getWatchableObjects());

            ProtocolLibrary.getProtocolManager().sendServerPacket(player, spawnPacket);
            ProtocolLibrary.getProtocolManager().sendServerPacket(player, metaPacket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendTeleportPacket(Player player, int entityId, Location loc) {
        try {
            PacketContainer packet = new PacketContainer(PacketType.Play.Server.ENTITY_TELEPORT);
            packet.getIntegers().write(0, entityId);
            packet.getDoubles()
                    .write(0, loc.getX())
                    .write(1, loc.getY())
                    .write(2, loc.getZ());
            packet.getBytes()
                    .write(0, (byte) (loc.getYaw() * 256 / 360))
                    .write(1, (byte) (loc.getPitch() * 256 / 360));

            ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendNameUpdatePacket(Player player, int entityId, String text) {
        try {
            WrappedDataWatcher watcher = new WrappedDataWatcher();
            watcher.setObject(new WrappedDataWatcher.WrappedDataWatcherObject(2, WrappedDataWatcher.Registry.getChatComponentSerializer(true)),
                    WrappedChatComponent.fromText(text).getHandle());

            PacketContainer metaPacket = new PacketContainer(PacketType.Play.Server.ENTITY_METADATA);
            metaPacket.getIntegers().write(0, entityId);
            metaPacket.getWatchableCollectionModifier().write(0, watcher.getWatchableObjects());

            ProtocolLibrary.getProtocolManager().sendServerPacket(player, metaPacket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendDestroyPacket(Player player, List<Integer> entityIds) {
        try {
            PacketContainer packet = new PacketContainer(PacketType.Play.Server.ENTITY_DESTROY);
            packet.getIntLists().write(0, entityIds);
            ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}