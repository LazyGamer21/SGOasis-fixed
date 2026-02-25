package me.wiki.sgoasis.rlgl;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class startrlgl {
    public static String light = "green";

    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 300;

    private static final Set<String> eliminatedPlayers = new HashSet<>();

    public static void startCountdown(World world) {


        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft <= 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
                    if (SGOasis.game.equals("rlgl")) {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            if (playerJoins.isContestant(p) && p.getLocation().getZ() > -460) {
                                if (!eliminatedPlayers.contains(p.getName())) {

                                    new BukkitRunnable() {
                                        @Override
                                        public void run() {
                                            Firework firework = p.getWorld().spawn(p.getLocation(), Firework.class);
                                            FireworkMeta meta = firework.getFireworkMeta();
                                            meta.setPower(1);
                                            firework.setFireworkMeta(meta);

                                            firework.addPassenger(p);

                                            eliminatedPlayers.add(p.getName());

                                            new BukkitRunnable() {
                                                @Override
                                                public void run() {
                                                    firework.detonate();


                                                    Bukkit.broadcastMessage(ChatColor.RED + "Player " + ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");

                                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + p.getName() + " 8h @sgDeath");

                                                    p.kickPlayer("You have lost, Thank you for participating!");
                                                }
                                            }.runTaskLater(SGOasis.getPlugin(), 25L);
                                        }
                                    }.runTask(SGOasis.getPlugin());
                                }
                            }
                        }
                    }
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

    public static void beginrlgl(Player p) {
        if (p.isOp() && SGOasis.game.equals("prerlgl")) {
            new BukkitRunnable() {
                int count = 5;

                @Override
                public void run() {
                    if (count > 0) {
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + count, "", 0, 20, 0);
                            pl.playSound(pl.getPlayer(), Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
                        }
                        count--;
                    } else {
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + "GO!", "", 0, 20, 0);
                            pl.playSound(pl.getPlayer(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
                        }
                        startCountdown(p.getWorld());

                        for (int x = -270; x >= -333; x--) {
                            for (int y = 65; y <= 93; y++) {
                                Location loc = new Location(Bukkit.getWorld("squidgames"), x, y, -312);
                                if (loc.getBlock().getType() == Material.BARRIER) {
                                    loc.getBlock().setType(Material.AIR);
                                }
                            }
                        }

                        SGOasis.game = "rlgl";
                        SGOasis.gameNoInter = "rlgl";
                        light = "green";

                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1.0F, 1.0F);
                            pl.sendTitle(ChatColor.translateAlternateColorCodes('&', "&A&LGO!"), "");
                        }

                        this.cancel();
                    }
                }
            }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
        }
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
