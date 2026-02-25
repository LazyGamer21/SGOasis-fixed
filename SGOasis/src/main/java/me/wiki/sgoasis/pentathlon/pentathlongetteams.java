package me.wiki.sgoasis.pentathlon;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.Scoreboard;
import me.wiki.sgoasis.pentathlon.pentathlonblue.blueconfirm;
import me.wiki.sgoasis.pentathlon.pentathlonred.redconfirm;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class pentathlongetteams implements CommandExecutor, Listener {

    int playersPerTeam = 5;

    public static String getPlayerPrimaryGroup(Player player) {
        UserManager userManager = SGOasis.getPlugin(SGOasis.class).getLuckPerms().getUserManager();
        User user = userManager.getUser(player.getUniqueId());
        if (user != null) {
            return user.getPrimaryGroup();
        }
        return null;
    }

    public static Location blueRespawn;
    public static Location redRespawn;
    public static List<Player> currentPlayersRed = new ArrayList<>();
    public static List<Player> currentPlayersBlue = new ArrayList<>();

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            if (player.isOp()) {
                setTridentInChests();
                List<Player> playerListRed = new ArrayList<>();
                List<Player> playerListBlue = new ArrayList<>();

                SGOasis.game = "pentathlon";
                SGOasis.gameNoInter = "pentathlon";

                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (getPlayerPrimaryGroup(p).equals("default") && !playerListRed.contains(p) && !playerListBlue.contains(p)) {
                        playerListRed.add(p);
                        if (playerListRed.size() >= playersPerTeam) {
                            break;
                        }
                    }
                }
                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (getPlayerPrimaryGroup(p).equals("default") && !playerListRed.contains(p) && !playerListBlue.contains(p)) {
                        playerListBlue.add(p);
                        if (playerListBlue.size() >= playersPerTeam) {
                            break;
                        }
                    }
                }

                if (playerListRed.size() < playersPerTeam) {
                    cleanMap(player, player.getWorld());
                    handleInsufficientPlayers(player, playerListRed, playerListBlue);
                    return true;
                }
                if (playerListBlue.size() < playersPerTeam) {
                    cleanMap(player, player.getWorld());
                    handleInsufficientPlayers(player, playerListRed, playerListBlue);
                    return true;
                }

                // MAP CLEANING

                cleanMap(player, player.getWorld());
                Scoreboard.updateTime("07:00");


                int pl = 0;
                for (int i = 0; i < playerListRed.size(); i++) {
                    String cmd = "lp user " + playerListRed.get(i).getName() + " parent set " + (pl + 1);
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                    currentPlayersRed.add(playerListRed.get(i));


                    String[] playermessages = {
                            "",
                            "The game you're gonna be playing is of the index: ",
                            String.valueOf(pl + 1),
                            
                    };
                    for (String m : playermessages) {
                        currentPlayersRed.get(i).sendMessage(m);
                    }
                    pl++;

                    currentPlayersRed.get(i).teleport(new Location(player.getWorld(), -556, 65, -6.5, 90, 0));
                }
                int pl2 = 0;
                for (int i = 0; i < playerListBlue.size(); i++) {
                    String cmd = "lp user " + playerListBlue.get(i).getName() + " parent set " + (pl2 + 1);
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
                    currentPlayersBlue.add(playerListBlue.get(i));


                    String[] playermessages = {
                            "",
                            "The game you're gonna be playing is of the index: ",
                            String.valueOf(pl2 + 1),

                    };
                    for (String m : playermessages) {
                        currentPlayersBlue.get(i).sendMessage(m);
                    }
                    pl2++;

                    currentPlayersBlue.get(i).teleport(new Location(player.getWorld(), -646, 65, -6.5, 90, 0));
                }
                playerListRed.clear();
                playerListBlue.clear();

                currentPlayersRed.get(0).getInventory().setHelmet(new ItemStack(Material.RED_WOOL));

                if (currentPlayersRed.size() >= 2) currentPlayersRed.get(1).getInventory().setHelmet(new ItemStack(Material.YELLOW_WOOL));


                if (currentPlayersRed.size() >= 3) currentPlayersRed.get(2).getInventory().setHelmet(new ItemStack(Material.GREEN_WOOL));

                if (currentPlayersRed.size() >= 4) currentPlayersRed.get(3).getInventory().setHelmet(new ItemStack(Material.LIGHT_BLUE_WOOL));

                if (currentPlayersRed.size() >= 5) currentPlayersRed.get(4).getInventory().setHelmet(new ItemStack(Material.PURPLE_WOOL));

                
                
                currentPlayersBlue.get(0).getInventory().setHelmet(new ItemStack(Material.RED_WOOL));

                if (currentPlayersRed.size() >= 2) currentPlayersBlue.get(1).getInventory().setHelmet(new ItemStack(Material.YELLOW_WOOL));

                if (currentPlayersRed.size() >= 3) currentPlayersBlue.get(2).getInventory().setHelmet(new ItemStack(Material.GREEN_WOOL));

                if (currentPlayersRed.size() >= 4) currentPlayersBlue.get(3).getInventory().setHelmet(new ItemStack(Material.LIGHT_BLUE_WOOL));

                if (currentPlayersRed.size() >= 5) currentPlayersBlue.get(4).getInventory().setHelmet(new ItemStack(Material.PURPLE_WOOL));

                for (Player p : currentPlayersRed) {
                    Scoreboard.createBoard(p);
                }

                for (Player p : currentPlayersBlue) {
                    Scoreboard.createBoard(p);
                }
            }
        }
        return true;
    }

    private void handleInsufficientPlayers(Player sender, List<Player> playerlistRed, List<Player> playerlistBlue) {
        Bukkit.broadcastMessage(ChatColor.YELLOW + "No sufficient amount of participants was reached to fill the spots for another round, And thus, Everybody that's left has been assigned a winner. ");

        for (int i = 0; i < playerlistRed.size(); i++) {
            Player p = playerlistRed.get(i);
            String cmd = "lp user " + p.getName() + " parent set done";
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
        }
        playerlistRed.clear();
        for (int i = 0; i < playerlistBlue.size(); i++) {
            Player p = playerlistBlue.get(i);
            String cmd = "lp user " + p.getName() + " parent set done";
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
        }
        playerlistBlue.clear();
        playerlistRed.clear();
    }

    public void cleanMap(Player player, World world) {
        fillArea(world, Material.BARRIER);

        redconfirm.fillCheckpoint1(Material.BARRIER);
        redconfirm.fillCheckpoint2(Material.BARRIER);
        redconfirm.fillCheckpoint3(Material.BARRIER);
        redconfirm.fillCheckpoint4(Material.BARRIER);
        redconfirm.fillCheckpoint5(Material.BARRIER);

        blueconfirm.fillCheckpoint1(Material.BARRIER);
        blueconfirm.fillCheckpoint2(Material.BARRIER);
        blueconfirm.fillCheckpoint3(Material.BARRIER);
        blueconfirm.fillCheckpoint4(Material.BARRIER);
        blueconfirm.fillCheckpoint5(Material.BARRIER);

        int x = -618, y = 65, z = -33;
        int x2 = -528, y2 = 65, z2 = -33;

        Block chestBlock = world.getBlockAt(x, y, z);
        Block chestBlock2 = world.getBlockAt(x2, y2, z2);

        if (chestBlock.getState() instanceof Chest) {
            Chest chest = (Chest) chestBlock.getState();
            Inventory chestInventory = chest.getInventory();

            chestInventory.clear();

            ItemStack waterBucket = new ItemStack(Material.WIND_CHARGE, 16);
            ItemMeta waterbucketmeta = waterBucket.getItemMeta();

            chestInventory.setItem(13, waterBucket);
        }
        if (chestBlock2.getState() instanceof Chest) {
            Chest chest = (Chest) chestBlock2.getState();
            Inventory chestInventory = chest.getInventory();

            chestInventory.clear();

            ItemStack waterBucket = new ItemStack(Material.WIND_CHARGE, 16);
            ItemMeta waterbucketmeta = waterBucket.getItemMeta();

            chestInventory.setItem(13, waterBucket);
        }



        setTridentInChests();

        int xpearl = -668, ypearl = 65, zpearl = -26;
        int xpearl2 = -578, ypearl2 = 65, zpearl2 = -26;

        Block chestBlockPearl = world.getBlockAt(xpearl, ypearl, zpearl);
        Block chestBlockPearl2 = world.getBlockAt(xpearl2, ypearl2, zpearl2);

        if (chestBlockPearl.getState() instanceof Chest) {
            Chest chest = (Chest) chestBlockPearl.getState();
            Inventory chestInventory = chest.getInventory();

            chestInventory.clear();

            ItemStack enderPearls = new ItemStack(Material.ENDER_PEARL, 16);

            chestInventory.setItem(13, enderPearls);
        } else {
            Bukkit.getLogger().warning("No chest found at the specified location.");
        }
        if (chestBlockPearl2.getState() instanceof Chest) {
            Chest chest = (Chest) chestBlockPearl2.getState();
            Inventory chestInventory = chest.getInventory();

            chestInventory.clear();

            ItemStack enderPearls = new ItemStack(Material.ENDER_PEARL, 16);

            chestInventory.setItem(13, enderPearls);
        } else {
            Bukkit.getLogger().warning("No chest found at the specified location.");
        }
    }

    public static void fillArea(World world, Material material) {
        for (int z = -2; z >= -11; z--) {
            world.getBlockAt(-554, 66, z).setType(material);
            world.getBlockAt(-558, 66, z).setType(material);
            world.getBlockAt(-644, 66, z).setType(material);
            world.getBlockAt(-648, 66, z).setType(material);
        }
    }
    public static void setTridentInChests() {
        World world = Bukkit.getServer().getWorld("squidgames");
        if (world == null) {
            Bukkit.getLogger().warning("World 'squidgames' not found.");
            return;
        }

        Block chestBlock1 = world.getBlockAt(-648, 65, -72);
        Block chestBlock2 = world.getBlockAt(-558, 65, -72);

        if (!(chestBlock1.getState() instanceof Chest) || !(chestBlock2.getState() instanceof Chest)) {
            Bukkit.getLogger().warning("One or both blocks are not chests.");
            return;
        }

        Chest chest1 = (Chest) chestBlock1.getState();
        Chest chest2 = (Chest) chestBlock2.getState();
        Inventory inventory1 = chest1.getInventory();
        Inventory inventory2 = chest2.getInventory();

        inventory1.clear();
        inventory2.clear();

        ItemStack trident = new ItemStack(Material.TRIDENT);
        ItemMeta meta = trident.getItemMeta();
        if (meta != null) {
            meta.addEnchant(Enchantment.LOYALTY, 3, true);
            trident.setItemMeta(meta);
        }

        inventory1.setItem(13, trident);
        inventory2.setItem(13, trident);

        Bukkit.getLogger().info(trident.getEnchantments().toString());
        Bukkit.getLogger().info("Set tridents with Loyalty III in the 14th slot of both chests.");
    }
}
