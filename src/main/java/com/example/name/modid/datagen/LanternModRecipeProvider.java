package com.example.name.modid.datagen;

import com.example.name.modid.LanternMod;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class LanternModRecipeProvider extends FabricRecipeProvider {
    public LanternModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        for (DyeColor color : DyeColor.values()) {
            String lanternName = (color == DyeColor.GRAY ? "dark_gray" : color.getName()) + "_lantern";
            Identifier colored = new Identifier(LanternMod.MOD_ID, lanternName);
            Identifier tinted = new Identifier(LanternMod.MOD_ID, "tinted_" + lanternName);
            Identifier stainedGlass = new Identifier("minecraft", color.getName() + "_stained_glass");

            offerColoredLantern(exporter, colored, requireItem(stainedGlass));
            offerTintedLantern(exporter, tinted, requireItem(colored));
        }
    }

    private void offerColoredLantern(RecipeExporter exporter, Identifier output, Item stainedGlass) {
        offerLantern(exporter, output, Items.SOUL_LANTERN, stainedGlass, "lantern-mod:colored_lanterns");
    }

    private void offerTintedLantern(RecipeExporter exporter, Identifier output, Item coloredLantern) {
        offerLantern(exporter, output, coloredLantern, Items.TINTED_GLASS, "lantern-mod:tinted_lanterns");
    }

    private void offerLantern(RecipeExporter exporter, Identifier output, Item center, Item glass, String group) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, requireItem(output))
                .pattern(" # ")
                .pattern("#!#")
                .pattern(" # ")
                .input('#', glass)
                .input('!', center)
                .group(group)
                .criterion(hasItem(center), conditionsFromItem(center))
                .offerTo(exporter, new Identifier(output.getNamespace(), output.getPath() + "_recipe"));
    }

    private Item requireItem(Identifier id) {
        return Registries.ITEM.getOrEmpty(id)
                .orElseThrow(() -> new IllegalStateException("Missing recipe item: " + id));
    }
}
