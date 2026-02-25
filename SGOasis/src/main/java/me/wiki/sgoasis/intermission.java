package me.wiki.sgoasis;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.hidenseek.starthidenseek;
import me.wiki.sgoasis.jumprope.startjumprope;
import me.wiki.sgoasis.marbles.pairCommand;
import me.wiki.sgoasis.marbles.startmarbles;
import me.wiki.sgoasis.marbles.tptomarbles;
import me.wiki.sgoasis.pentathlon.pentathlongetteams;
import me.wiki.sgoasis.pentathlon.pentathlongo;
import me.wiki.sgoasis.rlgl.rlgl;
import me.wiki.sgoasis.rlgl.startrlgl;
import me.wiki.sgoasis.skysquid.skysquidstart;
import me.wiki.sgoasis.skysquid.startskysquid;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class intermission {
    private static final List<Timer> activeTimers = new ArrayList<>();
    static int intermissiontimeLeft = 180;
    public static void tptointermission() {

        for (Entity entity : Bukkit.getWorld("squidgames").getEntities()) {
            if (entity.getType() == EntityType.GIANT) {
                entity.remove();
            }
        }

        SGOasis.game = "intermission";


        if (!rlgl.eliminatedPlayers.isEmpty()) {
            rlgl.eliminatedPlayers.clear();
        }
        pairCommand.resetAllPairs();
        playerJoins.removeOfflines();
        pairCommand.pairedGroups.clear();
        pairCommand.pairedPlayers.clear();
        pentathlongetteams.redRespawn = new Location(Bukkit.getWorld("squidgames"), 0.5, 65.5, 0.5);
        pentathlongetteams.blueRespawn = new Location(Bukkit.getWorld("squidgames"), 0.5, 65.5, 0.5);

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
                                Scoreboard.updatePair("N/A", pl);
                            }
                            Scoreboard.updateGame("Intermission");
                        }
                    }.runTaskLater(SGOasis.getPlugin(), 10L);
                    Scoreboard.updateGame("Intermission");
                    intermissionTimer();
                    return;
                }

                int batchSize = Math.min(20, players.size());
                List<Player> batch = new ArrayList<>(players.subList(0, batchSize));
                batch.forEach(p -> {
                    p.teleport(new Location(Bukkit.getWorld("squidgames"), 0.5, 65, 0.5, 180, 0));
                    AttributeInstance attr = p.getAttribute(Attribute.GENERIC_ATTACK_KNOCKBACK);
                    if (attr != null) {
                        attr.setBaseValue(1);
                    }

                    if (playerJoins.isContestant(p)) {
                        setPlayerPrimaryGroup(p);
                        p.setGameMode(GameMode.ADVENTURE);
                        clearInventoryExceptHelmet(p);
                        p.clearActivePotionEffects();
                        p.setBedSpawnLocation(new Location(Bukkit.getWorld("squidgames"), 0.5, 65.5, 0.5));
                        p.setGlowing(false);
                        ItemStack chestplate = new ItemStack(Material.LEATHER_CHESTPLATE);
                        LeatherArmorMeta chestMeta = (LeatherArmorMeta) chestplate.getItemMeta();
                        chestMeta.setColor(Color.WHITE);
                        chestMeta.setUnbreakable(true);
                        chestplate.setItemMeta(chestMeta);

                        ItemStack leggings = new ItemStack(Material.LEATHER_LEGGINGS);
                        LeatherArmorMeta leggingsMeta = (LeatherArmorMeta) leggings.getItemMeta();
                        leggingsMeta.setColor(Color.WHITE);
                        leggingsMeta.setUnbreakable(true);
                        leggings.setItemMeta(leggingsMeta);

                        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
                        LeatherArmorMeta bootsMeta = (LeatherArmorMeta) boots.getItemMeta();
                        bootsMeta.setColor(Color.WHITE);
                        bootsMeta.setUnbreakable(true);
                        boots.setItemMeta(bootsMeta);

                        p.getInventory().setChestplate(chestplate);
                        p.getInventory().setLeggings(leggings);
                        p.getInventory().setBoots(boots);

                    }
                    if (group.getPlayerPrimaryGroup(p).equals("dead")) {
                        clearInventoryExceptHelmet(p);
                        p.setGlowing(false);
                        p.clearActivePotionEffects();
                        Bukkit.broadcastMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + p.getName() + " 8h @sgDeath");
                    }
                });
                players.subList(0, batchSize).clear();
            }
        }.runTaskTimer(SGOasis.getPlugin(), 0L, 40L);

    }



    public static void clearInventoryExceptHelmet(Player player) {
        PlayerInventory inventory = player.getInventory();

        ItemStack[] armorContents = inventory.getArmorContents();
        ItemStack helmet = armorContents[3];

        inventory.clear();
        player.setItemOnCursor(null);

        CraftingInventory craftingInventory = (CraftingInventory) player.getOpenInventory().getTopInventory();

        if (craftingInventory.getType() == InventoryType.CRAFTING) {
            craftingInventory.setItem(1, null);
            craftingInventory.setItem(2, null);
            craftingInventory.setItem(3, null);
            craftingInventory.setItem(4, null);
            player.updateInventory();
        }

        inventory.setItem(36, armorContents[0]);
        inventory.setItem(37, armorContents[1]);
        inventory.setItem(38, armorContents[2]);

    }
    public static void setPlayerPrimaryGroup(Player player) {
        String command = "lp user " + player.getName() + " parent set default";
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
    }
    public static void intermissionTimer() {
        cancelTimers();
        startrlgl.cancelTimers();
        tptomarbles.cancelTimers();
        startmarbles.cancelTimers();
        startglass.cancelTimers();
        pentathlongo.cancelTimers();
        starthidenseek.cancelTimers();
        startjumprope.cancelTimers();
        skysquidstart.cancelTimers();
        rlgl.finished.clear();
        rlgl.finished2.clear();
        startskysquid.stage = 1;


        intermissiontimeLeft = 180;
        Timer timer = new Timer();
        activeTimers.add(timer);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (intermissiontimeLeft == 176) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.playSound(p.getLocation(), Sound.MUSIC_DISC_13, 1, 1);
                    }
                }
                if (intermissiontimeLeft == 60) {
                    switch (SGOasis.gameNoInter) {
                        case "rlgl":
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_CHIRP, 1, 1);
                            }
                            break;
                        case "cookie":
                        case "pentathlon":
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_STRAD, 1, 1);
                            }
                            break;
                        case "rope":
                        case "mingle":
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_MELLOHI, 1, 1);
                            }
                            break;
                        case "marbles":
                        case "hidenseek":
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_CREATOR, 1, 1);
                            }
                            break;
                        case "glass":
                        case "jumprope":
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.stopAllSounds();
                                p.playSound(p.getLocation(), Sound.MUSIC_DISC_OTHERSIDE, 1, 1);
                            }
                            break;
                        }
                    }
                if (intermissiontimeLeft <= 0) {
                    timer.cancel();
                    }
                int minutes = intermissiontimeLeft / 60;
                int seconds = intermissiontimeLeft % 60;
                String formattedTime = String.format("%02d:%02d", minutes, seconds);
                Scoreboard.updateTime(formattedTime);
                intermissiontimeLeft--;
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
