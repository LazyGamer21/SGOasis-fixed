package me.wiki.sgoasis;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.FileInputStream;

public class number {

    private static final BlockVector3[] positions = new BlockVector3[] {
            BlockVector3.at(-3, 84, -36),
            BlockVector3.at(1, 84, -36),
            BlockVector3.at(5, 84, -36)
    };

    public static void pasteCombo(int number) {
        String input = String.format("%03d", number);
        World weWorld = new BukkitWorld(Bukkit.getWorld("squidgames"));

        for (int i = 0; i < 3; i++) {
            String schemName = input.charAt(i) + ".schem";
            File schemFile = new File("plugins/FastAsyncWorldEdit/schematics", schemName);

            if (!schemFile.exists()) {
                //! DEBUG
                SGOasis.sendToAdmins("schem file does not exist");
                continue;
            }

            try (ClipboardReader reader = ClipboardFormats.findByFile(schemFile).getReader(new FileInputStream(schemFile))) {
                Clipboard clipboard = reader.read();
                try (EditSession editSession = WorldEdit.getInstance().newEditSession(weWorld)) {
                    Operation operation = new ClipboardHolder(clipboard)
                            .createPaste(editSession)
                            .to(positions[i])
                            .ignoreAirBlocks(false)
                            .build();
                    Operations.complete(operation);
                }
            } catch (Exception e) {
                //! DEBUG
                SGOasis.sendToAdmins("exception while pasting");
                e.printStackTrace();
            }
        }
    }
}
