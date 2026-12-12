package com.stal111.valhelsia_structures.core.init;

import com.stal111.valhelsia_structures.common.recipe.ToolCraftingRecipe;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;

/**
 * Recipes <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.init.ModRecipes
 *
 * @author Valhelsia Team
 * @since 2020-06-01
 */
public class ModRecipes {

    public static final RegistryHelper<RecipeSerializer<?>> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(Registries.RECIPE_SERIALIZER);

    public static final RegistryEntry<RecipeSerializer<?>, RecipeSerializer<ToolCraftingRecipe>> TOOL_CRAFTING_SERIALIZER = HELPER.register("tool_crafting", () -> ToolCraftingRecipe.SERIALIZER);

}
