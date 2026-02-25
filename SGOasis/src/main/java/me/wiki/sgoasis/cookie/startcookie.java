package me.wiki.sgoasis.cookie;

import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.pentathlon.pentathlongetteams;
import me.wiki.sgoasis.playerPvp;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.group;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

public class startcookie implements Listener {
    private final LuckPerms luckPerms;
    public startcookie(LuckPerms luckPerms) {
        this.luckPerms = luckPerms;
    }
    public static List<List<Player>> groups = new ArrayList<>();

    public static List<Player> Circle = new ArrayList<>();
    public static List<Player> Triangle = new ArrayList<>();
    public static List<Player> Star = new ArrayList<>();
    public static List<Player> Umbrella = new ArrayList<>();
    

    private static final int circlemaxX2 = -32;
    private static final int circlemaxY2 = 66;
    private static final int circlemaxZ2 = -426;
    private static final int circleminX2 = -46;
    private static final int circleminY2 = 66;
    private static final int circleminZ2 = -440;

    private static final int circlemaxX1 = -32;
    private static final int circlemaxY1 = 57;
    private static final int circlemaxZ1 = -448;
    private static final int circleminX1 = -46;
    private static final int circleminY1 = 57;
    private static final int circleminZ1 = -462;

    private static final int trianglemaxX2 = -6;
    private static final int trianglemaxY2 = 66;
    private static final int trianglemaxZ2 = -426;
    private static final int triangleminX2 = -20;
    private static final int triangleminY2 = 66;
    private static final int triangleminZ2 = -440;

    private static final int trianglemaxX1 = -6;
    private static final int trianglemaxY1 = 57;
    private static final int trianglemaxZ1 = -448;
    private static final int triangleminX1 = -20;
    private static final int triangleminY1 = 57;
    private static final int triangleminZ1 = -462;

    private static final int starmaxX2 = 20;
    private static final int starmaxY2 = 66;
    private static final int starmaxZ2 = -426;
    private static final int starminX2 = 6;
    private static final int starminY2 = 66;
    private static final int starminZ2 = -440;

    private static final int starmaxX1 = 20;
    private static final int starmaxY1 = 57;
    private static final int starmaxZ1 = -448;
    private static final int starminX1 = 6;
    private static final int starminY1 = 57;
    private static final int starminZ1 = -462;

    private static final int umbrellamaxX2 = 44;
    private static final int umbrellamaxY2 = 66;
    private static final int umbrellamaxZ2 = -426;
    private static final int umbrellaminX2 = 32;
    private static final int umbrellaminY2 = 66;
    private static final int umbrellaminZ2 = -440;

    private static final int umbrellamaxX1 = 46;
    private static final int umbrellamaxY1 = 57;
    private static final int umbrellamaxZ1 = -448;
    private static final int umbrellaminX1 = 32;
    private static final int umbrellaminY1 = 57;
    private static final int umbrellaminZ1 = -462;

    public static int doneamount;
    
    public static void begincookie() {
        if (SGOasis.game.equals("precookie")) {
            SGOasis.game = "cookie";
            SGOasis.gameNoInter = "cookie";

            doneamount = 0;
            List<Player> defaultPlayers = new ArrayList<>();
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (group.getPlayerPrimaryGroup(p).equals("default")) {
                    defaultPlayers.add(p);
                }
            }

            int totalPlayers = defaultPlayers.size();
            int groupSize = totalPlayers / 4;
            int remainder = totalPlayers % 4;

            int startIndex = 0;

            for (int i = 0; i < 4; i++) {
                int currentGroupSize = groupSize + (i < remainder ? 1 : 0);
                List<Player> group = defaultPlayers.subList(startIndex, startIndex + currentGroupSize);
                groups.add(group);
                startIndex += currentGroupSize;
            }

            for (Player p : groups.get(0)) {
                if (p != null) {
                    Circle.add(p);
                    String cmd = "lp user " + p.getName() + " parent set circle";
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                }
            }

            for (Player p : groups.get(1)) {
                if (p != null) {

                    Triangle.add(p);
                    String cmd = "lp user " + p.getName() + " parent set triangle";
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                }
            }

            for (Player p : groups.get(2)) {
                if (p != null) {

                    Star.add(p);
                    String cmd = "lp user " + p.getName() + " parent set star";
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                }
            }

            for (Player p : groups.get(3)) {
                if (p != null) {
                    Umbrella.add(p);
                    String cmd = "lp user " + p.getName() + " parent set umbrella";
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                }
            }


            for (Player p : Circle) {
                if (p != null) {

                    p.setGameMode(GameMode.SURVIVAL);
                    p.getInventory().setHelmet(new ItemStack(Material.GREEN_TERRACOTTA));
                    playerPvp.givePersistentEffect(p, PotionEffectType.RESISTANCE, Integer.MAX_VALUE, 0);

                    ItemStack woodenSword = new ItemStack(Material.WOODEN_SWORD);
                    ItemMeta swordMeta = woodenSword.getItemMeta();
                    if (swordMeta != null) {
                        swordMeta.setUnbreakable(true);
                        woodenSword.setItemMeta(swordMeta);
                    }
                    p.getInventory().addItem(woodenSword);



                    Location spawnLocation = new Location(p.getWorld(), -38.5, 67, -441.5);
                    p.teleport(spawnLocation);
                    p.setRespawnLocation(spawnLocation, true);
                    p.sendTitle(ChatColor.YELLOW + "CIRCLE", "");

                }
            }

            for (Player p : Triangle) {
                if (p != null) {

                    p.setGameMode(GameMode.SURVIVAL);
                    p.getInventory().setHelmet(new ItemStack(Material.RED_TERRACOTTA));
                    playerPvp.givePersistentEffect(p, PotionEffectType.RESISTANCE, Integer.MAX_VALUE, 0);

                    ItemStack woodenSword = new ItemStack(Material.WOODEN_SWORD);
                    ItemMeta swordMeta = woodenSword.getItemMeta();
                    if (swordMeta != null) {
                        swordMeta.setUnbreakable(true);
                        woodenSword.setItemMeta(swordMeta);
                    }
                    p.getInventory().addItem(woodenSword);



                    Location spawnLocation = new Location(p.getWorld(), -12.5, 67, -441.5);
                    p.teleport(spawnLocation);
                    p.setRespawnLocation(spawnLocation, true);
                    p.sendTitle(ChatColor.DARK_AQUA + "TRIANGLE", "");
                }
            }

            for (Player p : Star) {
                if (p != null) {

                    p.setGameMode(GameMode.SURVIVAL);
                    p.getInventory().setHelmet(new ItemStack(Material.YELLOW_TERRACOTTA));
                    playerPvp.givePersistentEffect(p, PotionEffectType.RESISTANCE, Integer.MAX_VALUE, 0);

                    ItemStack woodenSword = new ItemStack(Material.WOODEN_SWORD);
                    ItemMeta swordMeta = woodenSword.getItemMeta();
                    if (swordMeta != null) {
                        swordMeta.setUnbreakable(true);
                        woodenSword.setItemMeta(swordMeta);
                    }
                    p.getInventory().addItem(woodenSword);



                    Location spawnLocation = new Location(p.getWorld(), 13.5, 67, -441.5);
                    p.teleport(spawnLocation);
                    p.setRespawnLocation(spawnLocation, true);
                    p.sendTitle(ChatColor.RED + "STAR", "");
                }
            }

            for (Player p : Umbrella) {
                if (p != null) {

                    p.setGameMode(GameMode.SURVIVAL);
                    p.getInventory().setHelmet(new ItemStack(Material.BLUE_TERRACOTTA));
                    playerPvp.givePersistentEffect(p, PotionEffectType.RESISTANCE, Integer.MAX_VALUE, 0);

                    ItemStack woodenSword = new ItemStack(Material.WOODEN_SWORD);
                    ItemMeta swordMeta = woodenSword.getItemMeta();
                    if (swordMeta != null) {
                        swordMeta.setUnbreakable(true);
                        woodenSword.setItemMeta(swordMeta);
                    }
                    p.getInventory().addItem(woodenSword);



                    Location spawnLocation = new Location(p.getWorld(), 39.5, 67, -441.5);
                    p.teleport(spawnLocation);
                    p.setRespawnLocation(spawnLocation, true);
                    p.sendTitle(ChatColor.GREEN + "UMBRELLA", "");
                }
            }
            prestartcookie.prebegincookie();
            for (Player p : Bukkit.getOnlinePlayers()) {
                Scoreboard.createBoard(p);
            }
            Scoreboard.updateGame("Dalgona");
            Scoreboard.updateTime("N/A");
        }
    }

    public static boolean circleFilled = false;
    public static boolean triangleFilled = false;
    public static boolean starFilled = false;
    public static boolean umbrellaFilled = false;
    public static String loser;
    public static boolean elimsDone = false;

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (SGOasis.game.equals("cookie")) {

            if (isInArea(event.getBlock().getLocation(), circleminX1, circleminY1, circleminZ1, circlemaxX1, circlemaxY1, circlemaxZ1) ||
                    isInArea(event.getBlock().getLocation(), circleminX2, circleminY2, circleminZ2, circlemaxX2, circlemaxY2, circlemaxZ2)) {

                if (!Objects.equals(group.getPlayerPrimaryGroup(event.getPlayer()), "circle")) {
                    if (!event.getPlayer().isOp()) {
                        event.setCancelled(true);
                        return;
                    }
                }


                if (areAreasIdenticalCircle(event.getBlock().getWorld()) && !circleFilled) {
                    if (doneamount < 3) {
                        circleFilled = true;
                        doneamount += 1;
                        for (Player p : Circle) {
                            if (p != null) {
                                summonFirework(p, Color.GREEN);
                                String cmd = "lp user " + p.getName() + " parent set done";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                p.clearActivePotionEffects();
                            }
                        }
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            player.sendActionBar(ChatColor.GREEN + "" + ChatColor.BOLD + "CIRCLE PASSED!");
                        }
                    }
                }
            }
            if (isInArea(event.getBlock().getLocation(), triangleminX1, triangleminY1, triangleminZ1, trianglemaxX1, trianglemaxY1, trianglemaxZ1) ||
                    isInArea(event.getBlock().getLocation(), triangleminX2, triangleminY2, triangleminZ2, trianglemaxX2, trianglemaxY2, trianglemaxZ2)) {

                if (!Objects.equals(group.getPlayerPrimaryGroup(event.getPlayer()), "triangle")) {
                    if (!event.getPlayer().isOp()) {
                        event.setCancelled(true);
                        return;
                    }
                }


                if (areAreasIdenticalTriangle(event.getBlock().getWorld()) && !triangleFilled) {
                    if (doneamount < 3) {
                        triangleFilled = true;
                        doneamount += 1;
                        for (Player p : Triangle) {
                            if (p != null) {
                                summonFirework(p, Color.RED);
                                String cmd = "lp user " + p.getName() + " parent set done";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                p.clearActivePotionEffects();
                            }
                        }
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            player.sendActionBar(ChatColor.RED + "" + ChatColor.BOLD + "TRIANGLE PASSED!");
                        }
                    }
                }
            }
            if (isInArea(event.getBlock().getLocation(), starminX1, starminY1, starminZ1, starmaxX1, starmaxY1, starmaxZ1) ||
                    isInArea(event.getBlock().getLocation(), starminX2, starminY2, starminZ2, starmaxX2, starmaxY2, starmaxZ2)) {

                if (!Objects.equals(group.getPlayerPrimaryGroup(event.getPlayer()), "star")) {
                    if (!event.getPlayer().isOp()) {
                        event.setCancelled(true);
                        return;
                    }
                }

                if (areAreasIdenticalStar(event.getBlock().getWorld()) && !starFilled) {
                    if (doneamount < 3) {
                        starFilled = true;
                        doneamount += 1;
                        for (Player p : Star) {
                            if (p != null) {
                                summonFirework(p, Color.YELLOW);
                                String cmd = "lp user " + p.getName() + " parent set done";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                p.clearActivePotionEffects();
                            }
                        }
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            player.sendActionBar(ChatColor.YELLOW + "" + ChatColor.BOLD + "STAR PASSED!");
                        }
                    }
                }
            }
            if (isInArea(event.getBlock().getLocation(), umbrellaminX1, umbrellaminY1, umbrellaminZ1, umbrellamaxX1, umbrellamaxY1, umbrellamaxZ1) ||
                    isInArea(event.getBlock().getLocation(), umbrellaminX2, umbrellaminY2, umbrellaminZ2, umbrellamaxX2, umbrellamaxY2, umbrellamaxZ2)) {

                if (!Objects.equals(group.getPlayerPrimaryGroup(event.getPlayer()), "umbrella")) {
                    if (!event.getPlayer().isOp()) {
                        event.setCancelled(true);
                        return;
                    }
                }

                if (areAreasIdenticalUmbrella(event.getBlock().getWorld()) && !umbrellaFilled) {
                    if (doneamount < 3) {
                        umbrellaFilled = true;
                        doneamount += 1;
                        for (Player p : Umbrella) {
                            if (p != null) {
                                summonFirework(p, Color.BLUE);
                                String cmd = "lp user " + p.getName() + " parent set done";
                                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                playerPvp.removePersistentEffect(p, PotionEffectType.RESISTANCE);
                                p.clearActivePotionEffects();
                            }
                        }
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            player.sendActionBar(ChatColor.DARK_AQUA + "" + ChatColor.BOLD + "UMBRELLA PASSED!");
                        }
                    }
                }
            }
        }
        checkToEliminate();
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (SGOasis.game.equals("cookie")) {
            Location blockLocation = event.getBlock().getLocation();

            AtomicBoolean shapeCorrect = new AtomicBoolean(false);

            if (validChecks.circleCheck(blockLocation, event, group.getPlayerPrimaryGroup(event.getPlayer()))) {
                Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {


                    if (areAreasIdenticalCircle(event.getBlock().getWorld()) && !circleFilled) {
                        if (doneamount < 3) {
                            circleFilled = true;
                            doneamount += 1;
                            for (Player p : Circle) {
                                if (p != null) {
                                    summonFirework(p, Color.GREEN);
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                }
                            }
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                player.sendActionBar(ChatColor.GREEN + "" + ChatColor.BOLD + "CIRCLE PASSED!");
                            }
                            shapeCorrect.set(true);
                        }
                    }
                }, 1L);
            }
            if (validChecks.triangleCheck(blockLocation, event, group.getPlayerPrimaryGroup(event.getPlayer()))) {
                Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {

                    if (areAreasIdenticalTriangle(event.getBlock().getWorld()) && !triangleFilled) {
                        if (doneamount < 3) {
                            triangleFilled = true;
                            doneamount += 1;
                            for (Player p : Triangle) {
                                if (p != null) {
                                    summonFirework(p, Color.RED);
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                }
                            }
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                player.sendActionBar(ChatColor.RED + "" + ChatColor.BOLD + "TRIANGLE PASSED!");
                            }
                            shapeCorrect.set(true);
                        }
                    }
                }, 1L);
            }
            if (validChecks.starCheck(blockLocation, event, group.getPlayerPrimaryGroup(event.getPlayer()))) {
                Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {


                    if (areAreasIdenticalStar(event.getBlock().getWorld()) && !starFilled) {
                        if (doneamount < 3) {
                            starFilled = true;
                            doneamount += 1;
                            for (Player p : Star) {
                                if (p != null) {
                                    summonFirework(p, Color.YELLOW);
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                }
                            }
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                player.sendActionBar(ChatColor.YELLOW + "" + ChatColor.BOLD + "STAR PASSED!");
                            }
                            shapeCorrect.set(true);
                        }
                    }
                }, 1L);
            }
            if (validChecks.umbrellaCheck(blockLocation, event, group.getPlayerPrimaryGroup(event.getPlayer()))) {
                Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {


                    if (areAreasIdenticalUmbrella(event.getBlock().getWorld()) && !umbrellaFilled) {
                        if (doneamount < 3) {
                            umbrellaFilled = true;
                            doneamount += 1;
                            for (Player p : Umbrella) {
                                if (p != null) {
                                    summonFirework(p, Color.BLUE);
                                    String cmd = "lp user " + p.getName() + " parent set done";
                                    p.getInventory().addItem(new ItemStack(Material.COOKIE, 1));
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                                    p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                                }
                            }
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                player.sendActionBar(ChatColor.DARK_AQUA + "" + ChatColor.BOLD + "UMBRELLA PASSED!");
                            }
                            shapeCorrect.set(true);
                        }
                    }
                }, 1L);
            }
            if (shapeCorrect.get()) {
                checkToEliminate();
            }
        }
    }

    public void checkToEliminate() {
        if (!elimsDone) {
            if (doneamount >= 3) {
                if (!umbrellaFilled) {
                    elimsDone = true;
                    loser = "umbrella";
                    for (Player p : Umbrella) {
                        if (p != null) {
                            String cmd = "lp user " + p.getName() + " parent set dead";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                            p.setGlowing(true);
                            p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));

                        }
                    }
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (p != null ) {
                            p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            p.sendTitle(
                                    ChatColor.DARK_AQUA + "" + ChatColor.BOLD + "UMBRELLA",
                                    ChatColor.RED + "" + ChatColor.BOLD + "ELIMINATED!",
                                    10, 70, 20
                            );
                        }
                    }
                    clearGroups();
                }
                if (!starFilled) {
                    elimsDone = true;
                    loser = "star";
                    for (Player p : Star) {
                        if (p != null) {
                            String cmd = "lp user " + p.getName() + " parent set dead";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                            p.setGlowing(true);
                            p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));

                        }
                    }
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (p != null ) {
                            p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            p.sendTitle(
                                    ChatColor.YELLOW + "" + ChatColor.BOLD + "STAR",
                                    ChatColor.RED + "" + ChatColor.BOLD + "ELIMINATED!",
                                    10, 70, 20
                            );
                        }
                    }
                    clearGroups();
                }
                if (!triangleFilled) {
                    elimsDone = true;
                    loser = "triangle";
                    for (Player p : Triangle) {
                        if (p != null) {
                            String cmd = "lp user " + p.getName() + " parent set dead";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                            p.setGlowing(true);
                            p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));

                        }
                    }
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (p != null ) {

                            p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                            p.sendTitle(
                                    ChatColor.RED + "" + ChatColor.BOLD + "TRIANGLE",
                                    ChatColor.RED + "" + ChatColor.BOLD + "ELIMINATED!",
                                    10, 70, 20
                            );
                        }
                    }
                    clearGroups();
                }
                if (!circleFilled) {
                    elimsDone = true;
                    loser = "circle";
                    for (Player p : Circle) {
                        if (p != null ) {
                            String cmd = "lp user " + p.getName() + " parent set dead";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            p.teleport(new Location(p.getWorld(), 0.5, 65, -502.5));
                            p.setGlowing(true);
                            p.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, Integer.MAX_VALUE, 0, false, false, false));

                        }
                    }
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                        player.sendTitle(
                                ChatColor.GREEN + "" + ChatColor.BOLD + "CIRCLE",
                                ChatColor.RED + "" + ChatColor.BOLD + "ELIMINATED!",
                                10, 70, 20
                        );
                    }
                    clearGroups();
                }
            }
        }
    }

    public static boolean isInArea(Location location, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {

        return location.getBlockX() >= minX && location.getBlockX() <= maxX &&
                location.getBlockY() >= minY && location.getBlockY() <= maxY &&
                location.getBlockZ() >= minZ && location.getBlockZ() <= maxZ;
    }



    private boolean areAreasIdenticalCircle(World world) {

        for (int x = circleminX1; x <= circlemaxX1; x++) {
            for (int y = circleminY1; y <= circlemaxY1; y++) {
                for (int z = circleminZ1; z <= circlemaxZ1; z++) {
                    Block block1 = world.getBlockAt(x, y, z);
                    Block block2 = world.getBlockAt(x + (circleminX2 - circleminX1), y + (circleminY2 - circleminY1), z + (circleminZ2 - circleminZ1));
                    if (block1.getType() != block2.getType()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    private boolean areAreasIdenticalTriangle(World world) {

        for (int x = triangleminX1; x <= trianglemaxX1; x++) {
            for (int y = triangleminY1; y <= trianglemaxY1; y++) {
                for (int z = triangleminZ1; z <= trianglemaxZ1; z++) {
                    Block block1 = world.getBlockAt(x, y, z);
                    Block block2 = world.getBlockAt(x + (triangleminX2 - triangleminX1), y + (triangleminY2 - triangleminY1), z + (triangleminZ2 - triangleminZ1));
                    if (block1.getType() != block2.getType()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    private boolean areAreasIdenticalStar(World world) {

        for (int x = starminX1; x <= starmaxX1; x++) {
            for (int y = starminY1; y <= starmaxY1; y++) {
                for (int z = starminZ1; z <= starmaxZ1; z++) {
                    Block block1 = world.getBlockAt(x, y, z);
                    Block block2 = world.getBlockAt(x + (starminX2 - starminX1), y + (starminY2 - starminY1), z + (starminZ2 - starminZ1));
                    if (block1.getType() != block2.getType()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    private boolean areAreasIdenticalUmbrella(World world) {

        for (int x = umbrellaminX1; x <= umbrellamaxX1; x++) {
            for (int y = umbrellaminY1; y <= umbrellamaxY1; y++) {
                for (int z = umbrellaminZ1; z <= umbrellamaxZ1; z++) {
                    Block block1 = world.getBlockAt(x, y, z);
                    Block block2 = world.getBlockAt(x + (umbrellaminX2 - umbrellaminX1), y + (umbrellaminY2 - umbrellaminY1), z + (umbrellaminZ2 - umbrellaminZ1));
                    if (block1.getType() != block2.getType()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void summonFirework(Player player, Color color) {
        if (player == null || color == null) return;

        Location location = player.getLocation();
        Firework firework = location.getWorld().spawn(location, Firework.class);

        FireworkMeta meta = firework.getFireworkMeta();
        FireworkEffect effect = FireworkEffect.builder()
                .withColor(color)
                .withFade(color)
                .with(FireworkEffect.Type.BALL_LARGE)
                .flicker(true)
                .trail(true)
                .build();
        meta.addEffect(effect);
        meta.setPower(1);
        firework.setFireworkMeta(meta);

        firework.setVelocity(new Vector(0, 0.5, 0));
        firework.detonate();
    }
    public void clearGroups() {
        groups.get(0).clear();
        groups.get(1).clear();
        groups.get(2).clear();
        groups.get(3).clear();
        Circle.clear();
        Triangle.clear();
        Star.clear();
        Umbrella.clear();
    }
    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player p = event.getPlayer();
        if (SGOasis.game.equals("cookie")) {
            if (Circle.contains(p) && !circleFilled) {
                event.setRespawnLocation(new Location(p.getWorld(), -38.5, 67, -441.5));
            } else if (Triangle.contains(p) && !triangleFilled) {
                event.setRespawnLocation(new Location(p.getWorld(), -12.5, 67, -441.5));
            } else if (Star.contains(p) && !starFilled) {
                event.setRespawnLocation(new Location(p.getWorld(), 13.5, 67, -441.5));
            } else if (Umbrella.contains(p) && !umbrellaFilled) {
                event.setRespawnLocation(new Location(p.getWorld(), 39.5, 67, -441.5));
            }
        }
        else if (SGOasis.game.equals("rope")) {
            p.teleport(new Location(p.getWorld(), 300.5, 79, -297.5, -180, 0));
            event.setRespawnLocation(new Location(p.getWorld(), 300.5, 79, -297.5, -180, 0));
        }
        if (pentathlongetteams.currentPlayersBlue.contains(p)) {
            Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {
                p.teleport(pentathlongetteams.blueRespawn);
                p.setRespawnLocation(pentathlongetteams.blueRespawn);
                Scoreboard.createBoard(p);
            }, 5L);
        }

        if (pentathlongetteams.currentPlayersRed.contains(p)) {
            Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {
                p.teleport(pentathlongetteams.redRespawn);
                p.setRespawnLocation(pentathlongetteams.redRespawn);
                Scoreboard.createBoard(p);
            }, 5L);
        }
    }
}
