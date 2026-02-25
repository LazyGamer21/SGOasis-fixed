package me.wiki.sgoasis.commands;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class timertostart {

    public static int timeLeft = 300;
    private static final List<Timer> activeTimers = new ArrayList<>();


    public static void starttimer() {

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.playSound(p.getLocation(), Sound.MUSIC_DISC_13, 1, 1);
        }

        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft == 60) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.stopAllSounds();
                        p.playSound(p.getLocation(), Sound.MUSIC_DISC_CAT, 1, 1);
                    }
                }
                if (timeLeft < 0) {
                    timer.cancel();

                    return;
                }

                int minutes = timeLeft / 60;
                int seconds = timeLeft % 60;
                String formattedTime = String.format("%02d:%02d", minutes, seconds);

                Scoreboard.updateTime(formattedTime);
                timeLeft--;

            }
        }, 0, 1000);
    }
    public static void cancelTimers() {
        Iterator<Timer> iterator = activeTimers.iterator();
        while (iterator.hasNext()) {
            Timer t = iterator.next();
            t.cancel();
            iterator.remove();
        }
    }
}
