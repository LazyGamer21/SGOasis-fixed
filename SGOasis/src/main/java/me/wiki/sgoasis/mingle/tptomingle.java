package me.wiki.sgoasis.mingle;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class tptomingle {
    public static void teleporttomingle() {
        SGOasis.game = "premingle";
        intermission.cancelTimers();
        fillAreasWithBlock(Bukkit.getWorld("squidgames"), Material.BARRIER);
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
                            Scoreboard.updateGame("Mingle");
                            Scoreboard.updateTime("N/A");
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    Scoreboard.updateGame("Mingle");
                    Scoreboard.updateTime("N/A");
                    return;
                }

                int batchSize = Math.min(20, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), -601, 57, 306));
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
    }
    public static void fillAreasWithBlock(World world, Material material) {
        int[][] coords = {
                {-615, 63, 314, -587, 56, 314},
                {-587, 56, 314, -587, 63, 286},
                {-587, 63, 286, -615, 56, 286},
                {-615, 56, 286, -615, 63, 314}
        };

        for (int[] c : coords) {
            int minX = Math.min(c[0], c[3]), maxX = Math.max(c[0], c[3]);
            int minY = Math.min(c[1], c[4]), maxY = Math.max(c[1], c[4]);
            int minZ = Math.min(c[2], c[5]), maxZ = Math.max(c[2], c[5]);

            for (int x = minX; x <= maxX; x++) {
                for (int y = minY; y <= maxY; y++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        world.getBlockAt(x, y, z).setType(material, false);
                    }
                }
            }
        }
    }
}
