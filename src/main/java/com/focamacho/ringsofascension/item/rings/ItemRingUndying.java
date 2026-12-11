package com.focamacho.ringsofascension.item.rings;

import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.item.ItemRingBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ItemRingUndying extends ItemRingBase {

    private final Supplier<Integer> cooldown;

    public ItemRingUndying(Properties properties, String tooltip, Supplier<Boolean> enabled, Supplier<Integer> cooldown, GlintRenderTypes glintType) {
        super(properties, tooltip, enabled, glintType);
        this.cooldown = cooldown;
    }

    public void setCooldown(Player player, ItemStack stack) {
        if (!isEnabled.get()) return;
        player.getCooldowns().addCooldown(stack, cooldown.get() * 20);
    }

}
