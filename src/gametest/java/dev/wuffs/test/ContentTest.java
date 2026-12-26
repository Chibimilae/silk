package dev.wuffs.test;

import dev.wuffs.BambooEverything;
import dev.wuffs.ModContent;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.ArrayList;
import java.util.List;

public class ContentTest {
    @GameTest
    public void contentLoads(GameTestHelper helper) {
        List<String> problems = new ArrayList<>();
        var server = helper.getLevel().getServer();
        long recipes = server.getRecipeManager().getRecipes().stream()
                .filter(r -> r.id().identifier().getNamespace().equals(BambooEverything.MOD_ID)).count();
        if (recipes != 19) problems.add("recipes loaded: " + recipes);
        for (Block block : ModContent.BLOCKS) {
            var table = block.getLootTable().orElse(null);
            if (table == null || server.reloadableRegistries().getLootTable(table) == LootTable.EMPTY) {
                problems.add("no drops: " + BuiltInRegistries.BLOCK.getKey(block));
            }
        }
        if (ModContent.ITEMS.size() != 19) problems.add("items: " + ModContent.ITEMS.size());
        long fuels = ModContent.ITEMS.stream().filter(i -> i.getDefaultInstance().has(DataComponents.COOKING_FUEL)).count();
        if (fuels != 3) problems.add("fuels: " + fuels);
        helper.assertTrue(problems.isEmpty(), String.join("; ", problems));
        helper.succeed();
    }
}
