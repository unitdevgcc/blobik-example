package dev.blobik.example.datagen.provider;

import java.util.Set;

import dev.blobik.example.BlobikExample;
import dev.blobik.example.registration.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/**
 * bootstrap-методы вызываются через RegistrySetBuilder в ModDataGenerator.
 */
public final class ModWorldGen {
    public static final ResourceKey<ConfiguredFeature<?, ?>> RUBY_ORE = key(
            Registries.CONFIGURED_FEATURE, "ruby_ore");
    public static final ResourceKey<PlacedFeature> RUBY_ORE_PLACED = key(
            Registries.PLACED_FEATURE, "ruby_ore");
    public static final ResourceKey<BiomeModifier> RUBY_ORE_BIOME_MODIFIER = key(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS, "ruby_ore");

    private ModWorldGen() {
    }

    public static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        FeatureUtils.register(context, RUBY_ORE, Feature.ORE,
                new OreConfiguration(
                        new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD),
                        ModBlocks.RUBY_ORE.get().defaultBlockState(),
                        9,   // размер жилы
                        0.2F // шанс отбрасывания пустого места в жиле
                ));
    }

    // 8 попыток, высота -64..32, только в своих биомах
    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);
        PlacementUtils.register(context, RUBY_ORE_PLACED, configured.getOrThrow(RUBY_ORE),
                CountPlacement.of(8),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(32)),
                BiomeFilter.biome());
    }

    public static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);
        context.register(RUBY_ORE_BIOME_MODIFIER,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                        HolderSet.direct(placed.getOrThrow(RUBY_ORE_PLACED)),
                        GenerationStep.Decoration.UNDERGROUND_ORES));
    }

    private static <T> ResourceKey<T> key(ResourceKey<? extends net.minecraft.core.Registry<T>> registry, String path) {
        return ResourceKey.create(registry, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, path));
    }
}
