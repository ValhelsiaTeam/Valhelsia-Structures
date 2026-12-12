package com.stal111.valhelsia_structures.core.init;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.component.MapDecorations;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.item.ItemRegistryHelper;

/**
 * @author Valhelsia Team
 */
public class ModItems {

    public static final ItemRegistryHelper HELPER = ValhelsiaStructures.MOD.getRegistryManager().getItemHelper();

    public static final RegistryEntry<Item, StandingAndWallBlockItem> DOUSED_TORCH = HELPER.register("doused_torch", (properties) -> new StandingAndWallBlockItem(ModBlocks.UNLIT_TORCH.get(), ModBlocks.UNLIT_WALL_TORCH.get(), Direction.DOWN, properties), () -> new Item.Properties().overrideDescription(ModBlocks.UNLIT_TORCH.get().getDescriptionId()));
    public static final RegistryEntry<Item, StandingAndWallBlockItem> DOUSED_SOUL_TORCH = HELPER.register("doused_soul_torch", (properties) -> new StandingAndWallBlockItem(ModBlocks.UNLIT_SOUL_TORCH.get(), ModBlocks.UNLIT_SOUL_WALL_TORCH.get(), Direction.DOWN, properties), () -> new Item.Properties().overrideDescription(ModBlocks.UNLIT_SOUL_TORCH.get().getDescriptionId()));
    public static final RegistryEntry<Item, Item> SPAWNER_DUNGEON_MAP = HELPER.register("spawner_dungeon_map", MapItem::new, () -> new Item.Properties().component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY));
    public static final RegistryEntry<Item, Item> CASTLE_MAP = HELPER.register("castle_map", MapItem::new, () -> new Item.Properties().component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY));
}
