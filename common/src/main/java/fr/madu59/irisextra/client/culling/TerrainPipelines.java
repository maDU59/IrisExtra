package fr.madu59.irisextra.client.culling;

import net.minecraft.resources.ResourceLocation;

import java.util.HashSet;
import java.util.Set;

import com.mojang.blaze3d.pipeline.RenderPipeline;

public class TerrainPipelines {
    private static final Set<ResourceLocation> cutout = new HashSet<>();
    private static final Set<ResourceLocation> solid = new HashSet<>();

    private static void init(){
        cutout.add(ResourceLocation.tryParse("sodium:pipeline/terrain_cutout"));
        cutout.add(ResourceLocation.tryParse("sodium:pipeline/terrain_cutout_mipped"));
        cutout.add(ResourceLocation.tryParse("minecraft:pipeline/terrain_cutout"));
        cutout.add(ResourceLocation.tryParse("minecraft:pipeline/terrain_cutout_mipped"));
        cutout.add(ResourceLocation.tryParse("sodium:pipeline/cutout_terrain"));
        cutout.add(ResourceLocation.tryParse("sodium:pipeline/cutout_mipped_terrain"));
        cutout.add(ResourceLocation.tryParse("minecraft:pipeline/cutout_terrain"));
        cutout.add(ResourceLocation.tryParse("minecraft:pipeline/cutout_mipped_terrain"));
        solid.add(ResourceLocation.tryParse("sodium:pipeline/terrain_solid"));
        solid.add(ResourceLocation.tryParse("sodium:pipeline/terrain_solid_mipped"));
        solid.add(ResourceLocation.tryParse("minecraft:pipeline/terrain_solid"));
        solid.add(ResourceLocation.tryParse("minecraft:pipeline/terrain_solid_mipped"));
        solid.add(ResourceLocation.tryParse("sodium:pipeline/solid_terrain"));
        solid.add(ResourceLocation.tryParse("sodium:pipeline/solid_mipped_terrain"));
        solid.add(ResourceLocation.tryParse("minecraft:pipeline/solid_terrain"));
        solid.add(ResourceLocation.tryParse("minecraft:pipeline/solid_mipped_terrain"));
    }

    public static boolean isSolidOrCutout(ResourceLocation pipeline){
        return isSolid(pipeline) || isCutout(pipeline);
    }

    public static boolean isSolid(ResourceLocation pipeline){
        return solid.contains(pipeline);
    }

    public static boolean isCutout(ResourceLocation pipeline){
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
