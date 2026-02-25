package me.wiki.sgoasis.rope;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class ropego {
   public static void ropebegin() {
       new BukkitRunnable() {
           int count = 5;

           @Override
           public void run() {
               if (count > 0) {
                   for (Player pl : Bukkit.getOnlinePlayers()) {
                       pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + count, "", 0, 20, 0);
                       pl.playSound(pl.getPlayer(), Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
                   }
                   count--;
               } else {
                   for (Player pl : Bukkit.getOnlinePlayers()) {
                       pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + "GO!", "", 0, 20, 0);
                       pl.playSound(pl.getPlayer(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
                   }
                   int ired = 0;
                   int iblue = 0;
                   for (Player p : ropegetteams.redTeam) {
                       if (p != null) {

                           p.teleport(new Location(Bukkit.getWorld("squidgames"), 285.5 + (ired * 2), 87, -362.5, -90, 0));
                           ired++;
                           Scoreboard.createBoard(p);
                           Scoreboard.updateGame("Tug of War");
                           Scoreboard.updateTime("N/A");
                       }
                   }
                   for (Player p : ropegetteams.blueTeam) {
                       if (p != null) {
                           p.teleport(new Location(Bukkit.getWorld("squidgames"), 315.5 - (iblue * 2), 87, -362.5, 90, 0));
                           iblue++;
                           Scoreboard.createBoard(p);
                           Scoreboard.updateGame("Tug of War");
                           Scoreboard.updateTime("N/A");
                       }
                   }

                   this.cancel();
               }
           }
       }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);

            }

}
