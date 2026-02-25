package me.wiki.sgoasis.commands;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.hidenseek.starthidenseek;
import me.wiki.sgoasis.hidenseek.tptohidenseek;
import me.wiki.sgoasis.jumprope.tptojumprope;
import me.wiki.sgoasis.jumprope.startjumprope;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.cookie.tptocookie;
import me.wiki.sgoasis.cookie.startcookie;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.glass.tptoglass;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import me.wiki.sgoasis.mingle.tptomingle;
import me.wiki.sgoasis.marbles.startmarbles;
import me.wiki.sgoasis.marbles.tptomarbles;
import me.wiki.sgoasis.pentathlon.tptopentathlon;
import me.wiki.sgoasis.pvp.giveswords;
import me.wiki.sgoasis.pvp.startpvp;
import me.wiki.sgoasis.pvp.tptopvp;
import me.wiki.sgoasis.rlgl.startrlgl;
import me.wiki.sgoasis.rlgl.tptorlgl;
import me.wiki.sgoasis.rope.ropegetteams;
import me.wiki.sgoasis.rope.tptorope;
import me.wiki.sgoasis.rope.ropego;
import me.wiki.sgoasis.skysquid.startskysquid;
import me.wiki.sgoasis.skysquid.tptoskysquid;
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

public class opmenu2 implements CommandExecutor, Listener {

    Inventory opmenu2 = Bukkit.createInventory(null, 45, ChatColor.GOLD + "opmenu2");


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (group.getPlayerPrimaryGroup(p).equals("frontman")) {
                for (int i = 0; i < 45; i++) {
                    opmenu2.setItem(i, new ItemStack(Material.GRAY_STAINED_GLASS_PANE, 1));
                }
                opmenu2setup(opmenu2);
                p.openInventory(opmenu2);
            }
        }
        return false;
    }

    @EventHandler
    public void opmenu2Click(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;
        if (e.getView().getTitle().equals(ChatColor.GOLD + "opmenu2") && group.getPlayerPrimaryGroup((Player) e.getWhoClicked()).equals("frontman")) {

            e.setCancelled(true);

            if (e.getCurrentItem().getType().equals(Material.COMPASS)) {
                intermission.tptointermission();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.CYAN_CONCRETE)) {
                tptorlgl.teleportrlgl();
                playerJoins.removeOfflines();
                intermission.cancelTimers();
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
                tptopentathlon.teleporttopentathlon();
                playerJoins.removeOfflines();
                intermission.cancelTimers();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_0, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
            }
            if (e.getCurrentItem().getType().equals(Material.RED_CONCRETE)) {
                tptomingle.teleporttomingle();
                playerJoins.removeOfflines();
                intermission.cancelTimers();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_2, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);

            }
            if (e.getCurrentItem().getType().equals(Material.LIGHT_GRAY_CONCRETE)) {
                tptohidenseek.teleporttohidenseek();
                playerJoins.removeOfflines();
                intermission.cancelTimers();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_4, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
            }
            if (e.getCurrentItem().getType().equals(Material.LIGHT_GRAY_STAINED_GLASS)) {
                starthidenseek.beginhidenseek();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.WHITE_CONCRETE)) {
                tptojumprope.teleporttojumprope();
                playerJoins.removeOfflines();
                intermission.cancelTimers();

                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_7, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);

            }
            if (e.getCurrentItem().getType().equals(Material.WHITE_STAINED_GLASS)) {
                startjumprope.beginjumprope();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.BLUE_CONCRETE)) {
                tptoskysquid.teleporttoskysquid();
                playerJoins.removeOfflines();
                intermission.cancelTimers();
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        for (Player p : Bukkit.getOnlinePlayers()) {
                            p.stopAllSounds();
                            p.playSound(p.getLocation(), Sound.ITEM_TOTEM_USE, 1, 1);
                        }
                    }
                }.runTaskLater(SGOasis.getPlugin(), 100L);
            }
            if (e.getCurrentItem().getType().equals(Material.WOODEN_SWORD)) {
                giveswords.givethem();
            }
            if (e.getCurrentItem().getType().equals(Material.BLUE_STAINED_GLASS)) {
                startskysquid.beginskysquid();
                playerJoins.removeOfflines();
            }
            if (e.getCurrentItem().getType().equals(Material.CLOCK)) {
                timertostart.starttimer();
            }
        }
    }

    public void opmenu2setup(Inventory i) {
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

        ItemStack tptopentathlon = new ItemStack(Material.YELLOW_CONCRETE, 1);
        ItemMeta tptopentathlonmeta = tptopentathlon.getItemMeta();
        tptopentathlonmeta.setDisplayName(ChatColor.YELLOW + "TELEPORT TO PENTATHLON");
        tptopentathlon.setItemMeta(tptopentathlonmeta);
        i.setItem(12, tptopentathlon);

        ItemStack tptomingle = new ItemStack(Material.RED_CONCRETE, 1);
        ItemMeta tptominglemeta = tptomingle.getItemMeta();
        tptominglemeta.setDisplayName(ChatColor.RED + "TELEPORT TO MINGLE");
        tptomingle.setItemMeta(tptominglemeta);
        i.setItem(13, tptomingle);

        ItemStack tptohideandseek = new ItemStack(Material.LIGHT_GRAY_CONCRETE, 1);
        ItemMeta tptohideandseekmeta = tptohideandseek.getItemMeta();
        tptohideandseekmeta.setDisplayName(ChatColor.GRAY + "TELEPORT TO HIDE AND SEEK");
        tptohideandseek.setItemMeta(tptohideandseekmeta);
        i.setItem(14, tptohideandseek);

        ItemStack tptojump = new ItemStack(Material.WHITE_CONCRETE, 1);
        ItemMeta tptojumpmeta = tptojump.getItemMeta();
        tptojumpmeta.setDisplayName(ChatColor.WHITE + "TELEPORT TO JUMP ROPE");
        tptojump.setItemMeta(tptojumpmeta);
        i.setItem(15, tptojump);

        ItemStack tptoskysquid = new ItemStack(Material.BLUE_CONCRETE, 1);
        ItemMeta tptoskysquidmeta = tptoskysquid.getItemMeta();
        tptoskysquidmeta.setDisplayName(ChatColor.BLUE + "TELEPORT TO SKY SQUID");
        tptoskysquid.setItemMeta(tptoskysquidmeta);
        i.setItem(16, tptoskysquid);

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


        ItemStack starthideandseek = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS, 1);
        ItemMeta starthideandseekmeta = starthideandseek.getItemMeta();
        starthideandseekmeta.setDisplayName(ChatColor.GRAY + "START HIDE AND SEEK");
        starthideandseek.setItemMeta(starthideandseekmeta);
        i.setItem(23, starthideandseek);

        ItemStack startjump = new ItemStack(Material.WHITE_STAINED_GLASS, 1);
        ItemMeta startjumpmeta = startjump.getItemMeta();
        startjumpmeta.setDisplayName(ChatColor.WHITE + "START JUMP ROPE");
        startjump.setItemMeta(startjumpmeta);
        i.setItem(24, startjump);

        ItemStack startskysquid = new ItemStack(Material.BLUE_STAINED_GLASS, 1);
        ItemMeta startskysquidmeta = startskysquid.getItemMeta();
        startskysquidmeta.setDisplayName(ChatColor.BLUE + "START SKY SQUID");
        startskysquid.setItemMeta(startskysquidmeta);
        i.setItem(25, startskysquid);

    }
}
