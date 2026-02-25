package me.wiki.sgoasis.mingle;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.mingle.MusicManager;
import me.wiki.sgoasis.SGOasis;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.Door;
import org.bukkit.block.data.type.Switch;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

public class mingle implements CommandExecutor {

    public static boolean AllowedToFlick;

    public static String getPlayerPrimaryGroup(Player player) {
        UserManager userManager = SGOasis.getPlugin(SGOasis.class).getLuckPerms().getUserManager();
        User user = userManager.getUser(player.getUniqueId());
        if (user != null) {
            return user.getPrimaryGroup();
        }
        return null;
    }


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player player = (Player) sender;

            if (player.isOp()) {
                SGOasis.game = "mingle";
                SGOasis.gameNoInter = "mingle";
                AllowedToFlick = false;

                if (strings.length < 1) {
                    player.sendMessage("You must provide an argument.");
                    return false;
                }

                int secondArg;
                try {
                    secondArg = Integer.parseInt(strings[0]);
                } catch (NumberFormatException e) {
                    player.sendMessage("The second argument must be a valid integer.");
                    return false;
                }

                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (getPlayerPrimaryGroup(p).equals("default")) {
                        p.teleport(new Location(Bukkit.getWorld("squidgames"), -601, 57, 306));
                    }
                    p.playSound(p.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_3, 1, 1);
                }
                tptomingle.fillAreasWithBlock(player.getWorld(), Material.BARRIER);
                closeIronDoors();

                Bukkit.getScheduler().runTaskLater(
                        SGOasis.getPlugin(),
                        () -> {

                            setIronDoorsOpen();
                            tptomingle.fillAreasWithBlock(player.getWorld(), Material.AIR);
                            Bukkit.broadcastMessage(ChatColor.YELLOW + "" + ChatColor.BOLD + String.valueOf(secondArg) + ChatColor.WHITE + "" + ChatColor.BOLD + " Players in each room!");
                            for (Player pl : Bukkit.getOnlinePlayers()) {
                                pl.sendTitle(ChatColor.YELLOW + "" + ChatColor.BOLD + String.valueOf(secondArg), ChatColor.WHITE + "" + ChatColor.BOLD + "PLAYERS IN EACH ROOM!");
                                pl.playSound(pl.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.1F, 1.0F);
                                AllowedToFlick = true;
                                pl.stopAllSounds();

                            }
                            startCountdown();




                            },
                        900L
                    );

            } else {
                player.sendMessage("You must be an operator to use this command.");
            }
        }
        return false;
    }

    public static void setIronDoorsOpen() {
        for (int x = -648; x <= -556; x++) {
            for (int z = 249; z <= 345; z++) {
                Location doorLocation = new Location(Bukkit.getWorld("squidgames"), x, 55, z);
                Block block = doorLocation.getBlock();
                if (block.getType() == Material.IRON_DOOR) {
                    BlockData blockData = block.getBlockData();
                    if (blockData instanceof Door) {
                        Door door = (Door) blockData;
                        door.setOpen(true);
                        door.setPowered(true);
                        block.setBlockData(door);
                        Bukkit.getWorld("squidgames").playSound(doorLocation, Sound.BLOCK_IRON_DOOR_OPEN, 1, 1);

                    }
                }
                Location doorLocation2 = new Location(Bukkit.getWorld("squidgames"), x, 56, z);
                Block block2 = doorLocation2.getBlock();
                if (block2.getType() == Material.IRON_DOOR) {
                    BlockData blockData = block2.getBlockData();
                    if (blockData instanceof Door) {
                        Door door = (Door) blockData;
                        door.setOpen(true);
                        door.setPowered(true);
                        block2.setBlockData(door);
                        Bukkit.getWorld("squidgames").playSound(doorLocation2, Sound.BLOCK_IRON_DOOR_OPEN, 1, 1);

                    }
                }
                Location leverLocation = new Location(Bukkit.getWorld("squidgames"), x, 56, z);
                Block blocke = leverLocation.getBlock();
                if (blocke.getType() == Material.LEVER) {
                    BlockData blockData = blocke.getBlockData();
                    Switch switchData = (Switch) blockData;
                    switchData.setPowered(true);
                    blocke.setBlockData(switchData,true);


                    Bukkit.getWorld("squidgames").playSound(leverLocation, Sound.BLOCK_LEVER_CLICK, 1, 1);
                }
            }
        }
    }

    public void startCountdown() {
        final int[] countdown = {30};
        final BukkitTask[] countdownTask = new BukkitTask[1];

        countdownTask[0] = Bukkit.getScheduler().runTaskTimer(SGOasis.getPlugin(), new Runnable() {
            @Override
            public void run() {
                if (countdown[0] >= 0) {
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        player.sendActionBar(ChatColor.GOLD + "" + ChatColor.BOLD + countdown[0]);
                        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 0.3F, 2.0F);
                    }

                    countdown[0]--;
                }

                if (countdown[0] <= 0) {
                    closeIronDoors();
                    countdownTask[0].cancel();
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (getPlayerPrimaryGroup(p).equals("default")) {
                            p.setGlowing(true);
                        }
                        AllowedToFlick = false;
                    }
                }
            }
        }, 0L, 20L);
    }


    public static void closeIronDoors() {
        for (int x = -648; x <= -556; x++) {
            for (int z = 249; z <= 345; z++) {
                Location doorLocation = new Location(Bukkit.getWorld("squidgames"), x, 55, z);
                Block block = doorLocation.getBlock();
                if (block.getType() == Material.IRON_DOOR) {
                    BlockData blockData = block.getBlockData();
                    if (blockData instanceof Door) {
                        Door door = (Door) blockData;
                        door.setOpen(false);
                        door.setPowered(false);
                        block.setBlockData(door);
                        Bukkit.getWorld("squidgames").playSound(doorLocation, Sound.BLOCK_IRON_DOOR_CLOSE, 1, 1);
                    }
                }
                Location leverLocation = new Location(Bukkit.getWorld("squidgames"), x, 56, z);
                Block blocke = leverLocation.getBlock();
                if (blocke.getType() == Material.LEVER) {
                    BlockData blockData = blocke.getBlockData();
                    Switch switchData = (Switch) blockData;
                    switchData.setPowered(false);
                    blocke.setBlockData(switchData, true);
                }
            }
        }
    }
}
