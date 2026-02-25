package me.wiki.sgoasis.rope;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.intermission;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ropegetteams {


    public static int ropeMaxPerTeam = 5;

    public static List<Player> ropeDefaults = new ArrayList<>();
    public static List<Player> redTeam = new ArrayList<>();
    public static List<Player> blueTeam = new ArrayList<>();

    public static List<Player> redDead = new ArrayList<>();
    public static List<Player> blueDead = new ArrayList<>();

    public static void ropefetch() {

                for (Player pl : ropegetteams.redTeam) {
                    if (pl != null) {
                        if (group.getPlayerPrimaryGroup(pl).equals("red")) {

                            String cmnd = "lp user " + pl.getName() + " parent set done";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmnd);
                            ropegetteams.ropeDefaults.remove(pl);


                            pl.teleport(new Location(pl.getWorld(), 300.5, 65, -297.5, 180, 0));
                            pl.setBedSpawnLocation(new Location(pl.getWorld(), 300.5, 65, -297.5), true);
                            intermission.clearInventoryExceptHelmet(pl);

                        }
                    }
                }

                for (Player pl : ropegetteams.blueTeam) {
                    if (pl != null) {
                        if (group.getPlayerPrimaryGroup(pl).equals("blue")) {
                            String cmnd = "lp user " + pl.getName() + " parent set done";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmnd);
                            ropegetteams.ropeDefaults.remove(pl);

                            pl.teleport(new Location(pl.getWorld(), 300.5, 65, -297.5, 180, 0));
                            pl.setRespawnLocation(new Location(pl.getWorld(), 300.5, 65, -297.5), true);
                            intermission.clearInventoryExceptHelmet(pl);

                        }
                    }
                }
                for (Player pl : Bukkit.getOnlinePlayers()) {
                    if (group.getPlayerPrimaryGroup(pl).equals("dead")) {
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + pl.getName() + " 8h @sgDeath");
                    }
                }

                SGOasis.game = "rope";
                  SGOasis.gameNoInter = "rope";
                Collections.shuffle(ropeDefaults);
                redTeam.clear();
                blueTeam.clear();
                redDead.clear();
                blueDead.clear();

                if (ropeDefaults.size() >= (ropeMaxPerTeam*2)) {
                    for (int i = 0; i < ropeMaxPerTeam; i++) {
                        Player chosen = getRandomPlayer();
                        if (chosen != null) {
                            ropeDefaults.remove(chosen);
                            redTeam.add(chosen);

                            String cmd = "lp user " + chosen.getName() + " parent set red";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            chosen.teleport(new Location(Bukkit.getWorld("squidgames"), 264.5, 88.5, -362.5, -90, 0));
                            chosen.setBedSpawnLocation(new Location(chosen.getWorld(), 300.5, 79, -297.5), true);
                            chosen.getInventory().setHelmet(new ItemStack(Material.RED_WOOL));
                            Scoreboard.createBoard(chosen);
                            Scoreboard.updateGame("Tug of War");
                            Scoreboard.updateTime("N/A");

                        }
                    }
                    for (int i = 0; i < ropeMaxPerTeam; i++) {
                        Player chosen = getRandomPlayer();
                        if (chosen != null) {
                            ropeDefaults.remove(chosen);
                            blueTeam.add(chosen);

                            String cmd = "lp user " + chosen.getName() + " parent set blue";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            chosen.teleport(new Location(Bukkit.getWorld("squidgames"), 336.5, 88.5, -362.5, 90, 0));
                            chosen.setBedSpawnLocation(new Location(chosen.getWorld(), 300.5, 79, -297.5), true);
                            chosen.getInventory().setHelmet(new ItemStack(Material.BLUE_WOOL));
                            Scoreboard.createBoard(chosen);
                            Scoreboard.updateGame("Tug of War");
                            Scoreboard.updateTime("N/A");

                        }
                    }
                } else if (ropeDefaults.size() > 1) {
                    int teamSize = ropeDefaults.size() / 2;
                    int remainder = ropeDefaults.size() % 2;

                    for (int i = 0; i < teamSize + remainder; i++) {
                        Player chosen = getRandomPlayer();
                        if (chosen != null) {
                            ropeDefaults.remove(chosen);
                            redTeam.add(chosen);

                            String cmd = "lp user " + chosen.getName() + " parent set red";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            chosen.teleport(new Location(Bukkit.getWorld("squidgames"), 264.5, 88.5, -362.5, -90, 0));
                            chosen.setBedSpawnLocation(new Location(chosen.getWorld(), 300.5, 79, -297.5), true);
                            chosen.getInventory().setHelmet(new ItemStack(Material.RED_WOOL));
                            Scoreboard.createBoard(chosen);
                            Scoreboard.updateGame("Tug of War");
                            Scoreboard.updateTime("N/A");

                        }
                    }
                    for (int i = 0; i < teamSize; i++) {
                        Player chosen = getRandomPlayer();
                        if (chosen != null) {
                            ropeDefaults.remove(chosen);
                            blueTeam.add(chosen);

                            String cmd = "lp user " + chosen.getName() + " parent set blue";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            chosen.teleport(new Location(Bukkit.getWorld("squidgames"), 336.5, 88.5, -362.5, 90, 0));
                            chosen.setBedSpawnLocation(new Location(chosen.getWorld(), 300.5, 79, -297.5), true);
                            chosen.getInventory().setHelmet(new ItemStack(Material.BLUE_WOOL));
                            Scoreboard.createBoard(chosen);
                            Scoreboard.updateGame("Tug of War");
                            Scoreboard.updateTime("N/A");

                        }
                    }
                } else {
                    if (ropeDefaults.size() == 1) {
                        Player lastPlayer = ropeDefaults.get(0);
                        if (lastPlayer != null) {
                            String cmd = "lp user " + lastPlayer.getName() + " parent set done";
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                            lastPlayer.sendMessage(ChatColor.YELLOW + "You have been marked as done automatically.");
                            ropeDefaults.remove(lastPlayer);
                            Bukkit.broadcastMessage(ChatColor.YELLOW + "A single player remains without an opponent, And thus they have been marked as a victor.");
                        }
                    }
                }
            }

    public static Player getRandomPlayer() {
        Random random = new Random();
        if (!ropeDefaults.isEmpty()) {
            return ropeDefaults.get(random.nextInt(ropeDefaults.size()));
        }
        return null;
    }
}
