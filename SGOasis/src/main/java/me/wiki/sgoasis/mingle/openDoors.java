package me.wiki.sgoasis.mingle;

import me.wiki.sgoasis.mingle.mingle;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class openDoors implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (p.isOp()) {
                mingle.setIronDoorsOpen();
            }
            for (Player pl : Bukkit.getOnlinePlayers()) {
                pl.setGlowing(false);
            }
        }
        return false;
    }
}
