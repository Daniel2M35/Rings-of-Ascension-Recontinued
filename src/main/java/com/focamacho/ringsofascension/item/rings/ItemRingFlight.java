package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForgeMod;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

import java.util.function.Supplier;

public class ItemRingFlight extends ItemRingBase {

    private static final Identifier FLIGHT_MODIFIER_ID =
            Identifier.fromNamespaceAndPath(RingsOfAscension.MODID, "ring_flight");

    public ItemRingFlight(Properties properties, String tooltip, Supplier<Boolean> enabled, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
    }

    @Override
    public CurioAttributeModifiers curioModifiers(ItemStack stack) {
        return CurioAttributeModifiers.builder()
                .addModifier(
                        NeoForgeMod.CREATIVE_FLIGHT,
                        new AttributeModifier(FLIGHT_MODIFIER_ID, 1.0, AttributeModifier.Operation.ADD_VALUE)
                )
                .build()
                .withTooltip(false);
    }

    @Override
    public void onUnequippedCurio(String identifier, LivingEntity livingEntity) {
        if (!isEnabled.get()) return;
        if (livingEntity instanceof Player player && !player.isCreative() && !player.isSpectator()) {
            if (!player.mayFly() && player.getAbilities().flying) {
                player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }
        }
    }

}