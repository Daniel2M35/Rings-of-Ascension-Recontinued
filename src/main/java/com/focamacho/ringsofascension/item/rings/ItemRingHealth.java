package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CurioAttributeModifiers;

import java.util.function.Supplier;

public class ItemRingHealth extends ItemRingBase {

    private static final Identifier HEALTH_MODIFIER_ID =
            Identifier.fromNamespaceAndPath(RingsOfAscension.MODID, "ring_health");
    private final Supplier<Integer> hearts;

    public ItemRingHealth(Properties properties, String tooltip, Supplier<Boolean> enabled, Supplier<Integer> hearts, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
        this.hearts = hearts;
    }

    @Override
    public void onUnequippedCurio(String identifier, LivingEntity livingEntity) {
        if (!livingEntity.level().isClientSide() && livingEntity.getHealth() > livingEntity.getMaxHealth()) {
            livingEntity.setHealth(livingEntity.getMaxHealth());
        }
    }

    @Override
    public CurioAttributeModifiers curioModifiers(ItemStack stack) {
        return CurioAttributeModifiers.builder()
                .addModifier(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(HEALTH_MODIFIER_ID, hearts.get() * 2.0, AttributeModifier.Operation.ADD_VALUE)
                )
                .build();
    }

}