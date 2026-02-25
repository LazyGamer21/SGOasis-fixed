package me.wiki.sgoasis.rope;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class tptorope {

    public static void teleporttorope() {
                SGOasis.game = "prerope";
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
                            Scoreboard.updateGame("Tug of War");
                            Scoreboard.updateTime("N/A");
                            return;
                        }

                        int batchSize = Math.min(10, players.size());
                        List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                        batch.forEach(p -> {
                            p.teleport(new Location(Bukkit.getWorld("squidgames"), 300.5, 65, -297.5, 180, 0));
                            p.setRespawnLocation(new Location(p.getWorld(), 300.5, 79, -297.5, 180, 0));
                            if (playerJoins.isContestant(p)) {
                                ropegetteams.ropeDefaults.add(p);
                            }
                        });
                        players.subList(0, batchSize).clear();
                    }
                }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);

            }
}
