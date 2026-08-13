package dev.blobik.example.item;

import dev.blobik.example.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

// телепорт туда-обратно между тестовым измерением и overworld
public class TeleportItem extends Item {
    public TeleportItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            return InteractionResultHolder.sidedSuccess(stack, true);
        }
        if (player instanceof ServerPlayer serverPlayer) {
            ResourceKey<Level> targetKey = serverPlayer.level().dimension() == ModDimensions.TEST_LEVEL
                    ? Level.OVERWORLD
                    : ModDimensions.TEST_LEVEL;
            ServerLevel targetLevel = serverPlayer.level().getServer().getLevel(targetKey);
            if (targetLevel != null) {
                BlockPos spawn = targetLevel.getSharedSpawnPos();
                Vec3 pos = spawn.getCenter().add(0, 1, 0);
                serverPlayer.teleportTo(targetLevel, pos.x, pos.y, pos.z,
                        serverPlayer.getYRot(), serverPlayer.getXRot());
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, false);
    }
}
