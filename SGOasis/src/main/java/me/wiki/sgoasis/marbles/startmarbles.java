package me.wiki.sgoasis.marbles;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class startmarbles {
    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 900;

    public static void beginmarbles() {
        startCountdown();
        tptomarbles.cancelTimers();
        SGOasis.game = "marbles";
        SGOasis.gameNoInter = "marbles";
        for (Player p : Bukkit.getOnlinePlayers()) {
            ItemStack clay = new ItemStack(Material.CLAY_BALL, 10);
            ItemMeta claymeta = clay.getItemMeta();
            claymeta.setDisplayName(p.getName());
            clay.setItemMeta(claymeta);
            p.getInventory().addItem(clay);
        }
    }
    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft == 899) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.stopAllSounds();
                        p.playSound(p.getLocation(), Sound.MUSIC_DISC_11, 1, 1);

                    }
                }
                if (timeLeft <= 0) {
                    timer.cancel();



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
    public static void playerWins(Player p) {
        dispatch("lp user " + p.getName() + " parent set default");
        p.teleport(new Location(Bukkit.getWorld("squidgames"), 0.5, 65, 0.5, 180, 0));
        intermission.clearInventoryExceptHelmet(p);

        Scoreboard.createBoard(p);
        Scoreboard.updateGame("Marbles");
    }
    private static void dispatch(String command) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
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
