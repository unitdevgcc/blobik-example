package dev.blobik.example.datagen.provider;

import dev.blobik.example.BlobikExample;
import dev.blobik.example.block.CustomBlock;
import dev.blobik.example.registration.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.simpleBlockWithItem(ModBlocks.RUBY_ORE.get(), this.cubeAll(ModBlocks.RUBY_ORE.get()));
        this.simpleBlockWithItem(ModBlocks.RUBY_BLOCK.get(), this.cubeAll(ModBlocks.RUBY_BLOCK.get()));
        this.simpleBlockWithItem(ModBlocks.TEST_STONE.get(), this.cubeAll(ModBlocks.TEST_STONE.get()));
        this.simpleBlockWithItem(ModBlocks.RUBY_CHEST.get(), this.cubeAll(ModBlocks.RUBY_CHEST.get()));

        // custom_block переключает модель по состоянию lit.
        ResourceLocation unlitTexture = this.blockTexture(ModBlocks.CUSTOM_BLOCK.get());
        ResourceLocation litTexture = ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, "block/custom_block_lit");
        ModelFile unlit = this.models().cubeAll(BlobikExample.MODID + ":custom_block", unlitTexture);
        ModelFile lit = this.models().cubeAll(BlobikExample.MODID + ":custom_block_lit", litTexture);
        this.getVariantBuilder(ModBlocks.CUSTOM_BLOCK.get())
                .partialState().with(CustomBlock.LIT, false).modelForState().modelFile(unlit).addModel()
                .partialState().with(CustomBlock.LIT, true).modelForState().modelFile(lit).addModel();
        this.itemModels().withExistingParent(BlobikExample.MODID + ":custom_block", unlit.getLocation());

        // семейство ruby_block: stairs, slab, wall из текстуры ruby_block
        ResourceLocation texture = this.blockTexture(ModBlocks.RUBY_BLOCK.get());
        this.stairsBlock(ModBlocks.RUBY_STAIRS.get(), texture);
        this.slabBlock(ModBlocks.RUBY_SLAB.get(), texture, texture);
        this.wallBlock(ModBlocks.RUBY_WALL.get(), texture);
    }
}
