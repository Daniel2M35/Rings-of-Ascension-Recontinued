package com.focamacho.ringsofascension.item;

import com.focamacho.ringsofascension.client.GlintRenderTypes;
import com.focamacho.ringsofascension.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import top.theillusivec4.curios.api.CurioAttributeModifiers;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.common.DropRule;
import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public abstract class ItemRingBase extends Item implements ICurioItem {

    protected String tooltip;
    public final Supplier<Boolean> isEnabled;
    public final GlintRenderTypes glintType;

    public ItemRingBase(Properties properties, String tooltip, Supplier<Boolean> enabled, GlintRenderTypes glintType) {
        super(properties.stacksTo(1));
        this.tooltip = tooltip;
        this.isEnabled = enabled;
        this.glintType = glintType;
        ModItems.allRings.add(this);
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withStyle(ChatFormatting.LIGHT_PURPLE);
    }

    public void tickCurio(String identifier, int index, LivingEntity livingEntity) {
    }

    public CurioAttributeModifiers curioModifiers(ItemStack stack) {
        return CurioAttributeModifiers.EMPTY;
    }

    @Override
    public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    @Override
    public boolean isPrimaryItemFor(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    public void onEquippedCurio(String identifier, LivingEntity livingEntity) {
    }

    public void onUnequippedCurio(String identifier, LivingEntity livingEntity) {
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if (!slotContext.cosmetic()) {
            tickCurio(slotContext.identifier(), slotContext.index(), slotContext.entity());
        }
    }

    @Override
    public ICurio.@NonNull SoundInfo getEquipSound(SlotContext slotContext, ItemStack stack) {
        return new ICurio.SoundInfo(SoundEvents.ARMOR_EQUIP_GOLD.value(), 1.0f, 1.0f);
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        if (!slotContext.cosmetic()) {
            onEquippedCurio(slotContext.identifier(), slotContext.entity());
        }
    }

    @NonNull
    @Override
    public DropRule getDropRule(SlotContext slotContext, DamageSource source, boolean recentlyHit, ItemStack stack) {
        return DropRule.DEFAULT;
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        if (!slotContext.cosmetic()) {
            onUnequippedCurio(slotContext.identifier(), slotContext.entity());
        }
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return !slotContext.cosmetic();
    }

    @Override
    public CurioAttributeModifiers getDefaultCurioAttributeModifiers(ItemStack stack) {
        if (!isEnabled.get()) {
            return CurioAttributeModifiers.EMPTY;
        }
        return curioModifiers(stack);
    }

    @Override
    public List<Component> getSlotsTooltip(List<Component> tooltips, Item.TooltipContext context, ItemStack stack) {
        List<Component> modified = ICurioItem.super.getSlotsTooltip(tooltips, context, stack);
        return replaceTooltips(modified);
    }

    @Override
    public List<Component> getAttributesTooltip(List<Component> tooltips, Item.TooltipContext context, ItemStack stack) {
        List<Component> modified = ICurioItem.super.getAttributesTooltip(tooltips, context, stack);
        return this.getAttributesTooltip(replaceTooltips(modified));
    }

    public List<Component> getAttributesTooltip(List<Component> tt) {
        return tt;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    public void appendRingTooltip(List<Component> tooltipLines) {
        if (this.tooltip == null) return;

        tooltipLines.add(Component.empty());
        tooltipLines.add(Component.translatable("tooltip.ringsofascension.worn").withStyle(ChatFormatting.GRAY));
        tooltipLines.add(Component.translatable(this.tooltip).withStyle(ChatFormatting.BLUE));
    }

    private static List<Component> replaceTooltips(List<Component> tooltips) {
        List<Component> result = new ArrayList<>(tooltips.size());
        for (Component tooltip : tooltips) {
            result.add(changeColors(tooltip, TextColor.fromLegacyFormat(ChatFormatting.GOLD), TextColor.fromLegacyFormat(ChatFormatting.GRAY)));
        }
        return result;
    }

    private static Component changeColors(Component component, TextColor from, TextColor to) {
        MutableComponent mutable = component.copy();

        if (Objects.equals(mutable.getStyle().getColor(), from)) {
            mutable.setStyle(mutable.getStyle().withColor(to));
        }

        mutable.getSiblings().replaceAll(sibling -> changeColors(sibling, from, to));

        return mutable;
    }

}
