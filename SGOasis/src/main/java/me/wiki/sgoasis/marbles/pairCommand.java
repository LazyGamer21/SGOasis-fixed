package me.wiki.sgoasis.marbles;

import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.Scoreboard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.*;

public class pairCommand implements CommandExecutor {

    private static final ChatColor[] COLOR_CYCLE = Arrays.stream(ChatColor.values())
            .filter(color -> color.isColor() && color != ChatColor.BLACK && color != ChatColor.DARK_BLUE)
            .toArray(ChatColor[]::new);

    private static final String GROUP_PREFIX = "lp group ";
    private static final String DEFAULT_ROLE = "default";

    public static final Set<String> pairedGroups = new HashSet<>();
    public static final List<Player> pairedPlayers = new ArrayList<>();
    public static final HashMap<Integer, List<Player>> pairs = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player p) || !p.isOp()) return false;
        if (args.length != 2) return false;

        Player p1 = Bukkit.getPlayerExact(args[0]);
        Player p2 = Bukkit.getPlayerExact(args[1]);

        if (p1 == null || p2 == null) return false;

        if (!playerJoins.isContestant(p1) || !playerJoins.isContestant(p2)) return false;

        pairedPlayers.add(p1);
        pairedPlayers.add(p2);

        int pairNumber = getFirstAvailableNumber();
        ChatColor color = COLOR_CYCLE[(pairNumber - 1) % COLOR_CYCLE.length];
        String groupName = String.valueOf(pairNumber);
        String prefix = color + "" + ChatColor.BOLD + pairNumber + ChatColor.WHITE + " ";

        dispatch("lp creategroup " + groupName);
        dispatch(GROUP_PREFIX + groupName + " meta setprefix \"" + prefix + "\"");
        dispatch("lp user " + p1.getName() + " parent set " + groupName);
        dispatch("lp user " + p2.getName() + " parent set " + groupName);

        Scoreboard.updatePair(p2.getName(), p1);
        Scoreboard.updatePair(p1.getName(), p2);

        pairedGroups.add(groupName);
        List<Player> pair = new ArrayList<>();
        pair.add(p1);
        pair.add(p2);
        pairs.put(pairNumber, pair);
        return true;
    }

    private int getFirstAvailableNumber() {
        for (int i = 1; ; i++) {
            String groupName = String.valueOf(i);
            if (!pairedGroups.contains(groupName)) return i;
        }
    }

    private static void dispatch(String command) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
    }

    public static void resetAllPairs() {

        for (Player player : pairedPlayers) {
            for (String group : pairedGroups) {
                dispatch("lp user " + player.getName() + " parent remove " + group);
            }
            dispatch("lp user " + player.getName() + " parent set " + DEFAULT_ROLE);
        }

        for (String group : pairedGroups) {
            dispatch("lp deletegroup " + group);
        }
        pairedGroups.clear();
    }

}