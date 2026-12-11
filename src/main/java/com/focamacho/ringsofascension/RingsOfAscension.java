package com.focamacho.ringsofascension;

import com.focamacho.ringsofascension.config.Config;
import com.focamacho.ringsofascension.events.ApplyPotionEvent;
import com.focamacho.ringsofascension.events.PlayerDeathEvent;
import com.focamacho.ringsofascension.events.RingTooltipEvent;
import com.focamacho.ringsofascension.init.ModItems;
import com.focamacho.ringsofascension.loot.RingsLootModifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(RingsOfAscension.MODID)
public class RingsOfAscension {

    public static final String MODID = "ringsofascension";
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB_REGISTRY =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = CREATIVE_MODE_TAB_REGISTRY
            .register("creative_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ringsofascension"))
                    .icon(() -> new ItemStack(ModItems.ringExperience.get()))
                    .displayItems((params, output) -> {
                        for (Item entry : ModItems.allRings) {
                            output.accept(entry);
                        }
                    })
                    .build());

    public RingsOfAscension(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);

        ModItems.init(modEventBus);
        RingsLootModifier.REGISTER.register(modEventBus);
        CREATIVE_MODE_TAB_REGISTRY.register(modEventBus);

        NeoForge.EVENT_BUS.register(new PlayerDeathEvent());
        NeoForge.EVENT_BUS.register(new ApplyPotionEvent());
        NeoForge.EVENT_BUS.register(new RingTooltipEvent());
    }

}
