package me.wiki.sgoasis.Listeners;

import me.wiki.sgoasis.SGOasis;
import me.wiki.sgoasis.group;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChatEvent;
import org.eclipse.sisu.Priority;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class playerChats implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerChats(PlayerChatEvent e) {
        if (playerJoins.isContestant(e.getPlayer())) {
            e.setFormat(ChatColor.translateAlternateColorCodes('&',
                    convertHexColors(getGroupPrefix(e.getPlayer())) + "&3[&f#" + e.getPlayer().getDisplayName() + "&3] "
                            + e.getPlayer().getName() + "&7: ") + ChatColor.GRAY + e.getMessage());
        }
        if (group.getPlayerPrimaryGroup(e.getPlayer()).equals("guard") || group.getPlayerPrimaryGroup(e.getPlayer()).equals("frontman")) {
            e.setFormat(ChatColor.translateAlternateColorCodes('&', convertHexColors(getGroupPrefix(e.getPlayer())) +
                    convertHexColors("&#EF7AFF" + e.getPlayer().getName())
                            + "&7: ") + ChatColor.GRAY + e.getMessage());

        }
    }
    public static String getGroupPrefix(Player player) {
        UserManager userManager = SGOasis.getPlugin(SGOasis.class).getLuckPerms().getUserManager();
        User user = userManager.getUser(player.getUniqueId());
        if (user != null) {
            CachedMetaData metaData = user.getCachedData().getMetaData();
            return metaData.getPrefix();
        }
        return "";
    }

    public static String convertHexColors(String input) {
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
}
