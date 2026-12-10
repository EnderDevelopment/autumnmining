package com.enderdevelopment.plugin;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

/**
 * Cleans up per-player state and notifies on quit.
 */
public final class AutoMineListener implements Listener {

    private final AutoMineManager manager;

    public AutoMineListener(Main plugin, AutoMineManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.manager.disable(event.getPlayer());
        event.getPlayer().sendMessage(Component.text("Auto-mining disabled on leave.", NamedTextColor.DARK_GRAY));
    }
}
