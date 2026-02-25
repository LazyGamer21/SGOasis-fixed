package me.wiki.sgoasis.commands;

import me.wiki.sgoasis.SGOasis;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class whatisthegame implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (sender.isOp()) {
            sender.sendMessage(SGOasis.game);
        }
        return false;
    }
}
