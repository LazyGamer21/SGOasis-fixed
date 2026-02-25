package me.wiki.sgoasis.pentathlon.pentathlonblue;

import me.wiki.sgoasis.pentathlon.pentathlongetteams;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

public class blueconfirm implements CommandExecutor {
    public static int confirmed;
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (p.isOp()) {
                switch (confirmed) {
                    default:
                        p.sendMessage("No round has been started");
                        break;
                    case 0:
                        fillCheckpoint1(Material.AIR);
                        for (Player pl : pentathlongetteams.currentPlayersBlue) {
                            if (pl != null) {
                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                pl.sendTitle(
                                        ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                        ChatColor.WHITE + "" + ChatColor.BOLD + "CHECKPOINT COMPLETE!",
                                        10, 70, 20);
                                pl.setBedSpawnLocation(new Location(pl.getWorld(), -677, 65, -51), true);
                                pentathlongetteams.blueRespawn = new Location(pl.getWorld(), -677, 65, -51);
                            }
                            Inventory inv = pl.getInventory();
                            if (inv.contains(Material.WATER_BUCKET)) {
                                inv.clear(inv.first(Material.WATER_BUCKET));
                            }
                            if (inv.contains(Material.BUCKET)) {
                                inv.clear(inv.first(Material.BUCKET));
                            }

                        }
                        confirmed++;
                        break;
                    case 1:
                        fillCheckpoint2(Material.AIR);
                        for (Player pl : pentathlongetteams.currentPlayersBlue) {
                            if (pl != null) {

                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                pl.sendTitle(
                                        ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                        ChatColor.WHITE + "" + ChatColor.BOLD + "CHECKPOINT COMPLETE!",
                                        10, 70, 20);
                                pl.setBedSpawnLocation(new Location(pl.getWorld(), -650, 65, -75), true);
                                pentathlongetteams.blueRespawn = new Location(pl.getWorld(), -650, 65, -75);
                            }
                        }
                        confirmed++;
                        break;
                    case 2:
                        fillCheckpoint3(Material.AIR);
                        for (Player pl : pentathlongetteams.currentPlayersBlue) {
                            if (pl != null) {

                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                pl.sendTitle(
                                        ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                        ChatColor.WHITE + "" + ChatColor.BOLD + "CHECKPOINT COMPLETE!",
                                        10, 70, 20);
                                pl.setBedSpawnLocation(new Location(pl.getWorld(), -623, 65, -65), true);
                                pentathlongetteams.blueRespawn = new Location(pl.getWorld(), -623, 65, -65);
                            }
                        }
                        confirmed++;
                        break;
                    case 3:
                        fillCheckpoint4(Material.AIR);
                        for (Player pl : pentathlongetteams.currentPlayersBlue) {
                            if (pl != null) {

                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                pl.sendTitle(
                                        ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                        ChatColor.WHITE + "" + ChatColor.BOLD + "CHECKPOINT COMPLETE!",
                                        10, 70, 20);
                                pl.setBedSpawnLocation(new Location(pl.getWorld(), -616, 65, -32), true);
                                pentathlongetteams.blueRespawn = new Location(pl.getWorld(), -616, 65, -32);

                            }
                        }

                        confirmed++;
                        break;
                    case 4:
                        fillCheckpoint5(Material.AIR);
                        for (Player pl : pentathlongetteams.currentPlayersBlue) {
                            if (pl != null) {

                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1f, 1.0f);
                                pl.sendTitle(
                                        ChatColor.GREEN + "" + ChatColor.BOLD + "GO!",
                                        ChatColor.WHITE + "" + ChatColor.BOLD + "CHECKPOINT COMPLETE!",
                                        10, 70, 20);
                                pl.setBedSpawnLocation(new Location(pl.getWorld(), -646, 65, -6.5), true);
                                pentathlongetteams.blueRespawn = new Location(pl.getWorld(), -646, 65, -6.5);
                            }
                        }
                        confirmed++;
                        break;
                }
            }
        }
        return false;
    }
    public static void fillCheckpoint1(Material material) {
        World world = Bukkit.getWorld("squidgames");
        for (int i = 0; i <= 7; i++) {
            world.getBlockAt(-680 + i, 66, -19 - i).setType(material);
        }
    }

    public static void fillCheckpoint2(Material material) {
        World world = Bukkit.getWorld("squidgames");
        for (int i = 0; i <= 6; i++) {
            world.getBlockAt(-674 - i, 66, -59 - i).setType(material);
        }
    }

    public static void fillCheckpoint3(Material material) {
        World world = Bukkit.getWorld("squidgames");
        for (int z = -75; z >= -84; z--) {
            world.getBlockAt(-646, 66, z).setType(material);
        }
    }

    public static void fillCheckpoint4(Material material) {
        World world = Bukkit.getWorld("squidgames");
        for (int i = 0; i <= 6; i++) {
            world.getBlockAt(-613 - i, 66, -67 + i).setType(material);
        }
    }

    public static void fillCheckpoint5(Material material) {
        World world = Bukkit.getWorld("squidgames");
        for (int i = 0; i <= 7; i++) {
            world.getBlockAt(-617 + i, 66, -30 + i).setType(material);
        }
    }
}
