package me.wiki.sgoasis.glass;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.rlgl.rlgl;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class tptoglass {
    public static void teleporttoglass() {
        SGOasis.game = "preglass";
        intermission.cancelTimers();
        rlgl.resetBarrierWalls(Bukkit.getWorld("squidgames"));
        rlgl.resetGlassPanels(Bukkit.getWorld("squidgames"));

        startglass.fillBlocks(Bukkit.getWorld("squidgames"), Material.BARRIER, Material.AIR);
        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        new BukkitRunnable() {
            @Override
            public void run() {
                if (players.isEmpty()) {
                    new BukkitRunnable() {
                        @Override
                        public void run() {
                            for (Player pl : Bukkit.getOnlinePlayers()) {
                                Scoreboard.createBoard(pl);
                            }
                            Scoreboard.updateGame("Glass Bridge");
                            Scoreboard.updateTime("10:00");
                            this.cancel();
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    this.cancel();
                    return;
                }
                int batchSize = Math.min(10, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(pl -> {
                    pl.teleport(new Location(Bukkit.getWorld("squidgames"), 0, 65, 224.5));
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);

        for (Player pla : Bukkit.getOnlinePlayers()) {
            if (pla != null) {
                if (group.getPlayerPrimaryGroup(pla).equals("default")) {
                    pla.setGameMode(GameMode.ADVENTURE);
                }
            }
        }
    }
}
