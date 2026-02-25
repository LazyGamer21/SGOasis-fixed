package me.wiki.sgoasis.hidenseek;

import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.nametag.NameTagManager;
import me.wiki.sgoasis.*;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.rlgl.rlgl;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Team;

import java.rmi.server.UID;
import java.util.*;

public class starthidenseek {

    private static final List<Timer> activeTimers = new ArrayList<>();
    public static List<UUID> redWinners = new ArrayList<>();
    public static NameTagManager ntm = TabAPI.getInstance().getNameTagManager();

    public static int timeLeft = 120;
    public static int timeLeft2 = 300;


    public static void beginhidenseek() {
        SGOasis.game = "hidenseek";
        SGOasis.gameNoInter = "hidenseek";

        intermission.cancelTimers();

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
                            Scoreboard.updateGame("Hide and Seek");
                            Scoreboard.updateTime("2:00");
                            this.cancel();
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    this.cancel();
                    startCountdown();
                    return;
                }
                int batchSize = Math.min(10, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(pl -> {

                    pl.stopAllSounds();
                    pl.playSound(pl.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_5, 1, 1);
                    if (group.getPlayerPrimaryGroup(pl).equalsIgnoreCase("hider")) {
                        pl.teleport(new Location(Bukkit.getWorld("squidgames"), 701.5, 65, 300.5));
                    }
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



    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft < 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
                    Bukkit.getScheduler().runTask(SGOasis.getPlugin(), () -> {
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&',"&c&lTime's up!"));
                        startCountdown2();
                    });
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

    public static void startCountdown2() {
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("seeker")) {
                p.teleport(new Location(Bukkit.getWorld("squidgames"), 701.5, 65, 300.5));
                Scoreboard.createBoard(p);
            }
            Scoreboard.updateGame("Hide and Seek");
            Scoreboard.updateTime("5:00");
        }

        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft2 < 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
                    Bukkit.getScheduler().runTask(SGOasis.getPlugin(), () -> {
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&',"&c&lTime's up!"));
                        endHidenSeek();
                    });
                    return;
                }

                int minutes = timeLeft2 / 60;
                int seconds = timeLeft2 % 60;
                String formattedTime = String.format("%02d:%02d", minutes, seconds);

                Scoreboard.updateTime(formattedTime);
                timeLeft2--;

            }
        }, 0, 1000);
    }

    public static void endHidenSeek() {
        for (Player p : Bukkit.getOnlinePlayers()) {

            new BukkitRunnable() {
                @Override
                public void run() {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.stopAllSounds();
                        p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_6, 1, 1);
                    }
                }
            }.runTaskLater(SGOasis.getPlugin(), 40L);
            if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("hider")) {
                p.teleport(new Location(Bukkit.getWorld("squidgames"), 615.5, 100, 302.5));
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + p.getName() + " parent set done");
                Scoreboard.createBoard(p);
            }
            Scoreboard.updateGame("Hide and Seek");
            Scoreboard.updateTime("00:00");
            if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("seeker")) {
                if (!redWinners.contains(p.getUniqueId())) {
                    playerPvp.deathProtocol(p);
                }
            }
        }
    }
}
