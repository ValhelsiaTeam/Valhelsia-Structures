package com.stal111.valhelsia_structures.utils;

import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;

/**
 * Structure Utils <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.utils.StructureUtils
 * <p>
 * Some utilities needed for structure placement.
 *
 * @author Valhelsia Team
 * @version 1.19 - 0.2.0
 */
public class StructureUtils {

    /**
     * Checks whether the height difference of the four corners of the structure is smaller than the required flatness delta.
     *
     * @param context the piece generator context
     * @param size    the size of the structure
     * @return <code>true</code> if the surface is flat at the position
     */
    public static boolean isSurfaceFlat(Structure.GenerationContext context, int size, int flatnessDelta) {
        ChunkPos pos = context.chunkPos();
        int startX = pos.getMiddleBlockX() - size / 2;
        int startZ = pos.getMiddleBlockZ() - size / 2;
        int[] cornerHeights = getCornerHeights(context, startX, size, startZ, size);

        int minHeight = Math.min(Math.min(cornerHeights[0], cornerHeights[1]), Math.min(cornerHeights[2], cornerHeights[3]));
        int maxHeight = Math.max(Math.max(cornerHeights[0], cornerHeights[1]), Math.max(cornerHeights[2], cornerHeights[3]));

        return maxHeight - minHeight <= flatnessDelta;
    }

    public static int[] getCornerHeights(Structure.GenerationContext context, int startX, int xSize, int startZ, int zSize) {
        ChunkGenerator generator = context.chunkGenerator();
        LevelHeightAccessor heightAccessor = context.heightAccessor();
        RandomState randomState = context.randomState();

        return new int[]{
                generator.getFirstOccupiedHeight(startX, startZ, Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState),
                generator.getFirstOccupiedHeight(startX, startZ + zSize, Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState),
                generator.getFirstOccupiedHeight(startX + xSize, startZ, Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState),
                generator.getFirstOccupiedHeight(startX + xSize, startZ + zSize, Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState)
        };
    }
}
