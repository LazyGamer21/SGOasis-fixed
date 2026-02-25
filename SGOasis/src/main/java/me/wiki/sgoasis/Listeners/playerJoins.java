package me.wiki.sgoasis.Listeners;

import com.earth2me.essentials.Essentials;
import me.neznamy.tab.shared.features.proxy.message.PlayerJoin;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.commands.timertostart;
import me.wiki.sgoasis.playerPvp;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.number;
import me.wiki.sgoasis.cookie.startcookie;
import org.bukkit.*;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class playerJoins implements Listener {

    public static List<UUID> disconnected = new ArrayList<>();
    public static HashMap<UUID, Long> disconnectedTimes = new HashMap<>();
    public static List<UUID> contestants = new ArrayList<>();
    public static HashMap<UUID, Location> disconnectLoc = new HashMap<>();
    public static HashMap<UUID, ItemStack> disconnectedHead = new HashMap<>();



    public static int playerCount = 0;

    Essentials essentials;
    public playerJoins() {
        this.essentials = SGOasis.getPlugin(SGOasis.class).getEssentials();
    }

    public static Map<UUID, String> playernums = new HashMap<>();
    public static int maxPlayerAmount = 0;


    // BOSSBAR MANAGEMENT

    public static BossBar bossbar = Bukkit.createBossBar(ChatColor.AQUA + "" + ChatColor.BOLD +
            (playerCount) + " Players Remaining", BarColor.RED, BarStyle.SOLID);

    @EventHandler
    public void playerJoins(PlayerJoinEvent e) {
        Player p = e.getPlayer();

        World squidWorld = Bukkit.getWorld("squidgames");
        if (squidWorld != null) {
            p.teleport(new Location(squidWorld, 0.5, 65, 0.5, 180, 0));
        } else {
            SGOasis.sendToAdmins("CRITICAL: World 'squidgames' not found!");
        }

        p.setGameMode(GameMode.ADVENTURE);

        //!DEBUG
        SGOasis.sendToAdmins("player joined");
        if (SGOasis.game.equals("pregame")) {
            // give player the scoreboard
            //!DEBUG
            SGOasis.sendToAdmins("giving scoreboard");
            Scoreboard.createBoard(p);
        }

        if (essentials == null) {
            SGOasis.sendToAdmins("CRITICAL: Essentials plugin not found!");
        }

        playerPvp.givePersistentEffect(p, PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1);

        String primaryGroup = group.getPlayerPrimaryGroup(p);
        boolean isNumericGroup = primaryGroup != null && primaryGroup.matches("\\d+");

        if (SGOasis.game.equals("pregame") && !contestants.contains(p.getUniqueId())) {
            if (isContestant(p) || isNumericGroup) {
                contestants.add(p.getUniqueId());
            }
        }
        if (!SGOasis.game.equals("pregame") && !contestants.contains(p.getUniqueId())) {
            if (isContestant(p) || isNumericGroup) {
                p.kickPlayer("Sorry, The event has already begun!");
            }
        }
        if (SGOasis.game.equals("pregame") && timertostart.timeLeft > 65) {
            p.stopAllSounds();
            p.playSound(p.getLocation(), Sound.MUSIC_DISC_13, 1, 1);
        }
        if (SGOasis.game.equals("pregame") && timertostart.timeLeft < 59) {
            p.stopAllSounds();
            p.playSound(p.getLocation(), Sound.MUSIC_DISC_CAT, 1, 1);
        }

        if (isContestant(p) || isNumericGroup) {
            if (disconnected.contains(p.getUniqueId())) {
                disconnected.remove(p.getUniqueId());
                if (!SGOasis.game.equals("intermission") && !SGOasis.game.equals("pregame")) {
                    p.teleport(disconnectLoc.get(p.getUniqueId()));
                    p.getInventory().setHelmet(disconnectedHead.get(p.getUniqueId()));
                }
            }
            if (disconnectedTimes.containsKey(p.getUniqueId())) {
                if (System.currentTimeMillis() - disconnectedTimes.get(p.getUniqueId()) > 30000) {
                    playerPvp.deathProtocol(p);
                    disconnectedTimes.remove(p.getUniqueId());
                }
            }
            if (SGOasis.game.equals("cookie")) {
                if (startcookie.doneamount < 3) {
                    switch (group.getPlayerPrimaryGroup(p)) {
                        case "circle":
                            if (startcookie.circleFilled) {
                                String cmd = "lp user " + p.getName() + " parent set done";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                p.clearActivePotionEffects();
                            }
                            break;

                            case "triangle":
                                if (startcookie.triangleFilled) {
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                    p.clearActivePotionEffects();
                                }
                                break;
                            case "star":
                                if (startcookie.starFilled) {
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                    p.clearActivePotionEffects();
                                }
                                break;
                            case "umbrella":
                                if (startcookie.umbrellaFilled) {
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                    p.clearActivePotionEffects();
                                }
                                break;
                    }
                }else{
                    switch (group.getPlayerPrimaryGroup(p)) {
                        case "circle":
                            if (startcookie.loser.equals("circle")) {
                                String cmd = "lp user " + p.getName() + " parent set dead";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.setGlowing(true);
                                p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));
                            }
                            break;
                        case "triangle":
                            if (startcookie.loser.equals("triangle")) {
                                String cmd = "lp user " + p.getName() + " parent set dead";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.setGlowing(true);
                                p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));
                            }
                            break;
                        case "star":
                            if (startcookie.loser.equals("star")) {
                                String cmd = "lp user " + p.getName() + " parent set dead";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.setGlowing(true);
                                p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));
                            }
                            break;
                        case "umbrella":
                            if (startcookie.loser.equals("umbrella")) {
                                String cmd = "lp user " + p.getName() + " parent set dead";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.setGlowing(true);
                                p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));
                            }
                            break;
                    }
                }
            }
        }

        e.setJoinMessage(ChatColor.GRAY + "[" + ChatColor.GREEN + "+" + ChatColor.GRAY + "] " + ChatColor.GRAY + e.getPlayer().getName());
        bossbar.addPlayer(p);
        if (isContestant(p)) {
            playerCount += 1;

            Scoreboard.updatePlayers(playerCount);
            bossbar.setTitle(ChatColor.AQUA + "" + ChatColor.BOLD + (playerCount) + " Players Remaining");

            // CUSTOM NUMBERS SYSTEM
            if (!playernums.containsKey(p.getUniqueId())) {
                String playernum = String.valueOf(maxPlayerAmount + 1);

                if (p.getDisplayName().equals(p.getName()) && maxPlayerAmount+1 < 10) {
                    String displayName = "00" + playernum;
                    p.setDisplayName(displayName);
                    essentials.getUser(p.getUniqueId()).setNickname(displayName);
                }
                if (p.getDisplayName().equals(p.getName()) && maxPlayerAmount+1 >= 10 && maxPlayerAmount+1 < 100) {
                    String displayName = "0" + playernum;
                    p.setDisplayName(displayName);
                    essentials.getUser(p.getUniqueId()).setNickname(displayName);

                }
                if (p.getDisplayName().equals(p.getName()) && maxPlayerAmount+1 >= 100) {
                    p.setDisplayName(playernum);
                    essentials.getUser(p.getUniqueId()).setNickname(playernum);
                }

                playernums.put(p.getUniqueId(), playernum);
                maxPlayerAmount += 1;
            }else{
                String playernum = playernums.get(p.getUniqueId());
                if (p.getDisplayName().equals(p.getName())) {

                    if (Integer.parseInt(playernums.get(p.getUniqueId())) < 10) {

                        String displayName = "00" + playernum;
                        p.setDisplayName(displayName);
                        essentials.getUser(p.getUniqueId()).setNickname(displayName);
                    }
                    if (Integer.parseInt(playernums.get(p.getUniqueId())) >= 10 && Integer.parseInt(playernums.get(p.getUniqueId())) < 100) {
                        String displayName = "0" + playernum;
                        p.setDisplayName(displayName);
                        essentials.getUser(p.getUniqueId()).setNickname(displayName);
                    }
                    if (Integer.parseInt(playernums.get(p.getUniqueId())) >= 100) {
                        p.setDisplayName(playernum);
                        essentials.getUser(p.getUniqueId()).setNickname(playernum);
                    }
                }
            }
            // Delay the paste by 2 ticks (0.1 seconds) to ensure the join process is finished
            final int currentCount = playerCount;
            Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(SGOasis.class), () -> {
                number.pasteCombo(currentCount);
            }, 2L);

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

            String cmd = "lp user " + p.getName() + " parent set default";
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
            if (!SGOasis.game.equals("cookie")) {
                p.getInventory().setHelmet(new ItemStack(Material.AIR, 1));
            }

            if (SGOasis.game.equals("pregame")) {
                p.setBedSpawnLocation(new Location(p.getWorld(), 0.5, 66, 0.5), true);

            }


        }else{
        }
        Bukkit.getScheduler().runTask(SGOasis.getPlugin(SGOasis.class), () -> {
            Scoreboard.createBoard(e.getPlayer());
        });
    }

    @EventHandler
    public void preventArmorRemoval(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;
        InventoryType.SlotType slotType = e.getSlotType();
        if (slotType == InventoryType.SlotType.ARMOR) {
            if (isContestant((Player) e.getWhoClicked())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onFoodChange(FoodLevelChangeEvent e) {
        e.setCancelled(true);
    }

    @EventHandler
    public void playerLeaves(PlayerQuitEvent e) {
        Player p = e.getPlayer();
        e.setQuitMessage(ChatColor.GRAY + "[" + ChatColor.RED + "-" + ChatColor.GRAY + "] " + ChatColor.GRAY + p.getName());

        String primaryGroup = group.getPlayerPrimaryGroup(p);
        boolean isNumericGroup = primaryGroup.matches("\\d+");

        if (isContestant(p) || isNumericGroup) {
            playerCount -= 1;
            // ensure player count doesn't go negative due to TRASHHH coding (wasn't me - lazy)
            if (playerCount < 0) {
                playerCount = 0;
            }
            Scoreboard.updatePlayers(playerCount);
            number.pasteCombo(playerCount);
            bossbar.setTitle(ChatColor.AQUA + "" + ChatColor.BOLD + playerCount + " Players Remaining");
            switch (SGOasis.game) {
                case "pregame":
                    break;
                case "pvp", "glass", "preglass", "prepvp", "rope", "prerope", "precookie", "mingle", "premingle", "hidenseek", "prehidenseek", "skysquid", "preskysquid":
                    playerPvp.deathProtocol(p);
                default:
                    disconnected.add(p.getUniqueId());
                    disconnectedTimes.put(p.getUniqueId(), System.currentTimeMillis());
                    disconnectLoc.put(p.getUniqueId(), p.getLocation());
                    disconnectedHead.put(p.getUniqueId(), p.getInventory().getHelmet());
                    break;
            }
        }
    }

    public static boolean isContestant(Player s) {
        List<String> playerRoles = Arrays.asList("done", "dead", "player", "default", "red", "blue", "circle", "triangle", "umbrella", "star", "hider", "seeker", "1", "2", "3", "4", "5");
        return playerRoles.contains(group.getPlayerPrimaryGroup(s));
    }
    public static void removeOfflines() {
        for (UUID p : disconnected) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + Bukkit.getOfflinePlayer(p).getName() + " parent set default");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + Bukkit.getOfflinePlayer(p).getName() + " 8h @sgDeath");
        }
    }
}
