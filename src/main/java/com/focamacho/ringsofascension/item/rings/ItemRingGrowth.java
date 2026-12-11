package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ItemRingGrowth extends ItemRingBase {

    public ItemRingGrowth(Properties properties, String tooltip, Supplier<Boolean> enabled, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
    }

    @Override
    public void tickCurio(String identifier, int index, LivingEntity livingEntity) {
        if (!isEnabled.get()) return;
        if (!(livingEntity instanceof Player player) || livingEntity.level().isClientSide()) return;
        if (livingEntity.tickCount % 200 != 0) return;

        BlockPos entityPos = livingEntity.blockPosition();
        int range = 5;
        int limit = 0;

        List<BlockPos> blocks = new ArrayList<>();

        for (BlockPos pos : BlockPos.betweenClosed(
                entityPos.getX() - range, entityPos.getY() - range, entityPos.getZ() - range,
                entityPos.getX() + range, entityPos.getY() + range, entityPos.getZ() + range)) {
            Block block = livingEntity.level().getBlockState(pos).getBlock();
            if (block instanceof CropBlock || block instanceof StemBlock || block instanceof KelpBlock || block instanceof SeagrassBlock) {
                blocks.add(pos.immutable());
            }
        }

        if (!blocks.isEmpty()) {
            RandomSource random = livingEntity.level().getRandom();

            while (!blocks.isEmpty() && limit < 3) {
                BlockPos pos = blocks.remove(random.nextInt(blocks.size()));
                BlockState state = livingEntity.level().getBlockState(pos);

                if (BoneMealItem.applyBonemeal(new ItemStack(Items.BONE_MEAL), livingEntity.level(), pos, player)) {
                    if (state != livingEntity.level().getBlockState(pos)) {
                        limit++;
                        livingEntity.level().levelEvent(1505, pos, 15);
                    }
                }
            }
        }
    }

}
