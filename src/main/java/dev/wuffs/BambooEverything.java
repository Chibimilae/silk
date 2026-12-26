package dev.wuffs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

// Updated to Minecraft 26.4.1 (December 2026): plain Fabric registration instead of Architectury.
public class BambooEverything implements ModInitializer {
    public static final String MOD_ID = "bambooeverything";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModContent.init();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id(MOD_ID), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.bambooeverything.creative_tab"))
                .icon(() -> new ItemStack(ModContent.BUNDLE))
                .displayItems((parameters, output) -> ModContent.ITEMS.forEach(output::accept))
                .build());
    }
}
