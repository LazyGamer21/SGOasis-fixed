package me.wiki.sgoasis.jumprope;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.rlgl.rlgl;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class tptojumprope {
    public static void teleporttojumprope() {
        SGOasis.game = "prejumprope";
        intermission.cancelTimers();
        startjumprope.removeStatues();
        startjumprope.summonStatues();

        fillObstacle(Material.BARRIER);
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
                            Scoreboard.updateGame("Jump Rope");
                            Scoreboard.updateTime("5:00");
                            this.cancel();
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    this.cancel();
                    return;
                }
                int batchSize = Math.min(10, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(pl -> {
                    pl.teleport(new Location(Bukkit.getWorld("squidgames"), 696.5, 65, 0.5, 90, 0));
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
    public static void fillObstacle(Material material) {
        World world = Bukkit.getWorld("squidgames");
        int minX = 684;
        int maxX = 684;
        int minY = Math.min(65, 67);
        int maxY = Math.max(65, 67);
        int minZ = Math.min(2, -2);
        int maxZ = Math.max(2, -2);

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    world.getBlockAt(x, y, z).setType(material);
                }
            }
        }
    }

}
