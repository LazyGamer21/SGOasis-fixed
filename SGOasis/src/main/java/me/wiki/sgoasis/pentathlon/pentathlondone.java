package me.wiki.sgoasis.pentathlon;

import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.pentathlon.pentathlonblue.blueconfirm;
import me.wiki.sgoasis.pentathlon.pentathlonred.redconfirm;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

public class pentathlondone implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            if (player.isOp() && blueconfirm.confirmed >= 5) {
                pentathlongo.cancelTimers();
                blueconfirm.confirmed = 0;
                pentathlongo.cancelTimers();
                for (Player p : pentathlongetteams.currentPlayersBlue) {
                    if (p != null) {
                        String cmd = "lp user " + p.getName() + " parent set done";
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                        p.teleport(new Location(player.getWorld(), -601, 65, 1));
                        intermission.clearInventoryExceptHelmet(p);
                        p.stopAllSounds();
                        p.clearActivePotionEffects();
                    }
                }
                pentathlongetteams.currentPlayersBlue.clear();
            }
            if (player.isOp() && redconfirm.confirmed >= 5) {
                pentathlongo.cancelTimers();
                redconfirm.confirmed = 0;
                pentathlongo.cancelTimers();
                for (Player p : pentathlongetteams.currentPlayersRed) {
                    if (p != null) {
                        String cmd = "lp user " + p.getName() + " parent set done";
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                        p.teleport(new Location(player.getWorld(), -601, 65, 1));
                        intermission.clearInventoryExceptHelmet(p);
                        Scoreboard.createBoard(p);
                        p.stopAllSounds();
                        p.clearActivePotionEffects();
                    }
                }
                pentathlongetteams.currentPlayersRed.clear();
            }
        }
        return true;
    }
}
