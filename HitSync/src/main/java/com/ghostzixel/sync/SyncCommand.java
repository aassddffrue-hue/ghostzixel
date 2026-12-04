package com.ghostzixel.sync;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class SyncCommand implements CommandExecutor {

    private final HitSyncPlugin plugin;

    public SyncCommand(HitSyncPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("hitsync.admin")) {
            sender.sendMessage(ChatColor.RED + "No permission.");
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "HitSync config reloaded.");
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("ping")) {
            if (!(sender instanceof Player p)) {
                sender.sendMessage("Players only.");
                return true;
            }
            sender.sendMessage(ChatColor.AQUA + "Your ping: "
                    + plugin.getPingTracker().getPing(p.getUniqueId()) + "ms");
            return true;
        }
        sender.sendMessage(ChatColor.YELLOW + "Usage: /hitsync <ping|reload>");
        return true;
    }
}
