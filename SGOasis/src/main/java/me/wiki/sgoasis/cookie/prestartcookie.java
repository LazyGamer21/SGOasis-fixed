package me.wiki.sgoasis.cookie;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class prestartcookie {
    public static boolean freeze = false;
    public static void prebegincookie() {
        if (SGOasis.game.equals("cookie")) {
            freeze = true;
            new BukkitRunnable() {
                int count = 10;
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
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            Scoreboard.createBoard(pl);
                        }
                        Scoreboard.updateGame("Dalgona");
                        Scoreboard.updateTime("N/A");
                        freeze=false;
                        this.cancel();
                    }
                }
            }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
        }
    }
}