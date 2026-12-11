package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

import java.util.function.Supplier;

public class ItemRingKnockbackResistance extends ItemRingBase {

    private static final Identifier KNOCKBACK_RESISTANCE_MODIFIER_ID =
            Identifier.fromNamespaceAndPath(RingsOfAscension.MODID, "ring_knockback_resistance");

    public ItemRingKnockbackResistance(Properties properties, String tooltip, Supplier<Boolean> enabled, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
    }

    @Override
    public CurioAttributeModifiers curioModifiers(ItemStack stack) {
        return CurioAttributeModifiers.builder()
                .addModifier(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(KNOCKBACK_RESISTANCE_MODIFIER_ID, 1.0, AttributeModifier.Operation.ADD_VALUE)
                )
                .build();
    }

}
