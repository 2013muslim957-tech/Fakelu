package com.elementx.item;

import com.elementx.ElementXMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ElementXItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ElementXMod.MOD_ID);

    public static final RegistryObject<Item> SUPER_TORCH =
            ITEMS.register("super_torch", () -> new ElementXTorchItem(true));
    public static final RegistryObject<Item> NEGATIVE_TORCH =
            ITEMS.register("negative_torch", () -> new ElementXTorchItem(false));

    public static final RegistryObject<Item> TNT_X2 =
            ITEMS.register("tnt_x2", () -> new ElementXExplosiveItem(8.0F));
    public static final RegistryObject<Item> TNT_X4 =
            ITEMS.register("tnt_x4", () -> new ElementXExplosiveItem(16.0F));
    public static final RegistryObject<Item> TNT_X8 =
            ITEMS.register("tnt_x8", () -> new ElementXExplosiveItem(32.0F));
    public static final RegistryObject<Item> TNT_X16 =
            ITEMS.register("tnt_x16", () -> new ElementXExplosiveItem(64.0F));

    private ElementXItems() {}
}
