package me.wiki.sgoasis;

import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.entity.Player;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class group {
    public static String getPlayerPrimaryGroup(Player player) {
        UserManager userManager = SGOasis.getPlugin(SGOasis.class).getLuckPerms().getUserManager();
        User user = userManager.getUser(player.getUniqueId());

        // If LuckPerms isn't ready, return "default" instead of null
        if (user != null) {
            String group = user.getPrimaryGroup();
            return (group != null) ? group : "default";
        }

        return "default";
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
