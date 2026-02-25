package me.wiki.sgoasis;

import com.earth2me.essentials.Essentials;
import me.wiki.sgoasis.Listeners.playerChats;
import me.wiki.sgoasis.Listeners.playerJoins;
import me.wiki.sgoasis.commands.ChangePlayerCountCommand;
import me.wiki.sgoasis.commands.opmenu;
import me.wiki.sgoasis.commands.opmenu2;
import me.wiki.sgoasis.commands.whatisthegame;
import me.wiki.sgoasis.cookie.startcookie;
import me.wiki.sgoasis.cookie.tptocookie;
import me.wiki.sgoasis.glass.startglass;
import me.wiki.sgoasis.marbles.pairCommand;
import me.wiki.sgoasis.marbles.passCommand;
import me.wiki.sgoasis.marbles.startmarbles;
import me.wiki.sgoasis.marbles.tptomarbles;
import me.wiki.sgoasis.mingle.mingle;
import me.wiki.sgoasis.mingle.openDoors;
import me.wiki.sgoasis.mingle.playerFlicksLever;
import me.wiki.sgoasis.pentathlon.pentathlonblue.blueconfirm;
import me.wiki.sgoasis.pentathlon.pentathlondone;
import me.wiki.sgoasis.pentathlon.pentathlongetteams;
import me.wiki.sgoasis.pentathlon.pentathlongo;
import me.wiki.sgoasis.pentathlon.pentathlonred.redconfirm;
import me.wiki.sgoasis.rlgl.rlgl;
import me.wiki.sgoasis.rlgl.startrlgl;
import me.wiki.sgoasis.rlgl.tptorlgl;
import me.wiki.sgoasis.skysquid.skysquidnext;
import me.wiki.sgoasis.skysquid.skysquidstart;
import net.luckperms.api.LuckPerms;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class SGOasis extends JavaPlugin {


    private LuckPerms luckPerms;
    private Essentials essentials;
    private static SGOasis instance;

    public static String game = "pregame";
    public static String gameNoInter = "pregame";



    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new playerJoins(), this);
        getServer().getPluginManager().registerEvents(new playerChats(), this);
        getServer().getPluginManager().registerEvents(new opmenu(), this);
        getServer().getPluginManager().registerEvents(new opmenu2(), this);
        getServer().getPluginManager().registerEvents(new rlgl(), this);
        getServer().getPluginManager().registerEvents(new tptorlgl(), this);
        getServer().getPluginManager().registerEvents(new playerPvp(), this);
        getServer().getPluginManager().registerEvents(new tptocookie(), this);
        getServer().getPluginManager().registerEvents(new startcookie(luckPerms), this);
        getServer().getPluginManager().registerEvents(new playerFlicksLever(), this);

        this.getCommand("pass").setExecutor(new passCommand());
        this.getCommand("pair").setExecutor(new pairCommand());
        this.getCommand("opmenu").setExecutor(new opmenu());
        this.getCommand("opmenu2").setExecutor(new opmenu2());
        this.getCommand("whatisthegame").setExecutor(new whatisthegame());
        this.getCommand("mingle").setExecutor(new mingle());
        this.getCommand("opendoors").setExecutor(new openDoors());
        this.getCommand("pentathlongo").setExecutor(new pentathlongo());
        this.getCommand("pentathlongetteams").setExecutor(new pentathlongetteams());
        this.getCommand("pentathlondone").setExecutor(new pentathlondone());
        this.getCommand("redconfirm").setExecutor(new redconfirm());
        this.getCommand("blueconfirm").setExecutor(new blueconfirm());
        this.getCommand("skysquidstart").setExecutor(new skysquidstart());
        this.getCommand("skysquidnext").setExecutor(new skysquidnext());
        this.getCommand("changeplayercount").setExecutor(new ChangePlayerCountCommand());

        instance = this;
        RegisteredServiceProvider<LuckPerms> provider = getServer().getServicesManager().getRegistration(LuckPerms.class);
        if (provider != null) {
            luckPerms = provider.getProvider();
            getLogger().info("lp loaded gang");
        } else {
            getLogger().warning("lp didnt load gang");
        }

        if (Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
            essentials = (Essentials) Bukkit.getPluginManager().getPlugin("Essentials");
            if (essentials == null) {
                getLogger().warning("essentials didnt load gang");
            }else{
                getLogger().info("essentials loaded gang");
            }
        }

        for (Player p : Bukkit.getOnlinePlayers()) {
            if (playerJoins.isContestant(p)) {
                playerJoins.contestants.add(p.getUniqueId());
            }
        }
    }

    @Override
    public void onDisable() {
        intermission.cancelTimers();
        startrlgl.cancelTimers();
        startmarbles.cancelTimers();
        tptomarbles.cancelTimers();
        startglass.cancelTimers();
    }

    public static void sendToAdmins(String message) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (group.getPlayerPrimaryGroup(p).equals("frontman") || group.getPlayerPrimaryGroup(p).equals("ceo")) {
                p.sendMessage(message);
            }
        }
    }


    public LuckPerms getLuckPerms() {
        return luckPerms;
    }
    public Essentials getEssentials() {
        return essentials;
    }

    public static SGOasis getPlugin() {
        return instance;
    }

}
