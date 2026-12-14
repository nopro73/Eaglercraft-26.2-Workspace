package net.minecraft.client.custom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.MapColor;

public class ModState {
    public static boolean toggleSprint = true, minimapEnabled = true, bigMapEnabled = false, frontSnap = false;
    public static final int MAP_RAD = 48, MAP_SIZE = 97;
    public static final int[] mapColors = new int[MAP_SIZE * MAP_SIZE];
    private static int tickCounter = 0;

    public static void updateMapCache(Minecraft mc) {
        if ((!minimapEnabled && !bigMapEnabled) || mc.level == null || mc.player == null || (tickCounter++ % 10) != 0) return;
        ClientLevel level = mc.level;
        int px = mc.player.getBlockX(), pz = mc.player.getBlockZ();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int dz = -MAP_RAD; dz <= MAP_RAD; dz++) {
            for (int dx = -MAP_RAD; dx <= MAP_RAD; dx++) {
                int wx = px + dx, wz = pz + dz, idx = (dz + MAP_RAD) * MAP_SIZE + (dx + MAP_RAD);
                if (!level.hasChunk(wx >> 4, wz >> 4)) { mapColors[idx] = 0xAA111111; continue; }
                pos.set(wx, level.getHeight(Heightmap.Types.MOTION_BLOCKING, wx, wz) - 1, wz);
                MapColor c = level.getBlockState(pos).getMapColor(level, pos);
                mapColors[idx] = 0xFF000000 | (c != null ? c.col : 0x333333);
            }
        }
    }
}
