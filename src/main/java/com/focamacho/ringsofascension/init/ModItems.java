package com.focamacho.ringsofascension.init;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.config.Config;
import com.focamacho.ringsofascension.item.ItemRingBase;
import com.focamacho.ringsofascension.item.rings.*;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ModItems {

    public static final List<ItemRingBase> allRings = new ArrayList<>();

    private static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(RingsOfAscension.MODID);

    public static final DeferredItem<ItemRingBase> ringFireResistance = register("ring_fire_resistance",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.fire_resistance",
                    () -> Config.configRingFireResistance.get(), MobEffects.FIRE_RESISTANCE,
                    () -> Config.configRingAmplifierFireResistance.get(), GlintRenderTypes.ORANGE));

    public static final DeferredItem<ItemRingBase> ringInvisibility = register("ring_invisibility",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.invisibility",
                    () -> Config.configRingInvisibility.get(), MobEffects.INVISIBILITY,
                    () -> Config.configRingAmplifierInvisibility.get(), GlintRenderTypes.PURPLE));

    public static final DeferredItem<ItemRingBase> ringRegeneration = register("ring_regeneration",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.regeneration",
                    () -> Config.configRingRegeneration.get(), MobEffects.REGENERATION,
                    () -> Config.configRingAmplifierRegeneration.get(), GlintRenderTypes.RED));

    public static final DeferredItem<ItemRingBase> ringSlowFalling = register("ring_slow_falling",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.slow_falling",
                    () -> Config.configRingSlowFalling.get(), MobEffects.SLOW_FALLING,
                    () -> Config.configRingAmplifierSlowFalling.get(), GlintRenderTypes.WHITE));

    public static final DeferredItem<ItemRingBase> ringStrength = register("ring_strength",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.strength",
                    () -> Config.configRingStrength.get(), MobEffects.STRENGTH,
                    () -> Config.configRingAmplifierStrength.get(), GlintRenderTypes.RED));

    public static final DeferredItem<ItemRingBase> ringWaterBreathing = register("ring_water_breathing",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.water_breathing",
                    () -> Config.configRingWaterBreathing.get(), MobEffects.WATER_BREATHING,
                    () -> Config.configRingAmplifierWaterBreathing.get(), GlintRenderTypes.BLUE));

    public static final DeferredItem<ItemRingBase> ringSpeed = register("ring_speed",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.speed",
                    () -> Config.configRingSpeed.get(), MobEffects.SPEED,
                    () -> Config.configRingAmplifierSpeed.get(), GlintRenderTypes.LIGHT_BLUE));

    public static final DeferredItem<ItemRingBase> ringNightVision = register("ring_night_vision",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.night_vision",
                    () -> Config.configRingNightVision.get(), MobEffects.NIGHT_VISION,
                    () -> Config.configRingAmplifierNightVision.get(), GlintRenderTypes.LIGHT_GRAY));

    public static final DeferredItem<ItemRingBase> ringJumpBoost = register("ring_jump_boost",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.jump_boost",
                    () -> Config.configRingJumpBoost.get(), MobEffects.JUMP_BOOST,
                    () -> Config.configRingAmplifierJumpBoost.get(), GlintRenderTypes.LIME));

    public static final DeferredItem<ItemRingBase> ringMining = register("ring_mining",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.mining",
                    () -> Config.configRingMining.get(), MobEffects.HASTE,
                    () -> Config.configRingAmplifierMining.get(), GlintRenderTypes.YELLOW));

    public static final DeferredItem<ItemRingBase> ringLuck = register("ring_luck",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.luck",
                    () -> Config.configRingLuck.get(), MobEffects.LUCK,
                    () -> Config.configRingAmplifierLuck.get(), GlintRenderTypes.GREEN));

    public static final DeferredItem<ItemRingBase> ringDolphin = register("ring_dolphin",
            props -> new ItemRingEffect(props, "tooltip.ringsofascension.dolphin",
                    () -> Config.configRingDolphin.get(), MobEffects.DOLPHINS_GRACE,
                    () -> Config.configRingAmplifierDolphin.get(), GlintRenderTypes.LIGHT_GRAY));

    public static final DeferredItem<ItemRingBase> ringMagnetism = register("ring_magnetism",
            props -> new ItemRingMagnet(props, "tooltip.ringsofascension.magnetism",
                    () -> Config.configRingMagnetism.get(), GlintRenderTypes.LIGHT_GRAY));

    public static final DeferredItem<ItemRingBase> ringFlight = register("ring_flight",
            props -> new ItemRingFlight(props, "tooltip.ringsofascension.flight",
                    () -> Config.configRingFlight.get(), GlintRenderTypes.LIGHT_BLUE));

    public static final DeferredItem<ItemRingBase> ringPoisonResistance = register("ring_poison_resistance",
            props -> new ItemRingPoisonResistance(props, "tooltip.ringsofascension.poison_resistance",
                    () -> Config.configRingPoisonResistance.get(), GlintRenderTypes.GREEN));

    public static final DeferredItem<ItemRingBase> ringHungerless = register("ring_hungerless",
            props -> new ItemRingHungerless(props, "tooltip.ringsofascension.hungerless",
                    () -> Config.configRingHungerless.get(), GlintRenderTypes.BROWN));

    public static final DeferredItem<ItemRingBase> ringGrowth = register("ring_growth",
            props -> new ItemRingGrowth(props, "tooltip.ringsofascension.growth",
                    () -> Config.configRingGrowth.get(), GlintRenderTypes.GREEN));

    public static final DeferredItem<ItemRingBase> ringKnockbackResistance = register("ring_knockback_resistance",
            props -> new ItemRingKnockbackResistance(props, null,
                    () -> Config.configRingKnockbackResistance.get(), GlintRenderTypes.GRAY));

    public static final DeferredItem<ItemRingBase> ringHealth = register("ring_health",
            props -> new ItemRingHealth(props, null, () -> Config.configRingHealth.get(),
                    () -> Config.configRingHealthHearts.get(), GlintRenderTypes.RED));

    public static final DeferredItem<ItemRingBase> ringSponge = register("ring_sponge",
            props -> new ItemRingSponge(props, "tooltip.ringsofascension.sponge",
                    () -> Config.configRingSponge.get(), Fluids.WATER, GlintRenderTypes.YELLOW));

    public static final DeferredItem<ItemRingBase> ringLavaSponge = register("ring_lava_sponge",
            props -> new ItemRingSponge(props, "tooltip.ringsofascension.lava_sponge",
                    () -> Config.configRingSponge.get(), Fluids.LAVA, GlintRenderTypes.ORANGE));

    public static final DeferredItem<ItemRingBase> ringExperience = register("ring_experience",
            props -> new ItemRingExperience(props, "tooltip.ringsofascension.experience",
                    () -> Config.configRingExperience.get(), GlintRenderTypes.LIME));

    public static final DeferredItem<ItemRingBase> ringWaterWalking = register("ring_water_walking",
            props -> new ItemRingWaterWalking(props, "tooltip.ringsofascension.water_walking",
                    () -> Config.configRingWaterWalking.get(), GlintRenderTypes.LIGHT_BLUE));

    public static final DeferredItem<ItemRingBase> ringWither = register("ring_wither",
            props -> new ItemRingWither(props, "tooltip.ringsofascension.wither",
                    () -> Config.configRingWither.get(), GlintRenderTypes.BLACK));

    public static final DeferredItem<ItemRingBase> ringUndying = register("ring_undying",
            props -> new ItemRingUndying(props, "tooltip.ringsofascension.undying",
                    () -> Config.configRingUndying.get(), () -> Config.configRingUndyingCooldown.get(), GlintRenderTypes.ORANGE));

    public static final DeferredItem<ItemRingBase> ringSlowResistance = register("ring_slow_resistance",
            props -> new ItemRingSlowResistance(props, "tooltip.ringsofascension.slow_resistance",
                    () -> Config.configRingSlowResistance.get(), GlintRenderTypes.GRAY));

    public static final DeferredItem<ItemRingBase> ringSteadfastSteps = register("ring_steadfast_steps",
            props -> new ItemRingSteadfastSteps(props, "tooltip.ringsofascension.steadfast_steps",
                    () -> Config.configRingSteadfastSteps.get(), GlintRenderTypes.BROWN));

    public static void init(IEventBus bus) {
        REGISTER.register(bus);
    }

    private static DeferredItem<ItemRingBase> register(String name, Function<Item.Properties, ItemRingBase> factory) {
        return REGISTER.registerItem(name, factory, () -> new Item.Properties().stacksTo(1));
    }

}
