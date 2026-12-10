package com.enderdevelopment.plugin;

import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

/**
 * /automine [off] - toggles auto-mining for the sender.
 */
public final class AutoMineCommand implements CommandExecutor, TabCompleter {

    private final AutoMineManager manager;

    public AutoMineCommand(AutoMineManager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use auto-mine.", NamedTextColor.RED));
            return true;
        }
        boolean enabled;
        if (args.length > 0 && args[0].equalsIgnoreCase("off")) {
            enabled = false;
            this.manager.disable(player);
        } else {
            enabled = this.manager.toggle(player);
        }
        if (enabled) {
            player.sendMessage(Component.text("Auto-mine enabled: look at a block and it breaks itself.", NamedTextColor.GREEN));
        } else {
            player.sendMessage(Component.text("Auto-mine disabled.", NamedTextColor.RED));
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return List.of("on", "off");
        }
        return List.of();
    }
}
