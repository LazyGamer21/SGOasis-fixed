package me.wiki.sgoasis.pvp;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class tptopvp {
    public static void teleporttopvp() {
        SGOasis.game = "prepvp";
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
                            Scoreboard.updateGame("Squid Game");
                            Scoreboard.updateTime("N/A");
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    Scoreboard.updateGame("Squid Game");
                    Scoreboard.updateTime("N/A");
                    return;
                }

                int batchSize = Math.min(20, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), 300.5, 65, 221.5));
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
    }
}
