package dev.purppecat.marvelprophecies.data.recipe;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluids;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItemTags;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import dev.purppecat.marvelprophecies.world.item.upgrade.MarvelPropheciesItemUpgrades;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.argon.mod.block.chemicalsynthesizer.ChemicalSynthesizerRecipe;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;
import net.threetag.palladium.item.PalladiumItems;
import net.threetag.palladium.item.recipe.ItemUpgradeRecipe;
import net.threetag.palladium.item.upgrade.ItemUpgrade;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class MarvelPropheciesRecipeProvider extends RecipeProvider.Runner {
    public MarvelPropheciesRecipeProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput, registries);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new Recipes(registries, output);
    }

    @Override
    public String getName() {
        return MarvelProphecies.MODID + " recipes";
    }

    private static final class Recipes extends RecipeProvider {
        private final RecipeOutput recipeOutput;

        private Recipes(HolderLookup.Provider registries, RecipeOutput output) {
            super(registries, output);
            this.recipeOutput = output;
        }

        @Override
        protected void buildRecipes() {
            HolderLookup.RegistryLookup<Item> itemLookup = this.registries.lookupOrThrow(Registries.ITEM);
            HolderLookup.RegistryLookup<ItemUpgrade> upgradeLookup = this.registries.lookupOrThrow(PalladiumRegistryKeys.ITEM_UPGRADE);

            this.recipeOutput.accept(
                    recipeKey("super_soldier_serum"),
                    new ChemicalSynthesizerRecipe(
                            List.of(Ingredient.of(Items.ENCHANTED_GOLDEN_APPLE), Ingredient.of(Items.ENCHANTED_GOLDEN_APPLE)),
                            Fluids.WATER,
                            5000,
                            MarvelPropheciesFluids.SUPER_SOLDIER_SERUM.get(),
                            500,
                            200,
                            Optional.of(Ingredient.of(PalladiumItems.VIAL))),
                    null);

            itemUpgrade(
                    this.recipeOutput,
                    "magnetic_recall_upgrade",
                    itemLookup,
                    upgradeLookup,
                    MarvelPropheciesItemTags.MAGNETIC_RECALL_APPLICABLE,
                    MarvelPropheciesItems.MAGNETIC_RECALL_UPGRADE.get(),
                    Optional.empty(),
                    MarvelPropheciesItemUpgrades.MAGNETIC_RECALL);

            shaped(RecipeCategory.TOOLS, MarvelPropheciesItems.VIBRANIUM_THROWING_DISC)
                    .pattern(" v ")
                    .pattern("v v")
                    .pattern(" v ")
                    .define('v', Ingredient.of(PalladiumItems.VIBRANIUM_INGOT))
                    .unlockedBy(getHasName(PalladiumItems.VIBRANIUM_INGOT), has(PalladiumItems.VIBRANIUM_INGOT))
                    .save(this.recipeOutput, MarvelPropheciesItems.VIBRANIUM_THROWING_DISC.getId().getPath());

            smithingTransform(recipeOutput, MarvelPropheciesItems.VIBRANIUM_THROWING_PLATE.getId().getPath(), Ingredient.of(PalladiumItems.VIBRANIUM_INGOT), Ingredient.of(MarvelPropheciesItems.VIBRANIUM_THROWING_DISC), Optional.empty(), MarvelPropheciesItems.VIBRANIUM_THROWING_PLATE.asItem());
        }

        private static ResourceKey<Recipe<?>> recipeKey(String path) {
            return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, path));
        }

        private static void itemUpgrade(RecipeOutput recipeOutput, String recipePath, HolderLookup.RegistryLookup<Item> itemLookup, HolderLookup.RegistryLookup<ItemUpgrade> upgradeLookup, TagKey<Item> baseTag, ItemLike templateItem, Optional<Ingredient> addition, ResourceKey<ItemUpgrade> upgradeKey) {
            Ingredient base = Ingredient.of(itemLookup.getOrThrow(baseTag));
            Ingredient template = Ingredient.of(templateItem);
            Holder<ItemUpgrade> upgradeHolder = upgradeLookup.getOrThrow(upgradeKey);
            recipeOutput.accept(
                    recipeKey(recipePath),
                    new ItemUpgradeRecipe(new Recipe.CommonInfo(true), template, base, addition, upgradeHolder),
                    null);
        }

        private void smithingTransform(RecipeOutput output, String recipePath, Ingredient template, Ingredient base, Optional<Ingredient> addition, ItemLike result) {
            output.accept(recipeKey(recipePath), new SmithingTransformRecipe(new Recipe.CommonInfo(true), Optional.of(template), base, addition, new ItemStackTemplate(result.asItem())), null);
        }
    }
}
