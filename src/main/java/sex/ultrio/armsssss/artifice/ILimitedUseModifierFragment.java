package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.data.ShotComponentMap;
import io.redspace.irons_artifice.data.ShotComponents;
import io.redspace.irons_artifice.modifier.ModifierItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.registries.DeferredItem;

public interface ILimitedUseModifierFragment {
	default void addOnShotDamage(DeferredItem<ModifierItem> modifierItem, ShotComponentMap shotComponentMap) {
		shotComponentMap.getOrCreate(ShotComponents.ON_SHOT).add(((level, shooter, shotProfile) -> {
			ItemStack gunItem = shotProfile.itemStack();
			ItemContainerContents modifiers = gunItem.get(DataComponents.CONTAINER);
			for (ItemStack checking : modifiers.nonEmptyItems()) {
				if (!checking.is(modifierItem)) continue;
				checking.hurtAndBreak(1, level, shooter, (item) -> {});
				break;
			}
		}));
	}
}
