package com.enderdevelopment.drillmod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class DrillItem extends Item {
    private final float speed;

    public DrillItem(Properties properties, float speed) {
        super(properties);
        this.speed = speed;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return speed * 10.0f;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (player == null || level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        BlockPos center = context.getClickedPos();
        Direction face = context.getClickedFace();
        int damage = 0;
        for (int first = -1; first <= 1; first++) {
            for (int second = -1; second <= 1; second++) {
                BlockPos target = offsetOnPlane(center, face, first, second);
                BlockState state = level.getBlockState(target);
                if (!state.isAir() && state.getDestroySpeed(level, target) >= 0.0f && level.destroyBlock(target, true, player)) {
                    damage++;
                }
            }
        }
        if (damage > 0) {
            context.getItemInHand().hurtAndBreak(damage, player, context.getHand());
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private static BlockPos offsetOnPlane(BlockPos center, Direction face, int first, int second) {
        return switch (face.getAxis()) {
            case X -> center.offset(0, first, second);
            case Y -> center.offset(first, 0, second);
            case Z -> center.offset(first, second, 0);
        };
    }
}
