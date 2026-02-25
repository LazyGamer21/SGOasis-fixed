package me.wiki.sgoasis.skysquid;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class skysquidnext implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player p) {
            if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("frontman") || p.isOp()) {
                skysquidstart.cancelTimers();
                skysquidstart.timeLeft = 120;
                switch (startskysquid.stage) {
                    case 1:
                        SGOasis.game = "preskysquid";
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
                                            Scoreboard.updateGame("Sky Squid");
                                            Scoreboard.updateTime("02:00");
                                        }
                                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                                    Scoreboard.updateGame("Sky Squid");
                                    Scoreboard.updateTime("02:00");
                                    return;
                                }

                                int batchSize = Math.min(20, players.size());
                                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                                batch.forEach(p -> {
                                    p.teleport(new Location(Bukkit.getWorld("squidgames"), 648.5, 115.5, -304.5));
                                });
                                players.subList(0, batchSize).clear();
                            }
                        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
                        break;
                    case 2:
                        SGOasis.game = "preskysquid";
                        List<Player> players2 = new ArrayList<>(Bukkit.getOnlinePlayers());
                        new BukkitRunnable() {
                            @Override
                            public void run() {
                                if (players2.isEmpty()) {
                                    this.cancel();

                                    new BukkitRunnable() {
                                        @Override
                                        public void run() {
                                            for (Player pl : Bukkit.getOnlinePlayers()) {
                                                Scoreboard.createBoard(pl);
                                            }
                                            Scoreboard.updateGame("Sky Squid");
                                            Scoreboard.updateTime("02:00");
                                        }
                                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                                    Scoreboard.updateGame("Sky Squid");
                                    Scoreboard.updateTime("02:00");
                                    return;
                                }

                                int batchSize = Math.min(20, players2.size());
                                List<Player> batch = new ArrayList<>(players2.subList(0, batchSize));
                                batch.forEach(p -> {
                                    p.teleport(new Location(Bukkit.getWorld("squidgames"), 648.5, 115.5, -264.5));
                                });
                                players2.subList(0, batchSize).clear();
                            }
                        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
                        break;
                }
                startskysquid.stage++;
            }
        }
        return false;
    }





    public static void next() {
        skysquidstart.cancelTimers();
        skysquidstart.timeLeft = 120;
        switch (startskysquid.stage) {
            case 1:
                SGOasis.game = "preskysquid";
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
                                    Scoreboard.updateGame("Sky Squid");
                                    Scoreboard.updateTime("02:00");
                                }
                            }.runTaskLater(SGOasis.getPlugin(), 10L);
                            Scoreboard.updateGame("Sky Squid");
                            Scoreboard.updateTime("02:00");
                            return;
                        }

                        int batchSize = Math.min(20, players.size());
                        List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                        batch.forEach(p -> {
                            p.teleport(new Location(Bukkit.getWorld("squidgames"), 648.5, 115.5, -304.5));
                        });
                        players.subList(0, batchSize).clear();
                    }
                }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
                break;
            case 2:
                SGOasis.game = "preskysquid";
                List<Player> players2 = new ArrayList<>(Bukkit.getOnlinePlayers());
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        if (players2.isEmpty()) {
                            this.cancel();

                            new BukkitRunnable() {
                                @Override
                                public void run() {
                                    for (Player pl : Bukkit.getOnlinePlayers()) {
                                        Scoreboard.createBoard(pl);
                                    }
                                    Scoreboard.updateGame("Sky Squid");
                                    Scoreboard.updateTime("02:00");
                                }
                            }.runTaskLater(SGOasis.getPlugin(), 10L);
                            Scoreboard.updateGame("Sky Squid");
                            Scoreboard.updateTime("02:00");
                            return;
                        }

                        int batchSize = Math.min(20, players2.size());
                        List<Player> batch = new ArrayList<>(players2.subList(0, batchSize));
                        batch.forEach(p -> {
                            p.teleport(new Location(Bukkit.getWorld("squidgames"), 648.5, 115.5, -264.5));
                        });
                        players2.subList(0, batchSize).clear();
                    }
                }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
                break;
        }
        startskysquid.stage++;
    }
}
