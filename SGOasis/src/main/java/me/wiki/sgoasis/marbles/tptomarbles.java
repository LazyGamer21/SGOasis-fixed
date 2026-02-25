package me.wiki.sgoasis.marbles;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class tptomarbles {
    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 300;

    public static void teleporttomarbles() {
        SGOasis.game = "premarble";
        intermission.cancelTimers();
        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        new BukkitRunnable() {
            @Override
            public void run() {
                if (players.isEmpty()) {
                    this.cancel();

                    new BukkitRunnable() {
                        @Override
                        public void run() {
                            for (Player pl : Bukkit.getOnlinePlayers()) {
                                Scoreboard.createBoard(pl);
                            }
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    Scoreboard.updateGame("Marbles");
                    Scoreboard.updateTime("05:00");
                    startCountdown();
                    return;
                }

                int batchSize = Math.min(20, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), -315.5, 65, 255.5));
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
    }

    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft <= 0) {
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
