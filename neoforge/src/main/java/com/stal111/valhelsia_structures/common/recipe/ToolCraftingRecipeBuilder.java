package com.stal111.valhelsia_structures.common.recipe;

import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * @author Valhelsia Team
 * @since 2021-01-28
 */
public class ToolCraftingRecipeBuilder implements RecipeBuilder {

    private final RecipeCategory category;
    private final List<Ingredient> inputs;
    private final Ingredient tool;
    private final ItemStackTemplate result;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();

    private @Nullable String group;

    public ToolCraftingRecipeBuilder(RecipeCategory category, Ingredient input, Ingredient tool, ItemStackTemplate result) {
        this(category, List.of(input), tool, result);
    }

    public ToolCraftingRecipeBuilder(RecipeCategory category, List<Ingredient> inputs, Ingredient tool, ItemStackTemplate result) {
        if (inputs.isEmpty() || inputs.size() > 8) {
            throw new IllegalArgumentException("ToolCraftingRecipe requires between 1 and 8 inputs, got " + inputs.size());
        }
        this.category = category;
        this.inputs = List.copyOf(inputs);
        this.tool = tool;
        this.result = result;
    }

    @Override
    public @NotNull RecipeBuilder unlockedBy(@NotNull String name, @NotNull Criterion<?> criterion) {
        this.advancementBuilder.unlockedBy(name, criterion);

        return this;
    }

    @Override
    public @NotNull RecipeBuilder group(@Nullable String groupName) {
        this.group = groupName;
        return this;
    }

    @Override
    public @NotNull ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.result);
    }

    @Override
    public void save(RecipeOutput output, @NotNull ResourceKey<Recipe<?>> resourceKey) {
        ToolCraftingRecipe recipe = new ToolCraftingRecipe(
                RecipeBuilder.createCraftingCommonInfo(true),
                RecipeBuilder.createCraftingBookInfo(this.category, this.group),
                this.inputs,
                this.tool,
                this.result
        );

        output.accept(resourceKey, recipe, this.advancementBuilder.build(output, resourceKey, this.category));
    }
}
