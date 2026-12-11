package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;

import java.util.function.Supplier;

public class ItemRingSponge extends ItemRingBase {

    private final FlowingFluid fluidType;

    public ItemRingSponge(Properties properties, String tooltip, Supplier<Boolean> enabled,
                          FlowingFluid fluidType, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
        this.fluidType = fluidType;
    }

    @Override
    public void tickCurio(String identifier, int index, LivingEntity livingEntity) {
        if (!isEnabled.get()) return;
        if (livingEntity.level().isClientSide() || livingEntity.isCrouching()) return;

        Level world = livingEntity.level();
        BlockPos entityPos = livingEntity.blockPosition();
        int range = 3;

        for (BlockPos pos : BlockPos.betweenClosed(
                entityPos.getX() - range, entityPos.getY() - range, entityPos.getZ() - range,
                entityPos.getX() + range, entityPos.getY() + range, entityPos.getZ() + range)) {
            BlockState state = world.getBlockState(pos);
            FluidState fluid = world.getFluidState(pos);

            if (fluid.is(fluidType)) {
                Block block = state.getBlock();
                if (block instanceof LiquidBlock) {
                    world.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                } else if (block instanceof BucketPickup bucketPickup && !bucketPickup.pickupBlock(null, world, pos, state).isEmpty()) {
                    continue;
                } else if (block instanceof LiquidBlockContainer) {
                    BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
                    Block.dropResources(state, world, pos, blockEntity);
                    world.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                }
            }
        }
    }

}
