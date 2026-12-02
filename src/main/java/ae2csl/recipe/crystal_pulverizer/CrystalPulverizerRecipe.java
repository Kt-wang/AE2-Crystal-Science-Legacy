/*
 * AE2 Crystal Science - Crystal Pulverizer Recipe
 * Ported from 1.21.1: common/recipe/crystal_pulverizer/CrystalPulverizerRecipe.java
 */
package ae2csl.recipe.crystal_pulverizer;

import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nullable;

public class CrystalPulverizerRecipe {

    private final Ingredient input;
    private final ItemStack result;
    private final int energyCost;
    private final int processTime;
    /** 加载时按配方文件名分配的稳定 ID（产物相同的配方也各不相同） */
    @Nullable
    private ResourceLocation recipeId;

    public CrystalPulverizerRecipe(Ingredient input, ItemStack result, int energyCost, int processTime) {
        this.input = input;
        this.result = result;
        this.energyCost = energyCost;
        this.processTime = processTime;
    }

    @Nullable
    public ResourceLocation getRecipeId() { return recipeId; }

    public void setRecipeId(@Nullable ResourceLocation recipeId) { this.recipeId = recipeId; }

    public Ingredient getInput() { return input; }
    public ItemStack getResult() { return result.copy(); }
    public int getEnergyCost() { return energyCost; }
    public int getProcessTime() { return processTime; }

    public boolean matches(ItemStack stack) {
        return !stack.isEmpty() && input.apply(stack);
    }

    @Nullable
    public ItemStack assemble(ItemStack input) {
        if (!matches(input)) return null;
        return result.copy();
    }
}
