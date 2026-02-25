package me.wiki.sgoasis.hidenseek;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.rlgl.rlgl;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class tptohidenseek {
    public static void teleporttohidenseek() {
        SGOasis.game = "prehidenseek";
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
                    setRoles();
                    return;
                }
                int batchSize = Math.min(10, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(pl -> {
                    pl.teleport(new Location(Bukkit.getWorld("squidgames"), 615.5, 100, 302.5));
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

    public static void setRoles() {
        List<Player> players = Bukkit.getOnlinePlayers().stream()
                .filter(p -> group.getPlayerPrimaryGroup(p).equals("default"))
                .collect(Collectors.toList());

        Collections.shuffle(players);

        int half = players.size() / 2;

        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);

            boolean isSeeker = i < half;
            String groupName = isSeeker ? "seeker" : "hider";
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + p.getName() + " parent set " + groupName);

            ItemStack chestplate;
            if (isSeeker) {
                chestplate = new ItemStack(Material.CHAINMAIL_CHESTPLATE);
            } else {
                chestplate = new ItemStack(Material.LEATHER_CHESTPLATE);
                LeatherArmorMeta meta = (LeatherArmorMeta) chestplate.getItemMeta();
                if (meta != null) {
                    meta.setColor(Color.BLUE);
                    chestplate.setItemMeta(meta);
                }
            }

            p.getInventory().setChestplate(chestplate);

            if (isSeeker) {
                p.getInventory().addItem(new ItemStack(Material.WOODEN_SWORD));
            }
        }
    }



}
