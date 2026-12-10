package com.enderdevelopment.plugin;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.RayTraceResult;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

/**
 * Holds per-player auto-mine state and runs the periodic mining task.
 */
public final class AutoMineManager {

    private static final int RANGE = 5;
    private static final long PERIOD_TICKS = 10L;

    static final class MineState {
        boolean enabled;
    }

    private final JavaPlugin plugin;
    private final Map<UUID, MineState> states = new ConcurrentHashMap<>();
    private final BukkitTask task;

    public AutoMineManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.task = plugin.getServer().getScheduler().runTaskTimer(plugin, this::tick, PERIOD_TICKS, PERIOD_TICKS);
    }

    public boolean isEnabled(Player player) {
        MineState state = this.states.get(player.getUniqueId());
        return state != null && state.enabled;
    }

    public boolean toggle(Player player) {
        MineState state = this.states.computeIfAbsent(player.getUniqueId(), id -> new MineState());
        state.enabled = !state.enabled;
        return state.enabled;
    }

    public void disable(Player player) {
        MineState state = this.states.get(player.getUniqueId());
        if (state != null) {
            state.enabled = false;
        }
    }

    /** Stops the task and clears all state. */
    public void shutdown() {
        if (this.task != null && !this.task.isCancelled()) {
            this.task.cancel();
        }
        this.states.clear();
    }

    private void tick() {
        for (Map.Entry<UUID, MineState> entry : this.states.entrySet()) {
            if (!entry.getValue().enabled) {
                continue;
            }
            Player player = this.plugin.getServer().getPlayer(entry.getKey());
            if (player == null || !player.isOnline() || player.isDead()) {
                continue;
            }
            if (player.getGameMode() == GameMode.SPECTATOR) {
                continue;
            }
            mineTarget(player);
        }
    }

    private void mineTarget(Player player) {
        RayTraceResult ray = player.rayTraceBlocks(RANGE);
        if (ray == null) {
            return;
        }
        Block block = ray.getHitBlock();
        if (block == null || block.getType() == Material.AIR || block.getType() == Material.BEDROCK) {
            return;
        }
        if (player.getGameMode() == GameMode.CREATIVE) {
            block.setType(Material.AIR);
            return;
        }
        // Break the block and route drops into the player inventory.
        Location center = block.getLocation().add(0.5, 0.5, 0.5);
        var drops = block.getDrops(player.getInventory().getItemInMainHand(), player);
        if (!player.breakBlock(block)) {
            return;
        }
        for (ItemStack drop : drops) {
            var leftovers = player.getInventory().addItem(drop);
            leftovers.values().forEach(rest -> player.getWorld().dropItemNaturally(center, rest));
        }
        player.sendActionBar(Component.text("Mined " + pretty(block.getType()), NamedTextColor.GRAY));
    }

    private static String pretty(Material material) {
        String[] parts = material.getKey().getKey().split("_");
        StringBuilder builder = new StringBuilder();
        for (String part : parts) {
            if (builder.length() > 0) {
                builder.append(' ');
            }
            builder.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1).toLowerCase());
        }
        return builder.toString();
    }
}
