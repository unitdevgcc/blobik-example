package dev.blobik.example.datagen.provider;

import java.util.concurrent.CompletableFuture;

import dev.blobik.example.registration.ModBlocks;
import dev.blobik.example.registration.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockTags extends BlockTagsProvider {
    public ModBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
            String modId, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider lookupProvider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.RUBY_ORE.get(), ModBlocks.RUBY_BLOCK.get(),
                ModBlocks.TEST_STONE.get(), ModBlocks.CUSTOM_BLOCK.get(),
                ModBlocks.RUBY_CHEST.get(), ModBlocks.RUBY_STAIRS.get(),
                ModBlocks.RUBY_SLAB.get(), ModBlocks.RUBY_WALL.get());
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.RUBY_ORE.get(), ModBlocks.RUBY_BLOCK.get(),
                ModBlocks.RUBY_STAIRS.get(), ModBlocks.RUBY_SLAB.get(),
                ModBlocks.RUBY_WALL.get());
        // пустой incorrect-тег: рубиновая кирка добывает любые блоки
        tag(ModTags.INCORRECT_FOR_RUBY_TOOL);
    }
}
