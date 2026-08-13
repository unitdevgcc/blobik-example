package dev.blobik.example.registration;

import dev.blobik.example.block.CustomBlock;
import dev.blobik.example.block.RubyChestBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

public final class ModBlocks {
    public static final DeferredBlock<Block> RUBY_ORE = Registration.BLOCKS.registerSimpleBlock("ruby_ore",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE).strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE));

    public static final DeferredBlock<Block> RUBY_BLOCK = Registration.BLOCKS.registerSimpleBlock("ruby_block",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL));

    // поверхность кастомного измерения (см. data/blobik_example/worldgen)
    public static final DeferredBlock<Block> TEST_STONE = Registration.BLOCKS.registerSimpleBlock("test_stone",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE).strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE));

    // светится по клику ПКМ: свет задаётся в lightLevel через состояние lit
    public static final DeferredBlock<CustomBlock> CUSTOM_BLOCK =
            Registration.BLOCKS.registerBlock("custom_block", CustomBlock::new,
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_LIGHT_BLUE)
                            .lightLevel(s -> s.getValue(CustomBlock.LIT) ? 15 : 0)
                            .strength(2.0F));

    public static final DeferredBlock<RubyChestBlock> RUBY_CHEST =
            Registration.BLOCKS.registerBlock("ruby_chest", RubyChestBlock::new,
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_RED).strength(2.5F).sound(SoundType.WOOD));

    // семейство из ruby_block: stairs, slab, wall. Модели и рецепты датагенятся
    private static final BlockBehaviour.Properties RUBY_PROPERTIES = BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED).strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops().sound(SoundType.METAL);

    public static final DeferredBlock<StairBlock> RUBY_STAIRS =
            Registration.BLOCKS.registerBlock("ruby_stairs",
                    p -> new StairBlock(RUBY_BLOCK.get().defaultBlockState(), p), RUBY_PROPERTIES);
    public static final DeferredBlock<SlabBlock> RUBY_SLAB =
            Registration.BLOCKS.registerBlock("ruby_slab", SlabBlock::new, RUBY_PROPERTIES);
    public static final DeferredBlock<WallBlock> RUBY_WALL =
            Registration.BLOCKS.registerBlock("ruby_wall", WallBlock::new, RUBY_PROPERTIES);

    private ModBlocks() {
    }
}
