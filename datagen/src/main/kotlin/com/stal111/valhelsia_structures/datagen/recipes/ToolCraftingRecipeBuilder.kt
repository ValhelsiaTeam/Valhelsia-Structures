package com.stal111.valhelsia_structures.datagen.recipes

import com.stal111.valhelsia_structures.common.recipe.ToolCraftingRecipe
import net.minecraft.advancements.triggers.Criterion
import net.minecraft.data.recipes.RecipeBuilder
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.data.recipes.RecipeOutput
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.ItemStackTemplate
import net.minecraft.world.item.crafting.Ingredient
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.level.ItemLike
import net.valhelsia.dataforge.recipe.RecipeSubProvider

/**
 * @author Valhelsia Team
 */
class ToolCraftingRecipeBuilder(
    private val category: RecipeCategory,
    private val result: ItemStackTemplate
) : RecipeBuilder {

    private val inputs = mutableListOf<Ingredient>()
    private var tool: Ingredient? = null
    private val advancementBuilder = RecipeUnlockAdvancementBuilder()
    private var group: String? = null

    constructor(category: RecipeCategory, result: ItemLike, count: Int = 1) : this(
        category,
        ItemStackTemplate(result.asItem(), count)
    )

    fun requires(item: ItemLike, count: Int = 1): ToolCraftingRecipeBuilder =
        requires(Ingredient.of(item), count)

    fun requires(ingredient: Ingredient, count: Int = 1): ToolCraftingRecipeBuilder = apply {
        repeat(count) {
            inputs += ingredient
        }
    }

    fun requires(vararg ingredients: Ingredient): ToolCraftingRecipeBuilder = apply {
        inputs += ingredients
    }

    fun tool(tool: Ingredient): ToolCraftingRecipeBuilder = apply {
        this.tool = tool
    }

    override fun unlockedBy(name: String, criterion: Criterion<*>): ToolCraftingRecipeBuilder = apply {
        advancementBuilder.unlockedBy(name, criterion)
    }

    override fun group(groupName: String?): ToolCraftingRecipeBuilder = apply {
        this.group = groupName
    }

    override fun defaultId(): ResourceKey<Recipe<*>> = RecipeBuilder.getDefaultRecipeId(result)

    override fun save(output: RecipeOutput, resourceKey: ResourceKey<Recipe<*>>) {
        val toolIngredient = requireNotNull(tool) { "No tool specified for ToolCraftingRecipe $resourceKey" }

        require(inputs.size in 1..8) {
            "ToolCraftingRecipe $resourceKey requires between 1 and 8 inputs, got ${inputs.size}"
        }

        val recipe = ToolCraftingRecipe(
            RecipeBuilder.createCraftingCommonInfo(true),
            RecipeBuilder.createCraftingBookInfo(category, group),
            inputs.toList(),
            toolIngredient,
            result
        )

        output.accept(resourceKey, recipe, advancementBuilder.build(output, resourceKey, category))
    }
}

inline fun RecipeSubProvider.toolCrafting(
    category: RecipeCategory,
    result: ItemLike,
    count: Int = 1,
    path: String? = null,
    block: (ToolCraftingRecipeBuilder) -> Unit
) {
    val builder = ToolCraftingRecipeBuilder(category, result, count).also(block)
    if (path != null) {
        this.add(builder, path)
    } else {
        this.add(builder)
    }
}
