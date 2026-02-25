package me.wiki.sgoasis.rlgl;

import com.destroystokyo.paper.Title;
import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.cookie.prestartcookie;
import me.wiki.sgoasis.group;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.*;

public class rlgl implements Listener {

    public static List<String> finished = new ArrayList<>();
    public static List<String> finished2 = new ArrayList<>();
    private HashMap<String, Long> playerCooldowns = new HashMap<>();
    public static final Set<String> eliminatedPlayers = new HashSet<>();

    public static int[][] panelLocations = {
            {1, 64, 232},
            {-4, 64, 237},
            {-4, 64, 242},
            {1, 64, 247},
            {-4, 64, 252},
            {1, 64, 257},
            {-4, 64, 262},
            {1, 64, 267},
            {-4, 64, 272},
            {-4, 64, 277},
            {1, 64, 282},
            {1, 64, 287}
    };
    public static int[][] correctPanelLocations = {
            {-4, 64, 232},
            {1, 64, 237},
            {1, 64, 242},
            {-4, 64, 247},
            {1, 64, 252},
            {-4, 64, 257},
            {1, 64, 262},
            {-4, 64, 267},
            {1, 64, 272},
            {1, 64, 277},
            {-4, 64, 282},
            {-4, 64, 287}
    };
    public static int[][] allPanelLocations = new int[panelLocations.length + correctPanelLocations.length][3];

    static {
        System.arraycopy(panelLocations, 0, allPanelLocations, 0, panelLocations.length);
        System.arraycopy(correctPanelLocations, 0, allPanelLocations, panelLocations.length, correctPanelLocations.length);
    }



    public static ItemStack toggler(Material m, String c) {
        ItemStack toggler = new ItemStack(m, 1);
        ItemMeta togglermeta = toggler.getItemMeta();
        if (m == Material.RED_DYE) {
            togglermeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&c&l" + c + " LIGHT"));
        }
        if (m == Material.SLIME_BALL) {
            togglermeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&a&l" + c + " LIGHT"));
        }
        toggler.setItemMeta(togglermeta);
        Player player1 = Bukkit.getPlayer("NickelBoy");
        Player player2 = Bukkit.getPlayer("criii");

        if (player1 != null && player1.isOnline()) {
            player1.getInventory().setItem(0, toggler);
        }

        if (player2 != null && player2.isOnline()) {
            player2.getInventory().setItem(0, toggler);
        }

        return toggler;
    }


    public static boolean lesserred = false;
    @EventHandler
    public void rightClickEvent(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        World w = p.getWorld();

        if (p.getName().equals("NickelBoy") || p.getName().equals("criii")) {
            long currentTime = System.currentTimeMillis();
            String playerName = p.getName();

            if (playerCooldowns.containsKey(playerName)) {
                long lastClickTime = playerCooldowns.get(playerName);
                if (currentTime - lastClickTime < 1000) {
                    return;
                }
            }

            playerCooldowns.put(playerName, currentTime);

            if (e.getItem() != null && e.getItem().getItemMeta() != null) {
                if (e.getItem().getItemMeta().getDisplayName().equals(ChatColor.translateAlternateColorCodes('&', "&a&lGREEN LIGHT"))) {
                    if (SGOasis.game.equals("rlgl") || SGOasis.game.equals("prerlgl")) {
                        toggler(Material.RED_DYE, "RED");
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            pl.playSound(pl.getLocation(), Sound.ENTITY_ELDER_GUARDIAN_CURSE, 1.0F, 1.0F);
                        }
                        Entity giant = Bukkit.getWorld("squidgames").getEntity(tptorlgl.getGiantUUID());
                        if (giant instanceof LivingEntity) {
                            rotateGiant((LivingEntity) giant, 180);
                        }
                        lesserred = true;
                        Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {
                            startrlgl.light = "red";
                        }, 30L);

                        fillWithRed(p.getWorld());
                    }
                }
                if (e.getItem().getItemMeta().getDisplayName().equals(ChatColor.translateAlternateColorCodes('&', "&c&lRED LIGHT"))) {
                    if (SGOasis.game.equals("rlgl") || SGOasis.game.equals("prerlgl")) {
                        toggler(Material.SLIME_BALL, "GREEN");
                        startrlgl.light = "green";
                        lesserred = false;
                        for (Player pl : Bukkit.getOnlinePlayers()) {
                            pl.playSound(pl.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_PLACE, 0.1F, 1.0F);
                        }

                        Entity giant = Bukkit.getWorld("squidgames").getEntity(tptorlgl.getGiantUUID());
                        if (giant instanceof LivingEntity) {
                            rotateGiant((LivingEntity) giant, -180);
                        }

                        // FILL BACK
                        fillBack(w);
                    }
                }
            }
        }
    }

    @EventHandler
    public void playerMoves(PlayerMoveEvent e) {
        if (SGOasis.game.equals("rlgl")) {
            if (startrlgl.light.equals("red") && lesserred) {
                if (playerJoins.isContestant(e.getPlayer()) &&
                        e.getPlayer().getLocation().getZ() > -460 && e.getPlayer().getLocation().getZ() < -312) {
                    Player p = e.getPlayer();

                    if (!eliminatedPlayers.contains(p.getName())) {
                        double distanceMoved = e.getFrom().distance(e.getTo());

                        if (distanceMoved > 0.05) {
                            Firework firework = p.getWorld().spawn(p.getLocation(), Firework.class);
                            FireworkMeta meta = firework.getFireworkMeta();

                            meta.setPower(1);
                            firework.setFireworkMeta(meta);

                            firework.addPassenger(p);

                            eliminatedPlayers.add(p.getName());

                            new BukkitRunnable() {
                                @Override
                                public void run() {

                                    firework.detonate();
                                    Bukkit.broadcastMessage(ChatColor.RED + p.getDisplayName() + ChatColor.RED + " has been eliminated.");
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "tempban " + p.getName() + " 8h @sgDeath");

                                    p.kickPlayer("You have lost, Thank you for participating!");
                                }
                            }.runTaskLater(SGOasis.getPlugin(), 90L);
                        }
                    }
                }
            }
            if (playerJoins.isContestant(e.getPlayer())) {
                if (!finished.contains(e.getPlayer().getName())) {
                    if (e.getPlayer().getLocation().getZ() < -460) {
                        e.getPlayer().sendTitle(ChatColor.GREEN + "" + ChatColor.BOLD + "PASSED!", "");
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', group.convertHexColors(group.getGroupPrefix(e.getPlayer())) + "&3[&f#" + e.getPlayer().getDisplayName() + "&3] " + e.getPlayer().getName() + " &ahas passed&f!"));
                        finished.add(e.getPlayer().getName());
                    }
                }
            }
        } else if (SGOasis.game.equals("cookie") && playerJoins.isContestant(e.getPlayer()) && prestartcookie.freeze) {
            e.setCancelled(true);
        }else if (SGOasis.game.equals("glass") && e.getPlayer().getGameMode() == GameMode.ADVENTURE) {
            Player player = e.getPlayer();
            Location loc = player.getLocation();
            World world = player.getWorld();

            double y = loc.getY() - 0.1;

            double[][] offsets = {
                    {0.3, 0.3},
                    {-0.3, 0.3},
                    {0.3, -0.3},
                    {-0.3, -0.3}
            };

            Set<Block> blocksUnderPlayer = new HashSet<>();
            for (double[] offset : offsets) {
                int checkX = (int) Math.floor(loc.getX() + offset[0]);
                int checkY = (int) Math.floor(y);
                int checkZ = (int) Math.floor(loc.getZ() + offset[1]);
                blocksUnderPlayer.add(world.getBlockAt(checkX, checkY, checkZ));
            }

            for (Block blockBeneath : blocksUnderPlayer) {
                if (blockBeneath.getType() != Material.LIGHT_BLUE_STAINED_GLASS) continue;

                for (int i = 0; i < allPanelLocations.length; i++) {
                    int x = allPanelLocations[i][0];
                    int yPanel = allPanelLocations[i][1];
                    int z = allPanelLocations[i][2];

                    boolean isSteppedOn = false;

                    for (int dx = 0; dx < 3 && !isSteppedOn; dx++) {
                        for (int dz = 0; dz < 3 && !isSteppedOn; dz++) {
                            if (blockBeneath.equals(world.getBlockAt(x + dx, yPanel, z + dz))) {
                                isSteppedOn = true;
                            }
                        }
                    }

                    if (isSteppedOn) {
                        final int wallZ = 235 + i * 5 - 60;

                        Bukkit.getScheduler().runTaskLater(SGOasis.getPlugin(), () -> {
                            for (int x2 = -4; x2 <= 4; x2++) {
                                for (int dy = 0; dy < 2; dy++) {
                                    Block barrier = world.getBlockAt(x2, 65 + dy, wallZ);
                                    barrier.setType(Material.AIR);
                                }
                            }
                        }, 4L);

                        boolean isCorrect = false;
                        for (int[] correct : correctPanelLocations) {
                            if (correct[0] == x && correct[1] == yPanel && correct[2] == z) {
                                isCorrect = true;
                                break;
                            }
                        }

                        if (isCorrect) {

                        } else {
                            for (int px = 0; px < 3; px++) {
                                for (int pz = 0; pz < 3; pz++) {
                                    Block glass = world.getBlockAt(x + px, yPanel, z + pz);
                                    if (glass.getType() == Material.LIGHT_BLUE_STAINED_GLASS) {
                                        BlockData data = glass.getBlockData();
                                        glass.setType(Material.AIR);
                                        FallingBlock falling = world.spawnFallingBlock(
                                                glass.getLocation().add(0.5, 0, 0.5), data);
                                        falling.setDropItem(false);
                                        falling.setGravity(true);
                                    }
                                }
                            }

                            player.setVelocity(new Vector(0, -1, 0));
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.playSound(p.getLocation(), Sound.BLOCK_GLASS_BREAK, 1, 1);
                            }
                        }

                        return;
                    }
                }
            }
        }else if (SGOasis.game.equals("jumprope")) {
            if (playerJoins.isContestant(e.getPlayer())) {
                if (!finished2.contains(e.getPlayer().getName())) {
                    if (e.getPlayer().getLocation().getX() < -614) {
                        e.getPlayer().sendTitle(ChatColor.GREEN + "" + ChatColor.BOLD + "PASSED!", "");
                        Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', group.convertHexColors(group.getGroupPrefix(e.getPlayer())) + "&3[&f#" + e.getPlayer().getDisplayName() + "&3] " + e.getPlayer().getName() + " &ahas passed&f!"));
                        finished2.add(e.getPlayer().getName());
                    }
                }
            }
        }
    }



        private void fillWithRed(World world) {
        for (int x = -271; x >= -331; x--) {
            for (int z = -459; z <= -313; z++) {
                Block block = world.getBlockAt(x, 64, z);
                block.setType(Material.REDSTONE_BLOCK);
            }
        }
    }

    private void fillBack(World world) {
        List<BlockDataEntry> blocksToCopy = new ArrayList<>();
        for (int x = -401; x <= -341; x++) {
            for (int z = -459; z <= -313; z++) {
                Block block = world.getBlockAt(x, 64, z);
                blocksToCopy.add(new BlockDataEntry(block.getType(), block.getBlockData()));
            }
        }

        if (blocksToCopy.isEmpty()) {
            Bukkit.getLogger().warning("No blocks to copy from the source area.");
            return;
        }

        int index = 0;
        for (int x = -271; x >= -331; x--) {
            for (int z = -459; z <= -313; z++) {
                Block block = world.getBlockAt(x, 64, z);
                BlockDataEntry entry = blocksToCopy.get(index++);
                block.setType(entry.getType());
                block.setBlockData(entry.getBlockData());
            }
        }
    }

    private void rotateGiant(LivingEntity giant, float angle) {
        if (giant == null) return;

        float initialYaw = giant.getLocation().getYaw();

        float targetYaw = initialYaw + angle;

        Location loc = giant.getLocation();
        loc.setYaw(targetYaw);
        giant.teleport(loc);
    }

    private static class BlockDataEntry {
        private final Material type;
        private final BlockData blockData;

        public BlockDataEntry(Material type, BlockData blockData) {
            this.type = type;
            this.blockData = blockData.clone();
        }

        public Material getType() {
            return type;
        }

        public BlockData getBlockData() {
            return blockData;
        }
    }
    public static void resetGlassPanels(World world) {
        for (int[] coords : panelLocations) {
            int x = coords[0];
            int y = coords[1];
            int z = coords[2];
            for (int dx = 0; dx < 3; dx++) {
                for (int dz = 0; dz < 3; dz++) {
                    Block glass = world.getBlockAt(x + dx, y, z + dz);
                    glass.setType(Material.LIGHT_BLUE_STAINED_GLASS);
                }
            }
        }
    }

    public static void resetBarrierWalls(World world) {
        for (int i = 0; i < 12; i++) {
            int z = 235 + i * 5;
            for (int x = -4; x <= 4; x++) {
                for (int dy = 0; dy < 2; dy++) {
                    Block barrier = world.getBlockAt(x, 65 + dy, z);
                    barrier.setType(Material.BARRIER);
                }
            }
        }
    }

}
