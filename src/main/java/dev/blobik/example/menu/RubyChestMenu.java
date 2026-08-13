package dev.blobik.example.menu;

import dev.blobik.example.registration.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

// на сервере контейнер из BlockEntity, на клиенте пустой SimpleContainer (слоты синхронизируются пакетами)
public class RubyChestMenu extends AbstractContainerMenu {
    private static final int CONTAINER_ROWS = 3;
    private static final int CONTAINER_COLS = 3;
    private final Container container;

    public RubyChestMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, new SimpleContainer(CONTAINER_ROWS * CONTAINER_COLS));
    }

    public RubyChestMenu(int containerId, Inventory playerInventory, Container container) {
        super(ModMenuTypes.RUBY_CHEST.get(), containerId);
        this.container = container;
        checkContainerSize(container, CONTAINER_ROWS * CONTAINER_COLS);
        container.startOpen(playerInventory.player);

        int startX = (176 - CONTAINER_COLS * 18) / 2;
        for (int row = 0; row < CONTAINER_ROWS; row++) {
            for (int col = 0; col < CONTAINER_COLS; col++) {
                this.addSlot(new Slot(container, row * CONTAINER_COLS + col,
                        startX + col * 18, 17 + row * 18));
            }
        }
        this.addPlayerSlots(playerInventory, 8, 84);
    }

    private void addPlayerSlots(Inventory playerInventory, int x, int y) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, x + col * 18, y + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, x + col * 18, y + 58));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack slotStack = slot.getItem();
            result = slotStack.copy();
            if (index < CONTAINER_ROWS * CONTAINER_COLS) {
                if (!this.moveItemStackTo(slotStack, CONTAINER_ROWS * CONTAINER_COLS, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(slotStack, 0, CONTAINER_ROWS * CONTAINER_COLS, false)) {
                return ItemStack.EMPTY;
            }
            if (slotStack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            if (slotStack.getCount() == result.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, slotStack);
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }
}
