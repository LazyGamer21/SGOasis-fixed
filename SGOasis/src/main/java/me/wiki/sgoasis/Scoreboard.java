package me.wiki.sgoasis;

import me.wiki.sgoasis.Listeners.playerChats;
import me.wiki.sgoasis.Listeners.playerJoins;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Team;

public class Scoreboard {
    public static void createBoard(Player player) {
        org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective objective = board.registerNewObjective("score", "dummy", ChatColor.translateAlternateColorCodes('&', "&b&lSquid Games"));
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);

        objective.getScore(ChatColor.GRAY + " ").setScore(8);

        Team team1 = board.registerNewTeam("role");
        String FiTeamKey = ChatColor.GOLD.toString();
        team1.addEntry(FiTeamKey);
        team1.setPrefix(ChatColor.WHITE + "" + ChatColor.BOLD + "Role: ");

        switch (group.getPlayerPrimaryGroup(player)) {
            case "frontman":
            case "guard":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',(playerChats.convertHexColors(playerChats.getGroupPrefix(player)))));
                break;
            case "default":
            case "player":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#066EA4&lP&#05779D&lL&#048196&lA&#028A8E&lY&#019487&lE&#009D80&lR")));
                break;
            case "red":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#B00000&lR&#D81619&lE&#FF2C32&lD")));
                break;
            case "blue":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#0051B0&lB&#007BB8&lL&#00A4C1&lU&#00CEC9&lE")));
                break;
            case "triangle":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#B00000&lT&#BB1111&lR&#C72323&lI&#D23434&lA&#DD4646&lN&#E85757&lG&#F46969&lL&#FF7A7A&lE")));
                break;
            case "star":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#FFAA1D&lS&#FFBE39&lT&#FFD356&lA&#FFE772&lR")));
                break;
            case "circle":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#07B000&lC&#1EC01A&lI&#35D033&lR&#4CDF4D&lC&#63EF66&lL&#7AFF80&lE")));
                break;
            case "umbrella":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#1B00F5&lU&#2810F6&lM&#3521F8&lB&#4231F9&lR&#4F41FB&lE&#5C51FC&lL&#6962FE&lL&#7672FF&lA")));
                break;
            case "done":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#F5B700&lD&#F2C825&lO&#EED94A&lN&#EBEA6F&lE")));
                break;
            case "dead":
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&',playerChats.convertHexColors("&#F54000&lD&#EC570A&lE&#E36E15&lA&#DA851F&lD")));
                break;
            default:
                team1.setSuffix(ChatColor.translateAlternateColorCodes('&', group.getGroupPrefix(player)));
                break;


        }

        objective.getScore(FiTeamKey).setScore(7);

        Team team2 = board.registerNewTeam("players");
        String SeTeamKey = ChatColor.BLUE.toString();
        team2.addEntry(SeTeamKey);
        team2.setPrefix(ChatColor.WHITE + "" + ChatColor.BOLD + "Players Remaining: ");
        team2.setSuffix(ChatColor.RED + String.valueOf(playerJoins.playerCount));
        objective.getScore(SeTeamKey).setScore(6);

        Team team3 = board.registerNewTeam("game");
        String ThTeamKey = ChatColor.AQUA.toString();
        team3.addEntry(ThTeamKey);
        team3.setPrefix(ChatColor.WHITE + "" + ChatColor.BOLD + "Current Game: ");
        team3.setSuffix(ChatColor.RED + "None");
        objective.getScore(ThTeamKey).setScore(5);

        objective.getScore(ChatColor.GRAY + "... ").setScore(4);
        objective.getScore(ChatColor.BLACK + " ").setScore(3);

        Team team4 = board.registerNewTeam("time");
        String YoTeamKey = ChatColor.LIGHT_PURPLE.toString();
        team4.addEntry(YoTeamKey);
        team4.setPrefix("Time Left: ");
        team4.setSuffix(ChatColor.RED + "N/A");
        objective.getScore(YoTeamKey).setScore(2);

        objective.getScore(ChatColor.DARK_PURPLE + " ").setScore(1);

        Team team5 = board.registerNewTeam("pair");
        String PaTeamKey = ChatColor.DARK_AQUA.toString();
        team5.addEntry(PaTeamKey);
        team5.setPrefix("Partner: ");
        team5.setSuffix(ChatColor.RED + "N/A");
        objective.getScore(PaTeamKey).setScore(0);

        player.setScoreboard(board);
    }
    public static void updatePlayers(int playercount) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            org.bukkit.scoreboard.Scoreboard board = player.getScoreboard();

            Team team1 = board.getTeam("players");
            if (team1 != null) {
                team1.setSuffix(ChatColor.RED + String.valueOf(playercount));
            }
        }
    }
    public static void updateTime(String s) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            org.bukkit.scoreboard.Scoreboard board = player.getScoreboard();

            Team team1 = board.getTeam("time");
            if (team1 != null) {
                team1.setSuffix(ChatColor.RED + String.valueOf(s));
            }
        }
    }
    public static void updateGame(String s) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            org.bukkit.scoreboard.Scoreboard board = player.getScoreboard();

            Team team1 = board.getTeam("game");
            if (team1 != null) {
                team1.setSuffix(ChatColor.RED + String.valueOf(s));
            }
        }
    }
    public static void updatePair(String s, Player player) {
            org.bukkit.scoreboard.Scoreboard board = player.getScoreboard();

            Team team1 = board.getTeam("pair");
            if (team1 != null) {
                team1.setSuffix(ChatColor.RED + String.valueOf(s));
            }
    }
}
