package com.enderdevelopment.plugin;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * AutoMine plugin main class. Registers the command, the listener and the
 * mining task that breaks the targeted block for enabled players.
 */
public final class Main extends JavaPlugin {

    private AutoMineManager manager;

    @Override
    public void onEnable() {
        this.manager = new AutoMineManager(this);
        getServer().getPluginManager().registerEvents(new AutoMineListener(this, this.manager), this);
        AutoMineCommand command = new AutoMineCommand(this.manager);
        getCommand("automine").setExecutor(command);
        getCommand("automine").setTabCompleter(command);
        getLogger().info("AutoMine enabled.");
    }

    @Override
    public void onDisable() {
        if (this.manager != null) {
            this.manager.shutdown();
        }
        getLogger().info("AutoMine disabled.");
    }
}
