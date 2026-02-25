package me.wiki.sgoasis.pentathlon;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.pentathlon.pentathlonblue.blueconfirm;
import me.wiki.sgoasis.pentathlon.pentathlonred.redconfirm;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class pentathlongo implements CommandExecutor {

    private static final List<Timer> activeTimers = new ArrayList<>();

    public static int timeLeft = 420;

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            if (player.isOp()) {
                blueconfirm.confirmed = 0;
                redconfirm.confirmed = 0;
                startCountdown();
                pentathlongetteams.fillArea(player.getWorld(), Material.AIR);
                for (Player p : pentathlongetteams.currentPlayersRed) {
                    if (p != null) {

                        p.stopAllSounds();
                        p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_1, 1, 1);
                        p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                        p.sendTitle(
                                ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                ChatColor.WHITE + "PENTATHLON STARTED!",
                                10, 70, 20);
                        p.setBedSpawnLocation(new Location(player.getWorld(), -582, 65, -24), true);
                        pentathlongetteams.redRespawn = new Location(player.getWorld(), -582, 65, -24);
                        p.setGameMode(GameMode.SURVIVAL);
                    }
                }
                for (Player p : pentathlongetteams.currentPlayersBlue) {
                    if (p != null) {

                        p.stopAllSounds();
                        p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_1, 1, 1);
                        p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                        p.sendTitle(
                                ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                ChatColor.WHITE + "PENTATHLON STARTED!",
                                10, 70, 20);
                        p.setBedSpawnLocation(new Location(player.getWorld(), -672, 65, -24), true);
                        pentathlongetteams.blueRespawn = new Location(player.getWorld(), -672, 65, -24);
                        p.setGameMode(GameMode.SURVIVAL);
                    }
                }
            }
        }
        return true;
    }
    public static void startCountdown() {
        Timer timer = new Timer();
        activeTimers.add(timer);
        timeLeft = 420;
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft < 0) {
                    timer.cancel();
                    System.out.println("Time's up!");
                    Bukkit.getScheduler().runTask(SGOasis.getPlugin(), () -> {
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&',"&c&lTime's up!"));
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
}
