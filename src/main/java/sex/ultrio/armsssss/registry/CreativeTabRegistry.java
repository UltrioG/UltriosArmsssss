package sex.ultrio.armsssss.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import sex.ultrio.armsssss.UltriosArmsAddons;

public class CreativeTabRegistry {
	public static final DeferredRegister<CreativeModeTab> TAB = DeferredRegister.create(
			BuiltInRegistries.CREATIVE_MODE_TAB,
			UltriosArmsAddons.MODID
	);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_MODE_TAB = TAB.register(
			"main",
			() -> CreativeModeTab.builder()
					.title(Component.translatable("ultriosarmssss.gui.creativetab"))
					.displayItems(((itemDisplayParameters, output) -> {
						for (DeferredHolder<Item, ? extends Item> x : ItemRegistry.ITEMS.getEntries()) {
							output.accept(x.get());
						}
					})).build()
	);

	public static void register(IEventBus modbus) {
		TAB.register(modbus);
	}
}
