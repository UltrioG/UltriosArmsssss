package sex.ultrio.armsssss.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import sex.ultrio.armsssss.UltriosArmsssss;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = UltriosArmsssss.MODID)
public class DataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		// other providers here
		generator.addProvider(
				event.includeServer(),
				new ModRecipeProvider(output, lookupProvider)
		);

		generator.addProvider(
				event.includeClient(),
				new ModItemModelProvider(output, UltriosArmsssss.MODID, existingFileHelper)
		);

		generator.addProvider(
				event.includeServer(),
				new ModDatapackProvider(output, lookupProvider)
		);
	}
}
