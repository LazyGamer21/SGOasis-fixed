package me.wiki.sgoasis.commands;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.cookie.tptocookie;
import me.wiki.sgoasis.cookie.startcookie;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.glass.tptoglass;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.marbles.startmarbles;
import me.wiki.sgoasis.marbles.tptomarbles;
import me.wiki.sgoasis.pvp.giveswords;
import me.wiki.sgoasis.pvp.startpvp;
import me.wiki.sgoasis.pvp.tptopvp;
import me.wiki.sgoasis.rlgl.startrlgl;
import me.wiki.sgoasis.rlgl.tptorlgl;
import me.wiki.sgoasis.rope.ropegetteams;
import me.wiki.sgoasis.rope.tptorope;
import me.wiki.sgoasis.rope.ropego;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class opmenu implements CommandExecutor, Listener {

    Inventory opmenu = Bukkit.createInventory(null, 45, ChatColor.GOLD + "opmenu");


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (group.getPlayerPrimaryGroup(p).equals("frontman")) {
                for (int i = 0; i < 45; i++) {
                    opmenu.setItem(i, new ItemStack(Material.GRAY_STAINED_GLASS_PANE, 1));
                }
                opmenusetup(opmenu);
                p.openInventory(opmenu);
            }
        }
        return false;
    }

    @EventHandler
    public void opmenuClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;
        if (e.getView().getTitle().equals(ChatColor.GOLD + "opmenu") && group.getPlayerPrimaryGroup((Player) e.getWhoClicked()).equals("frontman")) {

            e.setCancelled(true);

            if (e.getCurrentItem().getType().equals(Material.COMPASS)) {
                intermission.tptointermission();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.CYAN_CONCRETE)) {
                tptorlgl.teleportrlgl();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_BLOCKS, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);

            }
            if (e.getCurrentItem().getType().equals(Material.CYAN_STAINED_GLASS)) {
                startrlgl.beginrlgl((Player) e.getWhoClicked());
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.YELLOW_CONCRETE)) {
                tptocookie.teleporttocookie();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_FAR, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
                new BukkitRunnable() {
                    @Override
                    public void run() {
                List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        if (players.isEmpty()) {
                            this.cancel();

                            new BukkitRunnable() {
                                @Override
                                public void run() {
                                    for (Player pl : Bukkit.getOnlinePlayers()) {
                                        Scoreboard.createBoard(pl);
                                    }
                                }
                            }.runTaskLater(SGOasis.getPlugin(), 10L);
                            for (Player pl : Bukkit.getOnlinePlayers()) {
                                Scoreboard.createBoard(pl);
                            }
                            Scoreboard.updateGame("Dalgona");
                            Scoreboard.updateTime("N/A");
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_MALL, 1, 1);
                            }
                            Scoreboard.updateGame("Dalgona");
                            Scoreboard.updateTime("N/A");
                            return;
                        }

                        int batchSize = Math.min(20, players.size());
                        List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                        batch.forEach(p -> {
                            p.teleport(new Location(Bukkit.getWorld("squidgames"),0.5, 90, -397.5));
                        });
                        players.subList(0, batchSize).clear();
                        }
                    }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            Scoreboard.createBoard(pl);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 600L);
                Scoreboard.updateGame("Dalgona");
                Scoreboard.updateTime("N/A");

            }
            if (e.getCurrentItem().getType().equals(Material.YELLOW_STAINED_GLASS)) {
                startcookie.begincookie();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.RED_CONCRETE)) {
                tptorope.teleporttorope();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_STAL, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);

            }
            if (e.getCurrentItem().getType().equals(Material.LEAD)) {
                ropegetteams.ropefetch();
            }
            if (e.getCurrentItem().getType().equals(Material.RED_STAINED_GLASS)) {
                ropego.ropebegin();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.LIGHT_GRAY_CONCRETE)) {
                tptomarbles.teleporttomarbles();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_WARD, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
            }
            if (e.getCurrentItem().getType().equals(Material.LIGHT_GRAY_STAINED_GLASS)) {
                startmarbles.beginmarbles();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.WHITE_CONCRETE)) {
                tptoglass.teleporttoglass();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_WAIT, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);

            }
            if (e.getCurrentItem().getType().equals(Material.WHITE_STAINED_GLASS)) {
                startglass.beginglass();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.BLUE_CONCRETE)) {
                tptopvp.teleporttopvp();
                playerJoins.removeOfflines();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.MUSIC_DISC_5, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
            }
            if (e.getCurrentItem().getType().equals(Material.WOODEN_SWORD)) {
                giveswords.givethem();
            }
            if (e.getCurrentItem().getType().equals(Material.BLUE_STAINED_GLASS)) {
                startpvp.beginpvp();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.CLOCK)) {
                timertostart.starttimer();
            }
        }
    }

    public void opmenusetup(Inventory i) {
        ItemStack timer = new ItemStack(Material.CLOCK, 1);
        ItemMeta timermeta = timer.getItemMeta();
        timermeta.setDisplayName(ChatColor.AQUA + "TIMER TO START");
        timer.setItemMeta(timermeta);
        i.setItem(2, timer);

        ItemStack tptorlgl = new ItemStack(Material.CYAN_CONCRETE, 1);
        ItemMeta tptorlglmeta = tptorlgl.getItemMeta();
        tptorlglmeta.setDisplayName(ChatColor.AQUA + "TELEPORT TO RED LIGHT GREEN LIGHT");
        tptorlgl.setItemMeta(tptorlglmeta);
        i.setItem(11, tptorlgl);

        ItemStack tptocookie = new ItemStack(Material.YELLOW_CONCRETE, 1);
        ItemMeta tptocookiemeta = tptocookie.getItemMeta();
        tptocookiemeta.setDisplayName(ChatColor.YELLOW + "TELEPORT TO COOKIE");
        tptocookie.setItemMeta(tptocookiemeta);
        i.setItem(12, tptocookie);

        ItemStack tptorope = new ItemStack(Material.RED_CONCRETE, 1);
        ItemMeta tptoropemeta = tptorope.getItemMeta();
        tptoropemeta.setDisplayName(ChatColor.RED + "TELEPORT TO ROPE");
        tptorope.setItemMeta(tptoropemeta);
        i.setItem(13, tptorope);

        ItemStack tptomarbles = new ItemStack(Material.LIGHT_GRAY_CONCRETE, 1);
        ItemMeta tptomarblesmeta = tptomarbles.getItemMeta();
        tptomarblesmeta.setDisplayName(ChatColor.GRAY + "TELEPORT TO MARBLES");
        tptomarbles.setItemMeta(tptomarblesmeta);
        i.setItem(14, tptomarbles);

        ItemStack tptoglass = new ItemStack(Material.WHITE_CONCRETE, 1);
        ItemMeta tptoglassmeta = tptoglass.getItemMeta();
        tptoglassmeta.setDisplayName(ChatColor.WHITE + "TELEPORT TO GLASS");
        tptoglass.setItemMeta(tptoglassmeta);
        i.setItem(15, tptoglass);

        ItemStack tptopvp = new ItemStack(Material.BLUE_CONCRETE, 1);
        ItemMeta tptopvpmeta = tptopvp.getItemMeta();
        tptopvpmeta.setDisplayName(ChatColor.BLUE + "TELEPORT TO PVP");
        tptopvp.setItemMeta(tptopvpmeta);
        i.setItem(16, tptopvp);

        ItemStack tptointermission = new ItemStack(Material.COMPASS, 1);
        ItemMeta tptointermissionmeta = tptointermission.getItemMeta();
        tptointermissionmeta.setDisplayName(ChatColor.RED + "TELEPORT TO LOBBY");
        tptointermission.setItemMeta(tptointermissionmeta);
        i.setItem(18, tptointermission);

        ItemStack startrlgl = new ItemStack(Material.CYAN_STAINED_GLASS, 1);
        ItemMeta startrlglmeta = startrlgl.getItemMeta();
        startrlglmeta.setDisplayName(ChatColor.DARK_AQUA + "START RLGL");
        startrlgl.setItemMeta(startrlglmeta);
        i.setItem(20, startrlgl);

        ItemStack startcookie = new ItemStack(Material.YELLOW_STAINED_GLASS, 1);
        ItemMeta startcookiemeta = startcookie.getItemMeta();
        startcookiemeta.setDisplayName(ChatColor.YELLOW + "START COOKIE");
        startcookie.setItemMeta(startcookiemeta);
        i.setItem(21, startcookie);

        ItemStack getteams = new ItemStack(Material.LEAD, 1);
        ItemMeta getteamsmeta = getteams.getItemMeta();
        getteamsmeta.setDisplayName(ChatColor.RED + "GET TEAMS");
        getteams.setItemMeta(getteamsmeta);
        i.setItem(22, getteams);

        ItemStack startmarbles = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS, 1);
        ItemMeta startmarblesmeta = startmarbles.getItemMeta();
        startmarblesmeta.setDisplayName(ChatColor.GRAY + "START MARBLES");
        startmarbles.setItemMeta(startmarblesmeta);
        i.setItem(23, startmarbles);

        ItemStack startglass = new ItemStack(Material.WHITE_STAINED_GLASS, 1);
        ItemMeta startglassmeta = startglass.getItemMeta();
        startglassmeta.setDisplayName(ChatColor.WHITE + "START GLASS");
        startglass.setItemMeta(startglassmeta);
        i.setItem(24, startglass);

        ItemStack startpvp = new ItemStack(Material.BLUE_STAINED_GLASS, 1);
        ItemMeta startpvpmeta = startpvp.getItemMeta();
        startpvpmeta.setDisplayName(ChatColor.BLUE + "START PVP");
        startpvp.setItemMeta(startpvpmeta);
        i.setItem(25, startpvp);

        ItemStack startrope = new ItemStack(Material.RED_STAINED_GLASS, 1);
        ItemMeta startropemeta = startrope.getItemMeta();
        startropemeta.setDisplayName(ChatColor.RED + "START ROPE");
        startrope.setItemMeta(startropemeta);
        i.setItem(31, startrope);

        ItemStack giveswords = new ItemStack(Material.WOODEN_SWORD, 1);
        ItemMeta giveswordsmeta = giveswords.getItemMeta();
        giveswordsmeta.setDisplayName(ChatColor.BLUE + "GIVE SWORDS");
        giveswords.setItemMeta(giveswordsmeta);
        i.setItem(34, giveswords);
    }
}
