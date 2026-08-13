package dev.blobik.example.datagen;

import dev.blobik.example.BlobikExample;
import dev.blobik.example.datagen.provider.ModBlockStateProvider;
import dev.blobik.example.datagen.provider.ModBlockTags;
import dev.blobik.example.datagen.provider.ModItemModelProvider;
import dev.blobik.example.datagen.provider.ModItemTags;
import dev.blobik.example.datagen.provider.ModLanguage;
import dev.blobik.example.datagen.provider.ModWorldGen;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

// единый событие: ветки includeServer/includeClient соответствуют dataServer/dataClient ранам
@EventBusSubscriber(modid = BlobikExample.MODID)
public final class ModDataGenerator {
    private ModDataGenerator() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        if (event.includeServer()) {
            event.createDatapackRegistryObjects(new RegistrySetBuilder()
                    .add(Registries.CONFIGURED_FEATURE, ModWorldGen::bootstrapConfiguredFeatures)
                    .add(Registries.PLACED_FEATURE, ModWorldGen::bootstrapPlacedFeatures)
                    .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModWorldGen::bootstrapBiomeModifiers));

            event.createBlockAndItemTags(
                    (output, lookup) -> new ModBlockTags(output, lookup, BlobikExample.MODID, event.getExistingFileHelper()),
                    (output, lookup, blockTags) -> new ModItemTags(output, lookup, blockTags, BlobikExample.MODID,
                            event.getExistingFileHelper()));
        }
        if (event.includeClient()) {
            event.createProvider(output -> new ModBlockStateProvider(output, BlobikExample.MODID, event.getExistingFileHelper()));
            event.createProvider(output -> new ModItemModelProvider(output, BlobikExample.MODID, event.getExistingFileHelper()));
            event.createProvider(output -> new ModLanguage(output, BlobikExample.MODID, "ru_ru"));
            event.createProvider(output -> new ModLanguage(output, BlobikExample.MODID, "en_us"));
        }
    }
}
