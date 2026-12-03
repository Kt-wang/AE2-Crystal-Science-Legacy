package ae2csl.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;

import javax.annotation.Nullable;
import java.util.UUID;

public final class ServerUtil {

    /** Reach allowed for client-initiated machine actions; matches the distance AE2 containers enforce. */
    private static final double MAX_ACTION_DISTANCE = 64.0;

    private ServerUtil() {}

    /**
     * Guards server-bound action packets: without this any client could re-target another player's
     * machine by simply sending a different block position.
     */
    public static boolean isWithinReach(@Nullable EntityPlayer player, @Nullable BlockPos pos) {
        return player != null && pos != null
            && player.getDistanceSq(pos) <= MAX_ACTION_DISTANCE * MAX_ACTION_DISTANCE;
    }

    public static String getPlayerNameByUUID(UUID uuid, MinecraftServer server) {
        EntityPlayerMP online = server.getPlayerList().getPlayerByUUID(uuid);
        if (online != null) return online.getGameProfile().getName();
        // Offline: 1.12.2 doesn't have a simple offline name cache
        return "Unknown";
    }
}
