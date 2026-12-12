package com.stal111.valhelsia_structures.core.init;

import com.google.common.collect.ImmutableList;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.valhelsia.valhelsia_core.ValhelsiaCore;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;

import java.util.List;
import java.util.function.Supplier;

/**
 * @author Valhelsia Team - stal111
 * @since 2023-08-19
 */
public class ModCreativeModeTabs {

    public static final RegistryHelper<CreativeModeTab> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(Registries.CREATIVE_MODE_TAB);

    public static final ImmutableList<Supplier<? extends ItemLike>> HIDDEN_ITEMS = ImmutableList.<Supplier<? extends ItemLike>>builder()
            //.add(ModBlocks.HIBISCUS)
            .add(ModBlocks.GIANT_FERN)
            .build();

    public static final RegistryEntry<CreativeModeTab, CreativeModeTab> MAIN = HELPER.register("main", ValhelsiaCore.INSTANCE.createCreativeTab(builder -> builder
            .icon(() -> new ItemStack(ModBlocks.BRAZIER.get()))
            .title(Component.translatable("itemGroup.valhelsia_structures"))
            .displayItems((parameters, output) -> {
                List<Item> hiddenItems = HIDDEN_ITEMS.stream().map(supplier -> supplier.get().asItem()).toList();

                ValhelsiaStructures.MOD.getRegistryManager().getItemHelper().getRegistryEntries().forEach(entry -> {
                    if (!hiddenItems.contains(entry.get())) {
                        output.accept(entry.get());
                    }
                });
            })
    ));
}
