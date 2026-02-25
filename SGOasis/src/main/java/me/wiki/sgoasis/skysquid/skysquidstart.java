package me.wiki.sgoasis.skysquid;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class skysquidstart implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player p) {
            if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("frontman") || p.isOp()) {
                if (startskysquid.stage >= 1 && startskysquid.stage < 4) {
                    for (Player pl : Bukkit.getOnlinePlayers()) {
                        PotionEffect pot = new PotionEffect(PotionEffectType.REGENERATION, 21000000, 1);
                        pl.addPotionEffect(pot);
                        AttributeInstance attr = pl.getAttribute(Attribute.GENERIC_ATTACK_KNOCKBACK);
                        if (attr != null) {
                            attr.setBaseValue(1.25);
                        }
                    }
                    new BukkitRunnable() {
                        int count = 5;

                        @Override
                        public void run() {
                            if (count > 0) {
                                for (Player pl : Bukkit.getOnlinePlayers()) {
                                    pl.sendTitle("§a§l" + count, "", 0, 20, 10);
                                    pl.playSound(pl.getLocation(), Sound.UI_BUTTON_CLICK, 1, 1);
                                }
                                count--;
                            } else {
                                for (Player pl : Bukkit.getOnlinePlayers()) {
                                    pl.sendTitle("§a§lGO!", "", 0, 20, 10);
                                    pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
                                }
                                SGOasis.game = "skysquid";
                                SGOasis.gameNoInter = "skysquid";
                                startCountdown();
                                cancel();
                            }
                        }
                    }.runTaskTimer(SGOasis.getPlugin(), 0L, 20L);
                }
            }
        }
        return false;
    }
    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 120;

    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft < 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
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

}
