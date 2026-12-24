package com.cristal.mod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(CristalMod.MOD_ID)
public final class CristalMod {
    public static final String MOD_ID = "cristal";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    private static final ResourceKey<EquipmentAsset> CRISTAL_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MOD_ID, "cristal"));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CRISTAL_TAB = TABS.register("items", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cristal.items"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> HELMET.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(HELMET.get()); output.accept(CHESTPLATE.get());
                        output.accept(LEGGINGS.get()); output.accept(BOOTS.get());
                        output.accept(SWORD.get()); output.accept(AXE.get());
                        output.accept(PICKAXE.get()); output.accept(SHOVEL.get());
                    }).build());

    public static final DeferredHolder<Item, Item> HELMET = ITEMS.registerSimpleItem("helmet", p -> p
            .durability(407).enchantable(15)
            .component(net.minecraft.core.component.DataComponents.EQUIPPABLE,
                    Equippable.builder(EquipmentSlot.HEAD).setAsset(CRISTAL_ASSET).build()));
    public static final DeferredHolder<Item, Item> CHESTPLATE = ITEMS.registerSimpleItem("chestplate", p -> p
            .durability(592).enchantable(15)
            .component(net.minecraft.core.component.DataComponents.EQUIPPABLE,
                    Equippable.builder(EquipmentSlot.CHEST).setAsset(CRISTAL_ASSET).build()));
    public static final DeferredHolder<Item, Item> LEGGINGS = ITEMS.registerSimpleItem("leggings", p -> p
            .durability(555).enchantable(15)
            .component(net.minecraft.core.component.DataComponents.EQUIPPABLE,
                    Equippable.builder(EquipmentSlot.LEGS).setAsset(CRISTAL_ASSET).build()));
    public static final DeferredHolder<Item, Item> BOOTS = ITEMS.registerSimpleItem("boots", p -> p
            .durability(481).enchantable(15)
            .component(net.minecraft.core.component.DataComponents.EQUIPPABLE,
                    Equippable.builder(EquipmentSlot.FEET).setAsset(CRISTAL_ASSET).build()));

    // These four are registered as distinct mod items and use the original custom models/textures.
    // Their recipes and appearance are included; mining/weapon stats can be added in a follow-up pass.
    public static final DeferredHolder<Item, Item> SWORD = ITEMS.registerSimpleItem("sword", p -> p.durability(2031).enchantable(15));
    public static final DeferredHolder<Item, Item> AXE = ITEMS.registerSimpleItem("axe", p -> p.durability(2031).enchantable(15));
    public static final DeferredHolder<Item, Item> PICKAXE = ITEMS.registerSimpleItem("pickaxe", p -> p.durability(2031).enchantable(15));
    public static final DeferredHolder<Item, Item> SHOVEL = ITEMS.registerSimpleItem("shovel", p -> p.durability(2031).enchantable(15));

    public CristalMod(IEventBus modBus) {
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}
