package net.disjoint.paperlanterns.datagen;

import net.disjoint.paperlanterns.PaperLanternsBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class PaperLanternsRecipeGenerator extends FabricRecipeProvider {
    public PaperLanternsRecipeGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.MISC, PaperLanternsBlocks.PAPER_LANTERN)
                        .pattern("PPP")
                        .pattern("PLP")
                        .pattern("PPP")
                        .define('P', Items.PAPER)
                        .define('L', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .unlockedBy(getHasName(Items.PAPER), has(Items.PAPER))
                        .save(output);
            }
        };
    }
    @Override
    public String getName() {
        return "Paper Lanterns Recipes";
    }
}