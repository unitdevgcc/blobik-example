package dev.blobik.example.registration;

import dev.blobik.example.block.entity.RubyChestBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModBlockEntities {
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> RUBY_CHEST =
            Registration.BLOCK_ENTITIES.register("ruby_chest",
                    () -> BlockEntityType.Builder.of(RubyChestBlockEntity::new, ModBlocks.RUBY_CHEST.get())
                            .build(null));

    private ModBlockEntities() {
    }
}
