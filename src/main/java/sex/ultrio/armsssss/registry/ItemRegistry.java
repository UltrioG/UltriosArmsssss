package sex.ultrio.armsssss.registry;

import io.redspace.irons_artifice.modifier.ModifierItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import sex.ultrio.armsssss.UltriosArmsAddons;
import sex.ultrio.armsssss.modifier.RejectionModifier;

public class ItemRegistry {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltriosArmsAddons.MODID);

	public static final DeferredItem<ModifierItem> REJECTION_MODIFIER_ITEM = ITEMS.registerItem("rejection_modifier", (properties) -> new ModifierItem(properties.stacksTo(1), new RejectionModifier()));

	public static void register(IEventBus modBus) {
		ITEMS.register(modBus);
	}
}
