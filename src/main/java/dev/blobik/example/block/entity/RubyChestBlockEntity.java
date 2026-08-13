package dev.blobik.example.block.entity;

import dev.blobik.example.menu.RubyChestMenu;
import dev.blobik.example.registration.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

// BaseContainerBlockEntity даёт сохранение в NBT, синхронизацию и открытие меню через MenuProvider
public class RubyChestBlockEntity extends BaseContainerBlockEntity {
    private final NonNullList<ItemStack> items = NonNullList.withSize(9, ItemStack.EMPTY);

    public RubyChestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.RUBY_CHEST.get(), pos, state);
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory playerInventory) {
        return new RubyChestMenu(containerId, playerInventory, this);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.blobik_example.ruby_chest");
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.blobik_example.ruby_chest");
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    public void setItems(NonNullList<ItemStack> items) {
        this.items.clear();
        this.items.addAll(items);
    }
}
