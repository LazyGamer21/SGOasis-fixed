package me.wiki.sgoasis.marbles;

import me.wiki.sgoasis.group;
import me.wiki.sgoasis.playerPvp;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class passCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (sender instanceof Player && sender.isOp()) {

            if (args.length != 1) {
                return false;
            }
            if (Bukkit.getPlayer(args[0]) == null) {
                return false;
            }

            Player p = Bukkit.getPlayer(args[0]);

            for (Player pl : pairCommand.pairs.get(Integer.valueOf(group.getPlayerPrimaryGroup(p)))) {
                if (!pl.getName().equals(p.getName())) {
                    playerPvp.deathProtocol(pl);
                }
            }
            if (pairCommand.pairedGroups.contains(group.getPlayerPrimaryGroup(p))) {
                startmarbles.playerWins(p);
            }
        }
        return false;
    }
}
