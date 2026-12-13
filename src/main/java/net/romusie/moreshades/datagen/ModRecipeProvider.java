package net.romusie.moreshades.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.romusie.moreshades.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                // ciemne: kolor + czarny = 2
                dark(ModItems.DARK_BLUE_DYE, DyeColor.BLUE);
                dark(ModItems.DARK_BROWN_DYE, DyeColor.BROWN);
                dark(ModItems.DARK_CYAN_DYE, DyeColor.CYAN);
                dark(ModItems.DARK_GRAY_DYE, DyeColor.GRAY);
                dark(ModItems.DARK_GREEN_DYE, DyeColor.GREEN);
                dark(ModItems.DARK_LIME_DYE, DyeColor.LIME);
                dark(ModItems.DARK_MAGENTA_DYE, DyeColor.MAGENTA);
                dark(ModItems.DARK_ORANGE_DYE, DyeColor.ORANGE);
                dark(ModItems.DARK_PINK_DYE, DyeColor.PINK);
                dark(ModItems.DARK_PURPLE_DYE, DyeColor.PURPLE);
                dark(ModItems.DARK_RED_DYE, DyeColor.RED);
                dark(ModItems.DARK_YELLOW_DYE, DyeColor.YELLOW);

                // jasne: kolor + biały = 2
                light(ModItems.LIGHT_BROWN_DYE, DyeColor.BROWN);
                light(ModItems.LIGHT_CYAN_DYE, DyeColor.CYAN);
                light(ModItems.LIGHT_LIME_DYE, DyeColor.LIME);
                light(ModItems.LIGHT_MAGENTA_DYE, DyeColor.MAGENTA);
                light(ModItems.LIGHT_ORANGE_DYE, DyeColor.ORANGE);
                light(ModItems.LIGHT_PINK_DYE, DyeColor.PINK);
                light(ModItems.LIGHT_PURPLE_DYE, DyeColor.PURPLE);
                light(ModItems.LIGHT_YELLOW_DYE, DyeColor.YELLOW);

                // wyjątki: 2x kolor + biały = 3
                // (czerwony + biały i zielony + biały są już zajęte przez vanillę)
                mix(ModItems.LIGHT_RED_DYE, DyeColor.RED, 2, DyeColor.WHITE);
                mix(ModItems.LIGHT_GREEN_DYE, DyeColor.GREEN, 2, DyeColor.WHITE);
            }

            private void dark(Item result, DyeColor color) {
                mix(result, color, 1, DyeColor.BLACK);
            }

            private void light(Item result, DyeColor color) {
                mix(result, color, 1, DyeColor.WHITE);
            }

            // colorCount sztuk koloru + 1 dodatek, wychodzi colorCount + 1 barwników
            private void mix(Item result, DyeColor color, int colorCount, DyeColor additive) {
                Item colorDye = Items.DYE.pick(color);

                shapeless(RecipeCategory.MISC, result, colorCount + 1)
                        .requires(colorDye, colorCount)
                        .requires(Items.DYE.pick(additive))
                        .unlockedBy(getHasName(colorDye), has(colorDye))
                        .save(output);
            }
        };
    }
}
