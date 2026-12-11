package com.focamacho.ringsofascension.events;

import com.focamacho.ringsofascension.init.ModItems;
import com.focamacho.ringsofascension.utils.Utils;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;

public class ApplyPotionEvent {

    @SubscribeEvent
    public void onApplyPotion(MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        Holder<MobEffect> effect = event.getEffectInstance().getEffect();

        // Poison Resistance Ring
        if (effect.equals(MobEffects.POISON)) {
            if (Utils.isRingEquipped(ModItems.ringPoisonResistance.get(), player)) {
                event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            }
        } else if (effect.equals(MobEffects.SLOWNESS)) {
            // Slowness Resistance Ring
            if (Utils.isRingEquipped(ModItems.ringSlowResistance.get(), player)) {
                event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            }
        } else if (effect.equals(MobEffects.WITHER)) {
            // Wither Resistance Ring
            if (Utils.isRingEquipped(ModItems.ringWither.get(), player)) {
                event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            }
        }
    }

}