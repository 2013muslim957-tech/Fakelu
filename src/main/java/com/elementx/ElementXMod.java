package com.elementx;

import com.elementx.item.ElementXItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ElementXMod.MOD_ID)
public class ElementXMod {
    public static final String MOD_ID = "elementx";

    public ElementXMod() {
        ElementXItems.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}
