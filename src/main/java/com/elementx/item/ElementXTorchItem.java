package com.elementx.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.InteractionResult;

public class ElementXTorchItem extends Item {
    private final boolean positive;

    public ElementXTorchItem(boolean positive) {
        super(new Item.Properties().stacksTo(64));
        this.positive = positive;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos placePos = context.getClickedPos().relative(context.getClickedFace());

        if (!level.isClientSide) {
            if (level.getBlockState(placePos).canBeReplaced()) {
                level.setBlock(placePos, Blocks.REDSTONE_TORCH.defaultBlockState(), 3);
            }

            int targetPower = positive ? 15 : 0;
            int radius = 6;

            for (BlockPos pos : BlockPos.betweenClosed(
                    placePos.offset(-radius, -radius, -radius),
                    placePos.offset(radius, radius, radius))) {
                BlockState state = level.getBlockState(pos);
                if (state.is(Blocks.REDSTONE_WIRE)) {
                    level.setBlock(pos, state.setValue(RedStoneWireBlock.POWER, targetPower), 3);
                }
            }
        }

        return InteractionResult.SUCCESS;
    }
}
