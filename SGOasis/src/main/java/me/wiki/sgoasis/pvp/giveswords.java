package me.wiki.sgoasis.pvp;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class giveswords {
    public static void givethem() {
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.getInventory().addItem(new ItemStack(Material.WOODEN_SWORD, 1));
            p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
        }
        Bukkit.broadcastMessage(ChatColor.GREEN + "You have received a Wooden Sword!");
    }
}
