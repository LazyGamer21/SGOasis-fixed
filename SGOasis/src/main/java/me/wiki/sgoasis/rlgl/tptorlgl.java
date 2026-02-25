package me.wiki.sgoasis.rlgl;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.commands.timertostart;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Giant;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class tptorlgl implements Listener {

    private static UUID giantUUID;
    public static void teleportrlgl() {
        intermission.cancelTimers();
        startrlgl.cancelTimers();
        timertostart.cancelTimers();

        SGOasis.game = "prerlgl";
        for (int x = -270; x >= -333; x--) {
            for (int y = 65; y <= 93; y++) {
                Location loc = new Location(Bukkit.getWorld("squidgames"), x, y, -312);
                if (loc.getBlock().getType() == Material.AIR) {
                    loc.getBlock().setType(Material.BARRIER);
                }
            }
        }



        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        new BukkitRunnable() {
            @Override
            public void run() {
                if (players.isEmpty()) {
                    this.cancel();
                    return;
                }

                int batchSize = Math.min(10, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), -301.5, 65.5, -304.5, 180, 0));
                    Scoreboard.createBoard(p);
                    Scoreboard.updateGame("Red Light, Green Light");
                    Scoreboard.updateTime("05:00");
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);


        spawnGiant();
        rlgl.toggler(Material.SLIME_BALL, "GREEN");
    }


    public static void spawnGiant() {
        Location location = new Location(Bukkit.getWorld("squidgames"), -300.5, 65, -463.5, 180, 0);

        if (Bukkit.getWorld("squidgames") == null) {
            System.out.println("World 'squidgames' is null. Ensure the world is loaded.");
            return;
        }

        World world = Bukkit.getWorld("squidgames");
        for (Entity e : world.getEntities()) {
            if (e instanceof Giant) {
                e.remove();
            }
        }


        Entity entity = Bukkit.getWorld("squidgames").spawnEntity(location, EntityType.GIANT);

        if (entity instanceof Giant) {
            Giant giant = (Giant) entity;

            giant.setInvulnerable(true);
            giant.setAI(false);
            giant.setGravity(false);
            giant.setCollidable(false);
            giant.setRemoveWhenFarAway(false);



            giantUUID = giant.getUniqueId();
            System.out.println("Spawning Giant at location: " + location);
        } else {
            System.out.println("Failed to spawn a Giant at location: " + location);
        }
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (event.getEntity().getType() == EntityType.GIANT) {
            event.setCancelled(true);
        }
    }

    public static UUID getGiantUUID() {
        return giantUUID;
    }
}
