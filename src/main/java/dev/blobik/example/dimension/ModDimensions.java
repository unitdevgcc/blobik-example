package dev.blobik.example.dimension;

import dev.blobik.example.BlobikExample;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

// json файлы измерения лежат в data/blobik_example: dimension_type, worldgen, dimension
public final class ModDimensions {
    public static final ResourceKey<LevelStem> TEST_DIMENSION = ResourceKey.create(
            Registries.LEVEL_STEM, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, "test_dimension"));
    public static final ResourceKey<Level> TEST_LEVEL = ResourceKey.create(
            Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, "test_dimension"));
    public static final ResourceKey<DimensionType> TEST_TYPE = ResourceKey.create(
            Registries.DIMENSION_TYPE, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, "test_type"));

    private ModDimensions() {
    }
}
