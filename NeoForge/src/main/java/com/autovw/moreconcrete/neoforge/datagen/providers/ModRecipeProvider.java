package com.autovw.moreconcrete.neoforge.datagen.providers;

import com.autovw.moreconcrete.neoforge.core.ModBlocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.Set;

/**
 * @author Autovw
 */
public class ModRecipeProvider extends RecipeProvider
{
    private final HolderGetter<Item> items;

    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput)
    {
        super(recipeOutput, advancementOutput);
        this.items = recipeOutput.lookup(Registries.ITEM);
    }

    @Override
    protected void buildRecipes()
    {
        // Walls
        concreteWall(output, ModBlocks.WHITE_CONCRETE_WALL.get(), Blocks.CONCRETE.white());
        concreteWall(output, ModBlocks.ORANGE_CONCRETE_WALL.get(), Blocks.CONCRETE.orange());
        concreteWall(output, ModBlocks.MAGENTA_CONCRETE_WALL.get(), Blocks.CONCRETE.magenta());
        concreteWall(output, ModBlocks.LIGHT_BLUE_CONCRETE_WALL.get(), Blocks.CONCRETE.lightBlue());
        concreteWall(output, ModBlocks.YELLOW_CONCRETE_WALL.get(), Blocks.CONCRETE.yellow());
        concreteWall(output, ModBlocks.LIME_CONCRETE_WALL.get(), Blocks.CONCRETE.lime());
        concreteWall(output, ModBlocks.PINK_CONCRETE_WALL.get(), Blocks.CONCRETE.pink());
        concreteWall(output, ModBlocks.GRAY_CONCRETE_WALL.get(), Blocks.CONCRETE.gray());
        concreteWall(output, ModBlocks.LIGHT_GRAY_CONCRETE_WALL.get(), Blocks.CONCRETE.lightGray());
        concreteWall(output, ModBlocks.CYAN_CONCRETE_WALL.get(), Blocks.CONCRETE.cyan());
        concreteWall(output, ModBlocks.PURPLE_CONCRETE_WALL.get(), Blocks.CONCRETE.purple());
        concreteWall(output, ModBlocks.BLUE_CONCRETE_WALL.get(), Blocks.CONCRETE.blue());
        concreteWall(output, ModBlocks.BROWN_CONCRETE_WALL.get(), Blocks.CONCRETE.brown());
        concreteWall(output, ModBlocks.GREEN_CONCRETE_WALL.get(), Blocks.CONCRETE.green());
        concreteWall(output, ModBlocks.RED_CONCRETE_WALL.get(), Blocks.CONCRETE.red());
        concreteWall(output, ModBlocks.BLACK_CONCRETE_WALL.get(), Blocks.CONCRETE.black());

        stonecutting(output, ModBlocks.WHITE_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.white()), 1, Blocks.CONCRETE.white());
        stonecutting(output, ModBlocks.ORANGE_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.orange()), 1, Blocks.CONCRETE.orange());
        stonecutting(output, ModBlocks.MAGENTA_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.magenta()), 1, Blocks.CONCRETE.magenta());
        stonecutting(output, ModBlocks.LIGHT_BLUE_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.lightBlue()), 1, Blocks.CONCRETE.lightBlue());
        stonecutting(output, ModBlocks.YELLOW_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.yellow()), 1, Blocks.CONCRETE.yellow());
        stonecutting(output, ModBlocks.LIME_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.lime()), 1, Blocks.CONCRETE.lime());
        stonecutting(output, ModBlocks.PINK_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.pink()), 1, Blocks.CONCRETE.pink());
        stonecutting(output, ModBlocks.GRAY_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.gray()), 1, Blocks.CONCRETE.gray());
        stonecutting(output, ModBlocks.LIGHT_GRAY_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.lightGray()), 1, Blocks.CONCRETE.lightGray());
        stonecutting(output, ModBlocks.CYAN_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.cyan()), 1, Blocks.CONCRETE.cyan());
        stonecutting(output, ModBlocks.PURPLE_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.purple()), 1, Blocks.CONCRETE.purple());
        stonecutting(output, ModBlocks.BLUE_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.blue()), 1, Blocks.CONCRETE.blue());
        stonecutting(output, ModBlocks.BROWN_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.brown()), 1, Blocks.CONCRETE.brown());
        stonecutting(output, ModBlocks.GREEN_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.green()), 1, Blocks.CONCRETE.green());
        stonecutting(output, ModBlocks.RED_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.red()), 1, Blocks.CONCRETE.red());
        stonecutting(output, ModBlocks.BLACK_CONCRETE_WALL.get(), Ingredient.of(Blocks.CONCRETE.black()), 1, Blocks.CONCRETE.black());


        // Levers
        concreteLever(output, ModBlocks.WHITE_CONCRETE_LEVER.get(), Blocks.CONCRETE.white());
        concreteLever(output, ModBlocks.ORANGE_CONCRETE_LEVER.get(), Blocks.CONCRETE.orange());
        concreteLever(output, ModBlocks.MAGENTA_CONCRETE_LEVER.get(), Blocks.CONCRETE.magenta());
        concreteLever(output, ModBlocks.LIGHT_BLUE_CONCRETE_LEVER.get(), Blocks.CONCRETE.lightBlue());
        concreteLever(output, ModBlocks.YELLOW_CONCRETE_LEVER.get(), Blocks.CONCRETE.yellow());
        concreteLever(output, ModBlocks.LIME_CONCRETE_LEVER.get(), Blocks.CONCRETE.lime());
        concreteLever(output, ModBlocks.PINK_CONCRETE_LEVER.get(), Blocks.CONCRETE.pink());
        concreteLever(output, ModBlocks.GRAY_CONCRETE_LEVER.get(), Blocks.CONCRETE.gray());
        concreteLever(output, ModBlocks.LIGHT_GRAY_CONCRETE_LEVER.get(), Blocks.CONCRETE.lightGray());
        concreteLever(output, ModBlocks.CYAN_CONCRETE_LEVER.get(), Blocks.CONCRETE.cyan());
        concreteLever(output, ModBlocks.PURPLE_CONCRETE_LEVER.get(), Blocks.CONCRETE.purple());
        concreteLever(output, ModBlocks.BLUE_CONCRETE_LEVER.get(), Blocks.CONCRETE.blue());
        concreteLever(output, ModBlocks.BROWN_CONCRETE_LEVER.get(), Blocks.CONCRETE.brown());
        concreteLever(output, ModBlocks.GREEN_CONCRETE_LEVER.get(), Blocks.CONCRETE.green());
        concreteLever(output, ModBlocks.RED_CONCRETE_LEVER.get(), Blocks.CONCRETE.red());
        concreteLever(output, ModBlocks.BLACK_CONCRETE_LEVER.get(), Blocks.CONCRETE.black());


        // Pressure Plates
        concretePressurePlate(output, ModBlocks.WHITE_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.white());
        concretePressurePlate(output, ModBlocks.ORANGE_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.orange());
        concretePressurePlate(output, ModBlocks.MAGENTA_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.magenta());
        concretePressurePlate(output, ModBlocks.LIGHT_BLUE_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.lightBlue());
        concretePressurePlate(output, ModBlocks.YELLOW_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.yellow());
        concretePressurePlate(output, ModBlocks.LIME_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.lime());
        concretePressurePlate(output, ModBlocks.PINK_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.pink());
        concretePressurePlate(output, ModBlocks.GRAY_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.gray());
        concretePressurePlate(output, ModBlocks.LIGHT_GRAY_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.lightGray());
        concretePressurePlate(output, ModBlocks.CYAN_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.cyan());
        concretePressurePlate(output, ModBlocks.PURPLE_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.purple());
        concretePressurePlate(output, ModBlocks.BLUE_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.blue());
        concretePressurePlate(output, ModBlocks.BROWN_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.brown());
        concretePressurePlate(output, ModBlocks.GREEN_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.green());
        concretePressurePlate(output, ModBlocks.RED_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.red());
        concretePressurePlate(output, ModBlocks.BLACK_CONCRETE_PRESSURE_PLATE.get(), Blocks.CONCRETE.black());


        // Fences
        concreteFence(output, ModBlocks.WHITE_CONCRETE_FENCE.get(), Blocks.CONCRETE.white());
        concreteFence(output, ModBlocks.ORANGE_CONCRETE_FENCE.get(), Blocks.CONCRETE.orange());
        concreteFence(output, ModBlocks.MAGENTA_CONCRETE_FENCE.get(), Blocks.CONCRETE.magenta());
        concreteFence(output, ModBlocks.LIGHT_BLUE_CONCRETE_FENCE.get(), Blocks.CONCRETE.lightBlue());
        concreteFence(output, ModBlocks.YELLOW_CONCRETE_FENCE.get(), Blocks.CONCRETE.yellow());
        concreteFence(output, ModBlocks.LIME_CONCRETE_FENCE.get(), Blocks.CONCRETE.lime());
        concreteFence(output, ModBlocks.PINK_CONCRETE_FENCE.get(), Blocks.CONCRETE.pink());
        concreteFence(output, ModBlocks.GRAY_CONCRETE_FENCE.get(), Blocks.CONCRETE.gray());
        concreteFence(output, ModBlocks.LIGHT_GRAY_CONCRETE_FENCE.get(), Blocks.CONCRETE.lightGray());
        concreteFence(output, ModBlocks.CYAN_CONCRETE_FENCE.get(), Blocks.CONCRETE.cyan());
        concreteFence(output, ModBlocks.PURPLE_CONCRETE_FENCE.get(), Blocks.CONCRETE.purple());
        concreteFence(output, ModBlocks.BLUE_CONCRETE_FENCE.get(), Blocks.CONCRETE.blue());
        concreteFence(output, ModBlocks.BROWN_CONCRETE_FENCE.get(), Blocks.CONCRETE.brown());
        concreteFence(output, ModBlocks.GREEN_CONCRETE_FENCE.get(), Blocks.CONCRETE.green());
        concreteFence(output, ModBlocks.RED_CONCRETE_FENCE.get(), Blocks.CONCRETE.red());
        concreteFence(output, ModBlocks.BLACK_CONCRETE_FENCE.get(), Blocks.CONCRETE.black());


        // Fence Gates
        concreteFenceGate(output, ModBlocks.WHITE_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.white());
        concreteFenceGate(output, ModBlocks.ORANGE_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.orange());
        concreteFenceGate(output, ModBlocks.MAGENTA_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.magenta());
        concreteFenceGate(output, ModBlocks.LIGHT_BLUE_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.lightBlue());
        concreteFenceGate(output, ModBlocks.YELLOW_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.yellow());
        concreteFenceGate(output, ModBlocks.LIME_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.lime());
        concreteFenceGate(output, ModBlocks.PINK_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.pink());
        concreteFenceGate(output, ModBlocks.GRAY_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.gray());
        concreteFenceGate(output, ModBlocks.LIGHT_GRAY_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.lightGray());
        concreteFenceGate(output, ModBlocks.CYAN_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.cyan());
        concreteFenceGate(output, ModBlocks.PURPLE_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.purple());
        concreteFenceGate(output, ModBlocks.BLUE_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.blue());
        concreteFenceGate(output, ModBlocks.BROWN_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.brown());
        concreteFenceGate(output, ModBlocks.GREEN_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.green());
        concreteFenceGate(output, ModBlocks.RED_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.red());
        concreteFenceGate(output, ModBlocks.BLACK_CONCRETE_FENCE_GATE.get(), Blocks.CONCRETE.black());


        // Buttons
        concreteButton(output, ModBlocks.WHITE_CONCRETE_BUTTON.get(), Blocks.CONCRETE.white());
        concreteButton(output, ModBlocks.ORANGE_CONCRETE_BUTTON.get(), Blocks.CONCRETE.orange());
        concreteButton(output, ModBlocks.MAGENTA_CONCRETE_BUTTON.get(), Blocks.CONCRETE.magenta());
        concreteButton(output, ModBlocks.LIGHT_BLUE_CONCRETE_BUTTON.get(), Blocks.CONCRETE.lightBlue());
        concreteButton(output, ModBlocks.YELLOW_CONCRETE_BUTTON.get(), Blocks.CONCRETE.yellow());
        concreteButton(output, ModBlocks.LIME_CONCRETE_BUTTON.get(), Blocks.CONCRETE.lime());
        concreteButton(output, ModBlocks.PINK_CONCRETE_BUTTON.get(), Blocks.CONCRETE.pink());
        concreteButton(output, ModBlocks.GRAY_CONCRETE_BUTTON.get(), Blocks.CONCRETE.gray());
        concreteButton(output, ModBlocks.LIGHT_GRAY_CONCRETE_BUTTON.get(), Blocks.CONCRETE.lightGray());
        concreteButton(output, ModBlocks.CYAN_CONCRETE_BUTTON.get(), Blocks.CONCRETE.cyan());
        concreteButton(output, ModBlocks.PURPLE_CONCRETE_BUTTON.get(), Blocks.CONCRETE.purple());
        concreteButton(output, ModBlocks.BLUE_CONCRETE_BUTTON.get(), Blocks.CONCRETE.blue());
        concreteButton(output, ModBlocks.BROWN_CONCRETE_BUTTON.get(), Blocks.CONCRETE.brown());
        concreteButton(output, ModBlocks.GREEN_CONCRETE_BUTTON.get(), Blocks.CONCRETE.green());
        concreteButton(output, ModBlocks.RED_CONCRETE_BUTTON.get(), Blocks.CONCRETE.red());
        concreteButton(output, ModBlocks.BLACK_CONCRETE_BUTTON.get(), Blocks.CONCRETE.black());
    }

    private void concreteWall(RecipeOutput output, ItemLike wall, ItemLike ingredient)
    {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.BUILDING_BLOCKS, wall, 6)
                .define('#', ingredient)
                .pattern("###")
                .pattern("###")
                .group("concrete_wall")
                .unlockedBy("has_concrete", has(ingredient))
                .save(output);
    }

    private void stonecutting(RecipeOutput output, ItemLike result, Ingredient ingredient, int amount, ItemLike type)
    {
        Identifier resultId = BuiltInRegistries.ITEM.getKey(result.asItem());
        Identifier typeId = BuiltInRegistries.ITEM.getKey(type.asItem());
        SingleItemRecipeBuilder.stonecutting(ingredient, RecipeCategory.BUILDING_BLOCKS, result, amount)
                .unlockedBy("has_concrete", has(type))
                .save(output, Identifier.fromNamespaceAndPath(resultId.getNamespace(), resultId.getPath() + "_from_" + typeId.getPath() + "_stonecutting").toString());
    }

    private void concretePressurePlate(RecipeOutput output, ItemLike pressurePlate, ItemLike ingredient)
    {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.REDSTONE, pressurePlate, 1)
                .define('#', ingredient)
                .pattern("##")
                .group("concrete_pressure_plate")
                .unlockedBy("has_concrete", has(ingredient))
                .save(output);
    }

    private void concreteLever(RecipeOutput output, ItemLike lever, ItemLike ingredient)
    {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.REDSTONE, lever, 1)
                .define('#', ingredient)
                .define('X', Items.STICK)
                .pattern("X")
                .pattern("#")
                .group("concrete_lever")
                .unlockedBy("has_concrete", has(ingredient))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void concreteFence(RecipeOutput output, ItemLike fence, ItemLike ingredient)
    {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.DECORATIONS, fence, 3)
                .define('#', ingredient)
                .define('X', Items.STICK)
                .pattern("#X#")
                .pattern("#X#")
                .group("concrete_fence")
                .unlockedBy("has_concrete", has(ingredient))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void concreteFenceGate(RecipeOutput output, ItemLike fenceGate, ItemLike ingredient)
    {
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.DECORATIONS, fenceGate, 1)
                .define('#', ingredient)
                .define('X', Items.STICK)
                .pattern("X#X")
                .pattern("X#X")
                .group("concrete_fence_gate")
                .unlockedBy("has_concrete", has(ingredient))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void concreteButton(RecipeOutput output, ItemLike button, ItemLike ingredient)
    {
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.REDSTONE, button, 1)
                .requires(ingredient)
                .group("concrete_button")
                .unlockedBy("has_concrete", has(ingredient))
                .save(output);

        stonecutting(output, button, Ingredient.of(ingredient), 1, ingredient);
    }

    public static MultiRegistryBootstrap create()
    {
        return new MultiRegistryBootstrap()
        {
            @Override
            public @NonNull Set<ResourceKey<? extends Registry<?>>> requestedRegistries()
            {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter bootstrap)
            {
                new ModRecipeProvider(bootstrap.get(Registries.RECIPE), bootstrap.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }
}
