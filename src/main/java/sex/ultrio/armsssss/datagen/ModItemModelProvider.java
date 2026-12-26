package sex.ultrio.armsssss.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import sex.ultrio.armsssss.registry.ItemRegistry;

public class ModItemModelProvider extends net.neoforged.neoforge.client.model.generators.ItemModelProvider {
	public ModItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
		super(output, modid, existingFileHelper);
	}

	@Override
	public void registerModels() {
		basicItem(ItemRegistry.REJECTION_MODIFIER_ITEM.get());
		basicItem(ItemRegistry.EXPLOSION_MODIFIER_ITEM.get());
		basicItem(ItemRegistry.PULVERIZATION_MODIFIER_ITEM.get());
		basicItem(ItemRegistry.INTERVENTION_MODIFIER.get());
	}
}
