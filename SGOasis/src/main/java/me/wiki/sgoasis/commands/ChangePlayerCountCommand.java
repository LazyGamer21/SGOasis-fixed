package me.wiki.sgoasis.commands;

import me.wiki.sgoasis.Listeners.playerJoins;

import me.wiki.sgoasis.group;
import me.wiki.sgoasis.number;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ChangePlayerCountCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (!(sender instanceof Player p)) {
            sender.sendMessage(ChatColor.RED + "Only players can use this command.");
            return true;
        }

        if (!group.getPlayerPrimaryGroup(p).equals("frontman") && !group.getPlayerPrimaryGroup(p).equals("ceo")) {
            sender.sendMessage(ChatColor.RED + "Only Frontman and CEO can use this command.");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage(ChatColor.RED + "Usage: /changeplayercount <integer>");
            return true;
        }

        int newCount;
        try {
            newCount = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            sender.sendMessage(ChatColor.RED + "Please enter a valid number.");
            return true;
        }

        // set the player count in playerJoins
        playerJoins.playerCount = newCount;
        sender.sendMessage(ChatColor.GREEN + "Player count changed to " + newCount + ".");

        // update billboard number
        number.pasteCombo(newCount);

        return true;
    }
}
