package me.wiki.sgoasis.mingle;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.group;
import me.wiki.sgoasis.mingle.mingle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class playerFlicksLever implements Listener {
    @EventHandler
    public void onLeverFlick(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) return;
        if (group.getPlayerPrimaryGroup(event.getPlayer()).equalsIgnoreCase("frontman")) return;

        Block block = event.getClickedBlock();

        if (block.getType() == Material.LEVER) {
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                if (!mingle.AllowedToFlick) {
                    event.setCancelled(true);
                }
            }
        }
    }

    @EventHandler
    public void onDispenserInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        Block block = event.getClickedBlock();

        if (block == null || block.getType() != Material.DISPENSER) return;

        if ("pentathlon".equals(SGOasis.game) && !player.isOp()) {
            event.setCancelled(true);
        }
    }
    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        if (event.getEntity() instanceof EnderPearl) {
            EnderPearl enderPearl = (EnderPearl) event.getEntity();
            if (enderPearl.getShooter() instanceof Player) {
                Player player = (Player) enderPearl.getShooter();
                Location hitLocation = enderPearl.getLocation();
                Block hitBlock = hitLocation.getBlock();

                BlockFace hitFace = event.getHitBlockFace();
                if (hitFace != null) {
                    BlockFace oppositeFace = hitFace.getOppositeFace();

                    Block adjacentBlock = hitBlock.getRelative(oppositeFace);
                    Material adjacentMaterial = adjacentBlock.getType();


                    if (adjacentMaterial != Material.DIAMOND_BLOCK) {
                        player.setHealth(0);
                    }
                }
            }
        }
    }
}
