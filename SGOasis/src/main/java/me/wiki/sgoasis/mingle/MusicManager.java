package me.wiki.sgoasis.mingle;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.SGOasis;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;

public class MusicManager {

    private static int taskId = -1;
    public static boolean musicOn = false;

    private static final Location musicLocation = new Location(
            Bukkit.getWorld("squidgames"),
            -601, 65, 300
    );

    public static void startMusic() {
        if (taskId != -1) return;

        musicOn = true;
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(
                SGOasis.getPlugin(),
                () -> {
                    Bukkit.getOnlinePlayers().forEach(player ->
                            player.playSound(musicLocation, Sound.BLOCK_NOTE_BLOCK_HARP, 10.0f, 0.8f)
                    );

                    Bukkit.getScheduler().runTaskLater(
                            SGOasis.getPlugin(),
                            () -> Bukkit.getOnlinePlayers().forEach(player ->
                                    player.playSound(musicLocation, Sound.BLOCK_NOTE_BLOCK_HARP, 10.0f, 0.5f)
                            ),
                            12L
                    );

                    Bukkit.getScheduler().runTaskLater(
                            SGOasis.getPlugin(),
                            () -> Bukkit.getOnlinePlayers().forEach(player ->
                                    player.playSound(musicLocation, Sound.BLOCK_NOTE_BLOCK_HARP, 10.0f, 1f)
                            ),
                            24
                    );
                },
                0L,
                20L
        );
    }

    public static void stopMusic() {
        if (taskId != -1) {
            musicOn = false;
            Bukkit.getScheduler().cancelTask(taskId);
            taskId = -1;
        }
    }
}
