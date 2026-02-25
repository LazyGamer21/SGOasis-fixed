package me.wiki.sgoasis;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.cookie.prestartcookie;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.hidenseek.starthidenseek;
import me.wiki.sgoasis.marbles.pairCommand;
import me.wiki.sgoasis.marbles.startmarbles;
import me.wiki.sgoasis.mingle.MusicManager;
import me.wiki.sgoasis.pentathlon.pentathlonblue.blueconfirm;
import me.wiki.sgoasis.pentathlon.pentathlongetteams;
import me.wiki.sgoasis.pentathlon.pentathlonred.redconfirm;
import me.wiki.sgoasis.rope.ropegetteams;
import me.wiki.sgoasis.skysquid.skysquidnext;
import me.wiki.sgoasis.skysquid.startskysquid;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class playerPvp implements Listener {

    public static final Map<Player, List<PotionEffect>> persistentEffects = new HashMap<>();
    public static Player pla;
    public static void givePersistentEffect(Player player, PotionEffectType type, int duration, int amplifier) {
        PotionEffect effect = new PotionEffect(type, duration, amplifier, false, false);

        List<PotionEffect> effects = persistentEffects.computeIfAbsent(player, k -> new ArrayList<>());

        effects.removeIf(e -> e.getType().equals(type));

        effects.add(effect);

        player.addPotionEffect(effect);
    }

    public static void removePersistentEffect(Player player, PotionEffectType type) {
        List<PotionEffect> effects = persistentEffects.get(player);
        if (effects != null) {
            effects.removeIf(e -> e.getType().equals(type));
            player.removePotionEffect(type);
        }
    }

    @EventHandler
    public void playerDeath(PlayerDeathEvent e) {
        Player p = e.getEntity();

        if (persistentEffects.containsKey(p)) {
            List<PotionEffect> effects = persistentEffects.get(p);
            for (PotionEffect effect : effects) {
                Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), new Runnable() {
                    @Override
                    public void run() {
                        p.addPotionEffect(new PotionEffect(effect.getType(), Integer.MAX_VALUE, effect.getAmplifier(), effect.isAmbient(), effect.hasParticles()));
                    }
                }, 10L);
            }
        }

        if (p.getKiller() instanceof Player) {
            Player killer = p.getKiller();
            if (killer != null) {
                if (playerJoins.isContestant(p)) {
                    if (group.getPlayerPrimaryGroup(killer).equals("guard") || group.getPlayerPrimaryGroup(killer).equals("frontman")) {
                        e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");

                        deathProtocol(p);
                        return;
                    }
                }
            }
        }

        switch (SGOasis.game) {
            case "pregame":
            case "intermission":
                e.setDeathMessage("");
                break;
            case "prerlgl":
            case "rlgl":
            case "jumprope":
            case "prejumprope":
                if (group.getPlayerPrimaryGroup(p).equals("default")) {
                    e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");

                    deathProtocol(p);
                }
                break;
            case "hidenseek":
                if (p.getKiller() instanceof Player) {
                    if (group.getPlayerPrimaryGroup(p.getKiller()).equalsIgnoreCase("seeker")) {
                        if (group.getPlayerPrimaryGroup(p).equalsIgnoreCase("hider")) {
                            starthidenseek.redWinners.add(p.getKiller().getUniqueId());
                            deathProtocol(p);
                            e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");
                            p.getKiller().teleport(new Location(Bukkit.getWorld("squidgames"), 615.5, 100, 302.5));
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + p.getKiller().getName() + " parent set done");
                            Scoreboard.createBoard(p);
                        }
                        Scoreboard.updateGame("Hide and Seek");
                        Scoreboard.updateTime("2:00");
                    }
                }
            case "cookie":
            case "pentathlon":
            case "prepentathlon":
            case "prehidenseek":
                if (p.getKiller() instanceof Player) {
                    Player killer = p.getKiller();
                    if (killer != null) {
                        e.setDeathMessage(ChatColor.translateAlternateColorCodes('&', convertHexColors(p.getDisplayName() + "&7 was slain by " + killer.getDisplayName() + "&7.")));
                        clearTerracotta(p);
                    }
                } else {
                    e.setDeathMessage(ChatColor.translateAlternateColorCodes('&', convertHexColors(p.getDisplayName() + "&7 has died.")));
                    clearTerracotta(p);
                }
                break;
            case "pvp":
            case "skysquid":
            case "preskysquid":
                e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");

                deathProtocol(p);
                int defaults = 0;

                for (Player pl : Bukkit.getOnlinePlayers()) {
                    if (playerJoins.isContestant(pl)) {
                        defaults++;
                        pla = pl;
                    }
                }
                if (defaults == 1) {
                    playerJoins.bossbar.setTitle(ChatColor.GOLD + "" + ChatColor.BOLD + "WINNER!");
                    for (int i = 0; i < 10; i++) {
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', "&6&l" + pla.getName() + " &6&lHAS WON!"));
                    }
                    for (int i = 0; i < 35; i++) {
                        pla.getInventory().setItem(i, new ItemStack(Material.GOLD_BLOCK, 64));
                    }
                    Scoreboard.updateGame(ChatColor.GOLD + "" + ChatColor.BOLD + "WINNER!");
                    for (Player pl : Bukkit.getOnlinePlayers()) {
                        pl.sendTitle(ChatColor.GOLD + "" + ChatColor.BOLD + "WINNER!", pla.getName());
                        pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL,1 ,1);
                    }
                }
                if (SGOasis.game.equals("skysquid")) {
                    if (startskysquid.stage < 3) skysquidnext.next();
                }
                break;
            case "prerope", "preglass", "glass", "prepvp", "premarbles":
                e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");

                deathProtocol(p);
                break;
            case "marbles":
                e.setDeathMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");
                if (pairCommand.pairedGroups.contains(group.getPlayerPrimaryGroup(p))) {
                    String formattedname = p.getScoreboard().getTeam("pair").getSuffix();
                    Player winner = Bukkit.getPlayer(ChatColor.stripColor(formattedname));
                    if (winner != null) {
                        startmarbles.playerWins(winner);
                    }
                }
                deathProtocol(p);

                break;
            case "rope":
                if (group.getPlayerPrimaryGroup(p).equals("blue")) {
                    ropegetteams.blueDead.add(p);
                    if (ropegetteams.blueDead.size() >= ropegetteams.blueTeam.size()) {
                        ropeBlueLost(e);
                    }else{
                        p.teleport(new Location(p.getWorld(), 300.5, 79, -297.5, -180, 0));
                        e.setDeathMessage(p.getDisplayName() + ChatColor.GRAY + " is out!");

                        String cmd = "lp user " + p.getName() + " parent set dead";
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                    }
                }

                if (group.getPlayerPrimaryGroup(p).equals("red")) {
                    ropegetteams.redDead.add(p);
                    if (ropegetteams.redDead.size() >= ropegetteams.redTeam.size()) {
                        ropeRedLost(e);
                    }else{
                        p.teleport(new Location(p.getWorld(), 300.5, 79, -297.5, -180, 0));
                        e.setDeathMessage(p.getDisplayName() + ChatColor.GRAY + " is out!");

                        String cmd = "lp user " + p.getName() + " parent set dead";
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                    }
                }
                break;

        }
    }

    @EventHandler
    public void playerGotAttacked(EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof Player) {
            Player p = (Player) e.getEntity();
            if (e.getDamager() instanceof Player) {
                Player damager = (Player) e.getDamager();

                String damagerrole = group.getPlayerPrimaryGroup(damager);
                String prole = group.getPlayerPrimaryGroup(p);

                if (damagerrole.equals("guard") || damagerrole.equals("frontman")) {
                    return;
                }

                if (prestartcookie.freeze) {
                    e.setCancelled(true);
                    return;
                }

                switch (SGOasis.game) {
                    case "cookie":
                        switch (prole) {
                            case "done":
                            case "default":
                            case "dead":
                                e.setCancelled(true);
                                break;
                            default:
                                break;
                        }
                        break;
                    case "hidenseek":
                        if (!prole.equalsIgnoreCase(damagerrole)) {
                            e.setCancelled(false);
                            break;
                        }else{
                            e.setCancelled(true);
                        }
                        break;
                    case "rope":
                        if (prole.equals("red") && damagerrole.equals("blue")) {
                            e.setCancelled(false);
                            break;
                        }
                        if (prole.equals("blue") && damagerrole.equals("red")) {
                            e.setCancelled(false);
                            break;
                        }
                        e.setCancelled(true);
                        break;
                    case "pvp":
                    case "skysquid":
                        e.setCancelled(false);
                        break;
                    case "mingle":
                        if (MusicManager.musicOn) {
                            e.setDamage(0);
                            break;
                        }else{
                            e.setCancelled(true);
                            break;
                        }
                    default:
                        e.setCancelled(true);
                        break;
                }
            }
            if (e.getDamager() instanceof Trident) {
                e.setCancelled(true);
            }
        }
        if (e.getEntity().getType() == EntityType.HORSE) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void playerDamages(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player) {
            Player p = (Player) e.getEntity();
            if (e.getCause() == EntityDamageEvent.DamageCause.FALL) {
                if (SGOasis.game.equals("intermission") || SGOasis.game.equals("pregame")) {
                    e.setCancelled(true);
                }
                if (pentathlongetteams.currentPlayersBlue.contains(p) || pentathlongetteams.currentPlayersRed.contains(p)) {
                    if (pentathlongetteams.currentPlayersBlue.contains(p) && blueconfirm.confirmed == 4) {
                        if (e.getDamage() < 6) {
                            e.setCancelled(true);
                            return;
                        }
                    }
                    if (pentathlongetteams.currentPlayersRed.contains(p) && redconfirm.confirmed == 4) {
                        if (e.getDamage() < 6) {
                            e.setCancelled(true);
                            return;
                        }
                    }
                    p.setHealth(0);
                }
                if (SGOasis.game.equals("skysquid") || SGOasis.game.equals("jumprope") || SGOasis.game.equals("preskysquid")) {
                    p.setHealth(0);
                }
            }
            if (e.getCause() == EntityDamageEvent.DamageCause.CRAMMING) {
                e.setCancelled(true);
            }
            if (e.getCause() == EntityDamageEvent.DamageCause.PROJECTILE) {
                if (e instanceof EntityDamageByEntityEvent) {
                    EntityDamageByEntityEvent projectileEvent = (EntityDamageByEntityEvent) e;
                    if (projectileEvent.getDamager() instanceof Projectile) {
                        Projectile projectile = (Projectile) projectileEvent.getDamager();
                        if ((projectile instanceof Arrow)) {
                            e.setDamage(100);
                        }
                        if ((projectile instanceof EnderPearl)) {
                            e.setDamage(0);
                        }
                        if ((projectile instanceof Trident)) {
                            e.setCancelled(true);
                        }
                    }
                }
            }
        }
    }

    private String convertHexColors(String input) {
        Pattern hexPattern = Pattern.compile("&#([A-Fa-f0-9]{6})");
        Matcher matcher = hexPattern.matcher(input);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String hex = matcher.group(1);
            StringBuilder replacement = new StringBuilder("§x");

            for (char c : hex.toCharArray()) {
                replacement.append('§').append(c);
            }

            matcher.appendReplacement(buffer, replacement.toString());
        }

        matcher.appendTail(buffer);

        return buffer.toString();
    }

    public static void deathProtocol(Player p) {
        p.getInventory().clear();
        p.setGlowing(false);
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + p.getName() + " parent set default");
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + p.getName() + " 8h @sgDeath");

        p.kickPlayer("You have lost, Thank you for participating!");
    }

    public static void clearTerracotta(Player p) {
        for (int i = 0; i <= p.getInventory().getSize(); i++) {
            ItemStack item = p.getInventory().getItem(i);

            if (item != null) {
                if (item.getType() == Material.BLUE_WOOL || item.getType() == Material.YELLOW_WOOL || item.getType() == Material.GREEN_WOOL || item.getType() == Material.RED_WOOL) {
                    p.getInventory().setItem(i, null);
                }
            }
        }
    }

    public static void ropeBlueLost(PlayerDeathEvent e) {
        for (Player pl : ropegetteams.blueTeam ) {
            if (pl != null ) {
                e.setDeathMessage(ChatColor.RED + pl.getDisplayName() + ChatColor.RED + " has been eliminated.");
                intermission.clearInventoryExceptHelmet(pl);
                deathProtocol(pl);
            }
        }
        for (Player pl : ropegetteams.redTeam) {
            if (pl != null) {

                String cmnd = "lp user " + pl.getName() + " parent set done";
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmnd);
                ropegetteams.ropeDefaults.remove(pl);

                pl.teleport(new Location(pl.getWorld(), 300.5, 65, -297.5, 180, 0));
                pl.setBedSpawnLocation(new Location(pl.getWorld(), 300.5, 65, -297.5), true);
                intermission.clearInventoryExceptHelmet(pl);
                Scoreboard.createBoard(pl);
                Scoreboard.updateGame("Rope");
                Scoreboard.updateTime("N/A");
            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
            player.sendTitle(
                    ChatColor.RED + "" + ChatColor.BOLD + "RED",
                    ChatColor.RED + "" + ChatColor.BOLD + "HAS WON!",
                    10, 70, 20
            );
        }

        ropegetteams.redTeam.clear();
        ropegetteams.blueTeam.clear();
        ropegetteams.redDead.clear();
        ropegetteams.blueDead.clear();
    }
    public static void ropeRedLost(PlayerDeathEvent e) {
        for (Player pl : ropegetteams.redTeam ) {
            if (pl != null ) {
                e.setDeathMessage(ChatColor.RED + pl.getDisplayName() + ChatColor.RED + " has been eliminated.");
                intermission.clearInventoryExceptHelmet(pl);
                deathProtocol(pl);
            }
        }
        for (Player pl : ropegetteams.blueTeam) {
            if (pl != null) {

                String cmnd = "lp user " + pl.getName() + " parent set done";
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmnd);
                ropegetteams.ropeDefaults.remove(pl);

                pl.teleport(new Location(pl.getWorld(), 300.5, 65, -297.5, 180, 0));
                pl.setBedSpawnLocation(new Location(pl.getWorld(), 300.5, 65, -297.5), true);
                intermission.clearInventoryExceptHelmet(pl);
                Scoreboard.createBoard(pl);
                Scoreboard.updateGame("Rope");
                Scoreboard.updateTime("N/A");

            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
            player.sendTitle(
                    ChatColor.AQUA + "" + ChatColor.BOLD + "BLUE",
                    ChatColor.RED + "" + ChatColor.BOLD + "HAS WON!",
                    10, 70, 20
            );
        }
        ropegetteams.redTeam.clear();
        ropegetteams.blueTeam.clear();
        ropegetteams.redDead.clear();
        ropegetteams.blueDead.clear();
    }
}
