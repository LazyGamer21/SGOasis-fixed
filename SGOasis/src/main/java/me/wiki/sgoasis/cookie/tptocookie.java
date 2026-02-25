package me.wiki.sgoasis.cookie;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class tptocookie implements Listener {
    public static void teleporttocookie() {
        SGOasis.game = "precookie";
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
                    for (Player pl : Bukkit.getOnlinePlayers()) {
                        Scoreboard.createBoard(pl);
                    }
                    Scoreboard.updateGame("Dalgona");
                    Scoreboard.updateTime("N/A");
                    return;
                }

                int batchSize = Math.min(20, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), 0.5, 65, -502.5));
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
    }
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (event.getPlayer() == null) {
            return;
        }

        if (!SGOasis.game.equals("cookie")) {
            return;
        }

        Block block = event.getBlock();
        Location blockLocation = block.getLocation();

        Location min = new Location(block.getWorld(), -21, 68, -371);
        Location max = new Location(block.getWorld(), 21, 74, -364);

        if (isWithinBounds(blockLocation, min, max)) {
            event.setCancelled(true);

            Location dropLocation = blockLocation.add(0, 1, 0);
            block.getWorld().dropItemNaturally(dropLocation, new ItemStack(block.getType()));
        }
    }
    private boolean isWithinBounds(Location loc, Location min, Location max) {
        return loc.getBlockX() >= min.getBlockX() && loc.getBlockX() <= max.getBlockX()
                && loc.getBlockY() >= min.getBlockY() && loc.getBlockY() <= max.getBlockY()
                && loc.getBlockZ() >= min.getBlockZ() && loc.getBlockZ() <= max.getBlockZ();
    }
}
