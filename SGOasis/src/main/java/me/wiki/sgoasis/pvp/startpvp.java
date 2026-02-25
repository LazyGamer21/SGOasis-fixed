package me.wiki.sgoasis.pvp;

import me.wiki.sgoasis.SGOasis;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class startpvp {
    public static void beginpvp() {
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

                    SGOasis.game = "pvp";
                    SGOasis.gameNoInter = "pvp";


                    this.cancel();
                }
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
    }
}
