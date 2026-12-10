package com.example.name.modid.datagen;

import com.example.name.modid.block.Lantern;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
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
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            DyeColor color = pair.colored().getColor();
            Identifier stainedGlass = new Identifier("minecraft", color.getName() + "_stained_glass");
            offerColoredLantern(exporter, pair.colored(), requireItem(stainedGlass));
            offerTintedLantern(exporter, pair.tinted(), pair.colored());
        }
    }

    private void offerColoredLantern(RecipeExporter exporter, Lantern output, Item stainedGlass) {
        offerLantern(exporter, output, Items.SOUL_LANTERN, stainedGlass, "lantern-mod:colored_lanterns");
    }

    private void offerTintedLantern(RecipeExporter exporter, Lantern output, Lantern coloredLantern) {
        offerLantern(exporter, output, coloredLantern, Items.TINTED_GLASS, "lantern-mod:tinted_lanterns");
    }

    private void offerLantern(RecipeExporter exporter, Lantern output, ItemConvertible center, Item glass, String group) {
        Identifier id = Registries.BLOCK.getId(output);
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, output)
                .pattern(" # ")
                .pattern("#!#")
                .pattern(" # ")
                .input('#', glass)
                .input('!', center)
                .group(group)
                .criterion(hasItem(center), conditionsFromItem(center))
                .offerTo(exporter, new Identifier(id.getNamespace(), id.getPath() + "_recipe"));
    }

    private Item requireItem(Identifier id) {
        return Registries.ITEM.getOrEmpty(id)
                .orElseThrow(() -> new IllegalStateException("Missing recipe item: " + id));
    }
}
