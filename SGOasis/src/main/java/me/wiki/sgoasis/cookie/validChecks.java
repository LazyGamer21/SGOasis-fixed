package me.wiki.sgoasis.cookie;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class validChecks {

    private static final int circlemaxX2 = -32;
    private static final int circlemaxY2 = 66;
    private static final int circlemaxZ2 = -426;
    private static final int circleminX2 = -46;
    private static final int circleminY2 = 66;
    private static final int circleminZ2 = -440;

    private static final int circlemaxX1 = -32;
    private static final int circlemaxY1 = 57;
    private static final int circlemaxZ1 = -448;
    private static final int circleminX1 = -46;
    private static final int circleminY1 = 57;
    private static final int circleminZ1 = -462;

    private static final int trianglemaxX2 = -6;
    private static final int trianglemaxY2 = 66;
    private static final int trianglemaxZ2 = -426;
    private static final int triangleminX2 = -20;
    private static final int triangleminY2 = 66;
    private static final int triangleminZ2 = -440;

    private static final int trianglemaxX1 = -6;
    private static final int trianglemaxY1 = 57;
    private static final int trianglemaxZ1 = -448;
    private static final int triangleminX1 = -20;
    private static final int triangleminY1 = 57;
    private static final int triangleminZ1 = -462;

    private static final int starmaxX2 = 20;
    private static final int starmaxY2 = 66;
    private static final int starmaxZ2 = -426;
    private static final int starminX2 = 6;
    private static final int starminY2 = 66;
    private static final int starminZ2 = -440;

    private static final int starmaxX1 = 20;
    private static final int starmaxY1 = 57;
    private static final int starmaxZ1 = -448;
    private static final int starminX1 = 6;
    private static final int starminY1 = 57;
    private static final int starminZ1 = -462;

    private static final int umbrellamaxX2 = 44;
    private static final int umbrellamaxY2 = 66;
    private static final int umbrellamaxZ2 = -426;
    private static final int umbrellaminX2 = 32;
    private static final int umbrellaminY2 = 66;
    private static final int umbrellaminZ2 = -440;

    private static final int umbrellamaxX1 = 46;
    private static final int umbrellamaxY1 = 57;
    private static final int umbrellamaxZ1 = -448;
    private static final int umbrellaminX1 = 32;
    private static final int umbrellaminY1 = 57;
    private static final int umbrellaminZ1 = -462;

    public static boolean circleCheck(Location blockLocation, BlockBreakEvent event, String group) {
        if (startcookie.isInArea(blockLocation, circleminX1, circleminY1, circleminZ1, circlemaxX1, circlemaxY1, circlemaxZ1) ||
                startcookie.isInArea(blockLocation, circleminX2, circleminY2, circleminZ2, circlemaxX2, circlemaxY2, circlemaxZ2)) {

            if (!Objects.equals(group, "circle")) {

                if (!event.getPlayer().isOp()) {
                    event.setCancelled(true);

                    return false;
                }
            }
        }
        return true;
    }
    public static boolean triangleCheck(Location blockLocation, BlockBreakEvent event, String group) {
        if (startcookie.isInArea(blockLocation, triangleminX1, triangleminY1, triangleminZ1, trianglemaxX1, trianglemaxY1, trianglemaxZ1) ||
                startcookie.isInArea(blockLocation, triangleminX2, triangleminY2, triangleminZ2, trianglemaxX2, trianglemaxY2, trianglemaxZ2)) {

            if (!Objects.equals(group, "triangle")) {

                if (!event.getPlayer().isOp()) {
                    event.setCancelled(true);

                    return false;
                }
            }
        }
        return true;
    }
    public static boolean starCheck(Location blockLocation, BlockBreakEvent event, String group) {
        if (startcookie.isInArea(blockLocation, starminX1, starminY1, starminZ1, starmaxX1, starmaxY1, starmaxZ1) ||
                startcookie.isInArea(blockLocation, starminX2, starminY2, starminZ2, starmaxX2, starmaxY2, starmaxZ2)) {

            if (!Objects.equals(group, "star")) {

                if (!event.getPlayer().isOp()) {
                    event.setCancelled(true);

                    return false;
                }
            }
        }
        return true;
    }
    public static boolean umbrellaCheck(Location blockLocation, BlockBreakEvent event, String group) {
        if (startcookie.isInArea(blockLocation, umbrellaminX1, umbrellaminY1, umbrellaminZ1, umbrellamaxX1, umbrellamaxY1, umbrellamaxZ1) ||
                startcookie.isInArea(blockLocation, umbrellaminX2, umbrellaminY2, umbrellaminZ2, umbrellamaxX2, umbrellamaxY2, umbrellamaxZ2)) {

            if (!Objects.equals(group, "umbrella")) {

                if (!event.getPlayer().isOp()) {
                    event.setCancelled(true);

                    return false;
                }
            }
        }
        return true;
    }
}
