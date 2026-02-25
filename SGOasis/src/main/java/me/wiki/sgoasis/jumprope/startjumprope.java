package me.wiki.sgoasis.jumprope;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.awt.*;
import java.util.*;
import java.util.List;

public class startjumprope {
    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 600;

    private static BukkitTask gravelTrailTask;
    private static BukkitTask trailSpawnerTask;

    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft < 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
                    cancelGravelTrail();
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


    public static void beginjumprope() {
        SGOasis.game = "jumprope";
        SGOasis.gameNoInter = "jumprope";
        cancelTimers();
        timeLeft = 300;

        new BukkitRunnable() {
            int count = 5;

            @Override
            public void run() {
                if (count > 0) {
                    for (Player pl : Bukkit.getOnlinePlayers()) {
                        pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + count, "", 0, 20, 0);
                        pl.playSound(pl.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1, 1);
                    }
                    count--;
                } else {
                    for (Player pl : Bukkit.getOnlinePlayers()) {
                        pl.sendTitle(ChatColor.GREEN.toString() + ChatColor.BOLD + "GO!", "", 0, 20, 0);
                        pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
                        pl.playSound(pl.getLocation(), Sound.BLOCK_PORTAL_TRAVEL, 1, 1);
                        pl.playSound(pl.getLocation(), Sound.ENTITY_EVOKER_PREPARE_WOLOLO, 1, 1);
                    }

                    startCountdown();
                    tptojumprope.fillObstacle(Material.AIR);

                    trailSpawnerTask = new BukkitRunnable() {
                        @Override
                        public void run() {
                            if (!SGOasis.game.equals("jumprope")) {
                                this.cancel();
                                trailSpawnerTask = null;
                                return;
                            }
                            summonGravelTrail(SGOasis.getPlugin());
                        }
                    }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);

                    this.cancel();
                }
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
    }

    public static void summonStatues() {
        World world = Bukkit.getWorld("squidgames");

        Location drownedLoc = new Location(world, 690.5, 65, 0.5, 90, 0);
        Drowned drowned = (Drowned) world.spawnEntity(drownedLoc, EntityType.DROWNED);
        drowned.setAI(false);
        drowned.setSilent(true);
        drowned.getAttribute(Attribute.GENERIC_SCALE).setBaseValue(6);
        drowned.setPersistent(true);
        drowned.customName(Component.text("Statue_Drowned"));
        drowned.setCustomNameVisible(false);
        drowned.setBaby(false);
        drowned.setInvulnerable(true);

        Location huskLoc = new Location(world, 606.5, 65, 0.5, -90, 0);
        Husk husk = (Husk) world.spawnEntity(huskLoc, EntityType.HUSK);
        husk.setAI(false);
        husk.setSilent(true);
        husk.getAttribute(Attribute.GENERIC_SCALE).setBaseValue(6);
        husk.setPersistent(true);
        husk.customName(Component.text("Statue_Husk"));
        husk.setCustomNameVisible(false);
        husk.setBaby(false);
        husk.setInvulnerable(true);


        drowned.addScoreboardTag("statue");
        husk.addScoreboardTag("statue");
    }
    public static void removeStatues() {
        World world = Bukkit.getWorld("squidgames");
        for (Entity entity : world.getEntities()) {
            if (!(entity instanceof LivingEntity)) continue;
            if (!entity.getScoreboardTags().contains("statue")) continue;
            entity.remove();
        }
    }


    public static void summonGravelTrail(JavaPlugin plugin) {
        World world = Bukkit.getWorld("squidgames");

        double startZ = 12.5;
        double y = 65.4;
        double startX = 615.5;
        double endX = 682.5;

        int durationTicks = 60;
        double targetZ = -11.5;

        gravelTrailTask = new BukkitRunnable() {
            int tick = 0;

            @Override
            public void run() {
                if (tick >= durationTicks) {
                    cancel();
                    gravelTrailTask = null;
                    return;
                }

                double t = (double) tick / durationTicks;
                double currentZ = startZ + (targetZ - startZ) * t;

                for (double x = startX; x <= endX; x += 0.5) {
                    Location loc = new Location(world, x, y, currentZ);
                    world.spawnParticle(Particle.CRIT, loc, 1, 0, 0, 0, 0);

                    for (Player player : Bukkit.getOnlinePlayers()) {
                        if (!player.getWorld().equals(world)) continue;
                        if (player.getLocation().distance(loc) <= 0.6) {
                            Vector velocity = new Vector(0, 0.8, -1);
                            player.setVelocity(velocity);
                        }
                    }
                }

                tick++;
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    public static void cancelGravelTrail() {
        if (gravelTrailTask != null) {
            gravelTrailTask.cancel();
            gravelTrailTask = null;
        }
    }



}
