package com.stal111.valhelsia_structures.common.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Tool Crafting Recipe <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.common.recipe.ToolCraftingRecipe
 * <p>
 * A shapeless crafting recipe that uses one or more ingredients together with a tool.
 * If the tool is damageable, it loses one durability per craft and is returned.
 *
 * @author Valhelsia Team
 * @since 2020-06-01
 */
public class ToolCraftingRecipe extends NormalCraftingRecipe {

    private static final MapCodec<ToolCraftingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Recipe.CommonInfo.MAP_CODEC.forGetter(o -> o.commonInfo),
            CraftingRecipe.CraftingBookInfo.MAP_CODEC.forGetter(o -> o.bookInfo),
            Ingredient.CODEC.listOf(1, 8).fieldOf("ingredients").forGetter(recipe -> recipe.ingredients),
            Ingredient.CODEC.fieldOf("tool").forGetter(recipe -> recipe.tool),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
    ).apply(instance, ToolCraftingRecipe::new));

    private static final StreamCodec<RegistryFriendlyByteBuf, ToolCraftingRecipe> STREAM_CODEC = StreamCodec.composite(
            Recipe.CommonInfo.STREAM_CODEC,
            recipe -> recipe.commonInfo,
            CraftingRecipe.CraftingBookInfo.STREAM_CODEC,
            recipe -> recipe.bookInfo,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            recipe -> recipe.ingredients,
            Ingredient.CONTENTS_STREAM_CODEC,
            recipe -> recipe.tool,
            ItemStackTemplate.STREAM_CODEC,
            recipe -> recipe.result,
            ToolCraftingRecipe::new
    );

    public static final RecipeSerializer<ToolCraftingRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);

    private final List<Ingredient> ingredients;
    private final Ingredient tool;
    private final ItemStackTemplate result;

    public ToolCraftingRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo, List<Ingredient> ingredients, Ingredient tool, ItemStackTemplate result) {
        super(commonInfo, bookInfo);
        this.ingredients = List.copyOf(ingredients);
        this.tool = tool;
        this.result = result;
    }

    @Override
    public boolean matches(CraftingInput input, @NotNull Level level) {
        return input.ingredientCount() == this.ingredients.size() + 1 && this.findToolSlot(input) != -1;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull CraftingInput input) {
        return this.result.create();
    }

    @Override
    public @NotNull NonNullList<ItemStack> getRemainingItems(@NotNull CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        int toolSlot = this.findToolSlot(input);

        if (toolSlot != -1) {
            ItemStack toolCopy = input.getItem(toolSlot).copy();

            if (!toolCopy.isDamageableItem()) {
                remaining.set(toolSlot, toolCopy);
            } else {
                toolCopy.setDamageValue(toolCopy.getDamageValue() + 1);

                if (toolCopy.getDamageValue() < toolCopy.getMaxDamage()) {
                    remaining.set(toolSlot, toolCopy);
                }
            }
        }

        return remaining;
    }

    private int findToolSlot(CraftingInput input) {
        List<ItemStack> nonEmpty = new ArrayList<>(this.ingredients.size() + 1);
        List<Integer> slots = new ArrayList<>(this.ingredients.size() + 1);

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (!stack.isEmpty()) {
                nonEmpty.add(stack);
                slots.add(i);
            }
        }

        if (nonEmpty.size() != this.ingredients.size() + 1) {
            return -1;
        }

        for (int t = 0; t < nonEmpty.size(); t++) {
            if (this.tool.test(nonEmpty.get(t))) {
                List<ItemStack> candidateInputs = new ArrayList<>(this.ingredients.size());

                for (int j = 0; j < nonEmpty.size(); j++) {
                    if (j != t) {
                        candidateInputs.add(nonEmpty.get(j));
                    }
                }

                if (this.matchesIngredients(candidateInputs, new boolean[candidateInputs.size()], 0)) {
                    return slots.get(t);
                }
            }
        }

        return -1;
    }

    private boolean matchesIngredients(List<ItemStack> inputs, boolean[] used, int index) {
        if (index == this.ingredients.size()) {
            return true;
        }

        Ingredient ingredient = this.ingredients.get(index);
        for (int i = 0; i < inputs.size(); i++) {
            if (!used[i] && ingredient.test(inputs.get(i))) {
                used[i] = true;
                if (this.matchesIngredients(inputs, used, index + 1)) {
                    return true;
                }
                used[i] = false;
            }
        }

        return false;
    }

    @Override
    public @NotNull RecipeSerializer<? extends NormalCraftingRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    protected @NotNull PlacementInfo createPlacementInfo() {
        List<Ingredient> allIngredients = new ArrayList<>(this.ingredients.size() + 1);
        allIngredients.addAll(this.ingredients);
        allIngredients.add(this.tool);

        return PlacementInfo.create(allIngredients);
    }

    @Override
    public @NotNull List<RecipeDisplay> display() {
        List<SlotDisplay> ingredientDisplays = new ArrayList<>(this.ingredients.size() + 1);

        for (Ingredient ingredient : this.ingredients) {
            ingredientDisplays.add(ingredient.display());
        }
        ingredientDisplays.add(this.tool.display());

        return List.of(new ShapelessCraftingRecipeDisplay(
                ingredientDisplays,
                new SlotDisplay.ItemStackSlotDisplay(this.result),
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)
        ));
    }
}
