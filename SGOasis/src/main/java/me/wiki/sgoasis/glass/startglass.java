package me.wiki.sgoasis.glass;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class startglass {

    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 600;

    public static void removeGlassAndSummonFallingBlocks() {
        int x1 = -4, y = 64, z1 = 232;
        int x2 = 3, z2 = 290;

        for (int x = x1; x <= x2; x++) {
            for (int z = z1; z <= z2; z++) {
                Block block = new Location(Bukkit.getWorld("squidgames"), x, y, z).getBlock();
                if (block.getType() == Material.LIGHT_BLUE_STAINED_GLASS || block.getType() == Material.LIGHT_BLUE_STAINED_GLASS_PANE) {
                    block.setType(Material.AIR);

                    FallingBlock fallingBlock = block.getWorld().spawnFallingBlock(block.getLocation(), Material.LIGHT_BLUE_STAINED_GLASS.createBlockData());
                    fallingBlock.setDropItem(false);
                    fallingBlock.setGravity(true);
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
                        removeGlassAndSummonFallingBlocks();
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


    public static void beginglass() {
        SGOasis.game = "glass";
        SGOasis.gameNoInter = "glass";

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
                    startCountdown();
                    fillBlocks(Bukkit.getWorld("squidgames"), Material.AIR, Material.BARRIER);

                    this.cancel();
                }
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
    }


    public static void fillBlocks(World world, Material material, Material replacement) {
        for (int x = -4; x <= 3; x++) {
            for (int z = 231; z <= 231; z++) {
                for (int y = 65; y <= 74; y++) {
                    Block block = world.getBlockAt(x, y, z);
                    if (block.getType() == replacement) {
                        block.setType(material);
                    }
                }
            }
        }
    }

}
