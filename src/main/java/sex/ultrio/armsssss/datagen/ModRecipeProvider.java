package sex.ultrio.armsssss.datagen;

import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;
import sex.ultrio.armsssss.registry.ItemRegistry;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {

		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.REJECTION_MODIFIER_ITEM)
				.pattern(" C ")
				.pattern(" WC")
				.pattern("B  ")
				.define('C', TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/copper")))
				.define('W', IronsArtificeItems.WIND_CHAMBER)
				.define('B', Items.BLAZE_POWDER)
				.unlockedBy("has_wind_chamber", has(IronsArtificeItems.WIND_CHAMBER))
				.save(recipeOutput);
	}
}
