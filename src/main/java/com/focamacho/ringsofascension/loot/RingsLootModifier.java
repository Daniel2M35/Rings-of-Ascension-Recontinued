package com.focamacho.ringsofascension.loot;

import com.focamacho.ringsofascension.RingsOfAscension;
import com.focamacho.ringsofascension.item.ItemRingBase;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Optional;

public class RingsLootModifier extends LootModifier {

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> REGISTER =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, RingsOfAscension.MODID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<RingsLootModifier>> CODEC =
            REGISTER.register("rings_modifier", () ->
                    RecordCodecBuilder.mapCodec(inst -> LootModifier.codecStart(inst).and(
                            inst.group(
                                    Codec.list(Codec.STRING).fieldOf("loot_tables").forGetter(m -> m.lootTables),
                                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("ring").forGetter(m -> m.item)
                            )
                    ).apply(inst, RingsLootModifier::new))
            );

    public final List<String> lootTables;
    public final ItemRingBase item;

    public RingsLootModifier(Optional<Holder<LootItemCondition>> condition, int priority, List<String> lootTables, Item ring) {
        super(condition, priority);
        if (!(ring instanceof ItemRingBase)) {
            throw new IllegalArgumentException("Provided item is not a ring.");
        }

        this.lootTables = lootTables;
        this.item = (ItemRingBase) ring;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (item.isEnabled.get() && lootTables.contains(context.getQueriedLootTableId().toString())) {
            generatedLoot.add(new ItemStack(item));
        }

        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }

}
