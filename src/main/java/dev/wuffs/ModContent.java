package dev.wuffs;

import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModContent {
    public static final List<Item> ITEMS = new ArrayList<>();
    public static final List<Block> BLOCKS = new ArrayList<>();

    private static final ResourceKey<ContextIntProvider> BUNDLE_BURN_TIME = burnTime("cooking/time_bundle");
    private static final ResourceKey<ContextIntProvider> DRY_BAMBOO_BURN_TIME = burnTime("cooking/time_dry_bamboo");

    public static final Block BUNDLE = block("bamboo_bundle", Block::new, wood(1.0f, 2.0f));
    public static final Block DRY_BUNDLE = block("dry_bamboo_bundle", Block::new, wood(1.0f, 2.0f));
    static {
        item("bamboo_bundle", p -> new BlockItem(BUNDLE, p), new Item.Properties().useBlockDescriptionPrefix().cookingFuel(BUNDLE_BURN_TIME));
        item("dry_bamboo_bundle", p -> new BlockItem(DRY_BUNDLE, p), new Item.Properties().useBlockDescriptionPrefix().cookingFuel(BUNDLE_BURN_TIME));
        for (String prefix : new String[] {"", "dry_"}) {
            simple(prefix + "bamboo_door", p -> new Door(p), wood(3.0f, 3.0f).noOcclusion());
            simple(prefix + "bamboo_fence", FenceBlock::new, wood(2.0f, 3.0f));
            simple(prefix + "bamboo_fence_gate", p -> new FenceGateBlock(WoodType.BAMBOO, p), wood(2.0f, 3.0f));
            simple(prefix + "bamboo_ladder", Ladder::new, wood(0.4f, 0.4f).noOcclusion());
            simple(prefix + "bamboo_slab", SlabBlock::new, wood(1.0f, 2.0f));
            simple(prefix + "bamboo_stairs", p -> new Stairs(p), wood(1.0f, 2.0f));
            simple(prefix + "bamboo_trapdoor", p -> new TrapDoor(p), wood(3.0f, 3.0f).noOcclusion());

            Block torch = block(prefix + "bamboo_torch", Torch::new, torchProperties());
            Block wallTorch = block(prefix + "bamboo_wall_torch", WallTorch::new,
                    torchProperties().overrideLootTable(torch.getLootTable()).overrideDescription(torch.getDescriptionId()));
            item(prefix + "bamboo_torch", p -> new StandingAndWallBlockItem(torch, wallTorch, Direction.DOWN, p),
                    new Item.Properties().useBlockDescriptionPrefix());
        }
        item("dry_bamboo", Item::new, new Item.Properties().cookingFuel(DRY_BAMBOO_BURN_TIME));
    }

    static void init() {
        // Loading this class registers everything.
    }

    private static ResourceKey<ContextIntProvider> burnTime(String path) {
        return ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, BambooEverything.id(path));
    }

    private static Properties wood(float hardness, float resistance) {
        return Properties.of().strength(hardness, resistance).sound(BlockSoundSets.BAMBOO);
    }

    private static Properties torchProperties() {
        return Properties.of().noCollision().instabreak().lightLevel(state -> 14).sound(BlockSoundSets.BAMBOO).noOcclusion();
    }

    private static Block block(String name, Function<Properties, Block> factory, Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, BambooEverything.id(name));
        Block block = Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
        BLOCKS.add(block);
        return block;
    }

    private static void item(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, BambooEverything.id(name));
        Item item = factory.apply(properties.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }
        ITEMS.add(Registry.register(BuiltInRegistries.ITEM, key, item));
    }

    private static void simple(String name, Function<Properties, Block> factory, Properties properties) {
        Block block = block(name, factory, properties);
        item(name, p -> new BlockItem(block, p), new Item.Properties().useBlockDescriptionPrefix());
    }

    private static final class Door extends DoorBlock {
        Door(Properties properties) { super(BlockSetType.BAMBOO, properties); }
    }

    private static final class TrapDoor extends TrapDoorBlock {
        TrapDoor(Properties properties) { super(BlockSetType.BAMBOO, properties); }
    }

    private static final class Ladder extends LadderBlock {
        Ladder(Properties properties) { super(properties); }
    }

    private static final class Stairs extends StairBlock {
        Stairs(Properties properties) { super(BUNDLE.defaultBlockState(), properties); }
    }

    private static final class Torch extends TorchBlock {
        Torch(Properties properties) { super(ParticleTypes.FLAME, properties); }
    }

    private static final class WallTorch extends WallTorchBlock {
        WallTorch(Properties properties) { super(ParticleTypes.FLAME, properties); }
    }
}
