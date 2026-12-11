package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

import java.util.List;
import java.util.function.Supplier;

public class ItemRingSteadfastSteps extends ItemRingBase {

    private static final Identifier STEP_HEIGHT_MODIFIER_ID =
            Identifier.fromNamespaceAndPath(RingsOfAscension.MODID, "ring_steadfast_steps");

    public ItemRingSteadfastSteps(Properties properties, String tooltip, Supplier<Boolean> enabled, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
    }

    @Override
    public CurioAttributeModifiers curioModifiers(ItemStack stack) {
        return CurioAttributeModifiers.builder()
                .addModifier(
                        Attributes.STEP_HEIGHT,
                        new AttributeModifier(STEP_HEIGHT_MODIFIER_ID, 0.4625, AttributeModifier.Operation.ADD_VALUE)
                )
                .build()
                .withTooltip(false);
    }

    @Override
    public List<Component> getAttributesTooltip(List<Component> tt) {
        tt.clear();
        return tt;
    }

}