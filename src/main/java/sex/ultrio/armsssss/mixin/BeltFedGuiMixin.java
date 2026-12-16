package sex.ultrio.armsssss.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import io.redspace.irons_artifice.client.gui.AmmoCountHudOverlay;
import io.redspace.irons_artifice.item.GunItem;
import io.redspace.irons_artifice.item.GunplayManager;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sex.ultrio.armsssss.arms.BeltFedGunItem;

@Mixin({AmmoCountHudOverlay.class})
public class BeltFedGuiMixin {


	@Definition(id = "showReserve", local = @Local(name = "showReserve", type = boolean.class))
	@Expression("showReserve")
	@ModifyExpressionValue(
			method = "render",
			at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static boolean neverShowAmmoReserveForBeltFedItems(boolean original, @Local(name = "gunItem") GunItem gunItem) {
		return original && !(gunItem instanceof BeltFedGunItem);
	}

	@Definition(id = "showMagazine", local = @Local(name = "showMagazine", type = boolean.class))
	@Expression("showMagazine")
	@ModifyExpressionValue(
			method = "render",
			at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static boolean removeCapacityTextForBeltFedItems(boolean original, @Local(name = "gunItem") GunItem gunItem) {
		return original && !(gunItem instanceof BeltFedGunItem);
	}

	@Inject(
			method = "render",
			at = @At(
					value = "INVOKE",
					target = "io/redspace/irons_artifice/item/GunItem.magazineCapacity ()I")
	)
	private static void changeAmmoCountForBeltFedItems(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci, @Local(name = "loaded") LocalIntRef loaded, @Local(name = "player") LocalPlayer player, @Local(name = "gunItem") GunItem gunItem) {
		if (gunItem instanceof BeltFedGunItem) loaded.set(GunplayManager.countBullets(player));
	}
}
