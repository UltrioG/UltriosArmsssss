package sex.ultrio.armsssss.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;
import sex.ultrio.armsssss.UltriosArmsAddons;

import java.util.function.Supplier;

public class CreativeTabRegistry {
	public static final DeferredRegister<CreativeModeTab> TAB = DeferredRegister.create(
			BuiltInRegistries.CREATIVE_MODE_TAB,
			UltriosArmsAddons.MODID
	);

//	public static final Supplier<CreativeModeTab> UltrioTab = TAB.register(
//			"ultrioarmsssss_tab",
//			() -> new CreativeModeTab(
//					CreativeModeTab.Row.TOP,
//					9,
//					CreativeModeTab.Type.INVENTORY,
//
//					)
//	);

	public void register() {

	}
}
