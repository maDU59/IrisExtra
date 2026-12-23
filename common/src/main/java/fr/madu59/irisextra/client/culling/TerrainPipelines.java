package fr.madu59.irisextra.client.culling;

import net.minecraft.resources.Identifier;

import java.util.HashSet;
import java.util.Set;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

public class TerrainPipelines {
    private static final Set<Identifier> cutout = new HashSet<>();
    private static final Set<Identifier> solid = new HashSet<>();

    private static void init(){
        cutout.add(Identifier.tryParse("sodium:pipeline/terrain_cutout"));
        cutout.add(Identifier.tryParse("sodium:pipeline/terrain_cutout_mipped"));
        cutout.add(Identifier.tryParse("minecraft:pipeline/terrain_cutout"));
        cutout.add(Identifier.tryParse("minecraft:pipeline/terrain_cutout_mipped"));
        cutout.add(Identifier.tryParse("sodium:pipeline/cutout_terrain"));
        cutout.add(Identifier.tryParse("sodium:pipeline/cutout_mipped_terrain"));
        cutout.add(Identifier.tryParse("minecraft:pipeline/cutout_terrain"));
        cutout.add(Identifier.tryParse("minecraft:pipeline/cutout_mipped_terrain"));
        solid.add(Identifier.tryParse("sodium:pipeline/terrain_solid"));
        solid.add(Identifier.tryParse("sodium:pipeline/terrain_solid_mipped"));
        solid.add(Identifier.tryParse("minecraft:pipeline/terrain_solid"));
        solid.add(Identifier.tryParse("minecraft:pipeline/terrain_solid_mipped"));
        solid.add(Identifier.tryParse("sodium:pipeline/solid_terrain"));
        solid.add(Identifier.tryParse("sodium:pipeline/solid_mipped_terrain"));
        solid.add(Identifier.tryParse("minecraft:pipeline/solid_terrain"));
        solid.add(Identifier.tryParse("minecraft:pipeline/solid_mipped_terrain"));
    }

    public static boolean isSolidOrCutout(Identifier pipeline){
        return isSolid(pipeline) || isCutout(pipeline);
    }

    public static boolean isSolid(Identifier pipeline){
        return solid.contains(pipeline);
    }

    public static boolean isCutout(Identifier pipeline){
        return cutout.contains(pipeline);
    }

    public static boolean isSolidOrCutout(RenderPipeline pipeline){
        return isSolid(pipeline) || isCutout(pipeline);
    }

    public static boolean isSolid(RenderPipeline pipeline){
        return isSolid(pipeline.getLocation());
    }

    public static boolean isCutout(RenderPipeline pipeline){
        return isCutout(pipeline.getLocation());
    }

    static{
        init();
    }
}
