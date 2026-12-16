package sex.ultrio.armsssss.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import io.redspace.irons_artifice.api.AmmoEvent;
import io.redspace.irons_artifice.gun.ShotProfile;
import io.redspace.irons_artifice.item.GunItem;
import io.redspace.irons_artifice.item.GunplayManager;
import io.redspace.irons_artifice.item.MagazineContents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import sex.ultrio.armsssss.arms.BeltFedGunItem;

@Mixin(GunplayManager.class)
public class BeltFedGunplayMixin {
	@Shadow
	public static int countBullets(Player player) {
		throw new UnsupportedOperationException("Implemented via mixin");
	}

	@Shadow
	private static void consumeBullets(Player player, int amount) {
		throw new UnsupportedOperationException("Implemented via mixin");
	}

	@Shadow
	private static boolean requiresAmmo(LivingEntity living) {
		throw new UnsupportedOperationException("Implemented via mixin");
	}

	@WrapWithCondition(
			method = "tryFire",
			at = @At(
					value = "INVOKE",
					target = "io/redspace/irons_artifice/item/GunplayManager.depleteMagazine (Lnet/minecraft/world/entity/LivingEntity;Lio/redspace/irons_artifice/gun/ShotProfile;Lnet/minecraft/world/item/ItemStack;Lio/redspace/irons_artifice/item/MagazineContents;I)V")
			// Holy five trillion character line
	)
	private static boolean consumePlayerForBeltFed(LivingEntity shooter, ShotProfile profile, ItemStack stack, MagazineContents magazine, int ammoToConsume, @Local(name = "gunItem") GunItem gunItem) {
		if (!(gunItem instanceof BeltFedGunItem)) return true;
		if (!(shooter instanceof Player shooterP)) return false;
		AmmoEvent.Consume event = new AmmoEvent.Consume(shooter, profile, ammoToConsume);
		if (!(requiresAmmo(shooter)) && countBullets(shooterP) >= ammoToConsume && !NeoForge.EVENT_BUS.post(event).isCanceled()) {
			consumeBullets(shooterP, ammoToConsume);
		};
		return magazine.count() > ammoToConsume;
	}

	@Definition(id = "magazine", local = @Local(name = "magazine", type = MagazineContents.class))
	@Definition(id = "count", method = "io/redspace/irons_artifice/item/MagazineContents.count ()I")
	@Definition(id = "ammoToConsume", local = @Local(name = "ammoToConsume", type = int.class))
	@Expression("magazine.count() < ammoToConsume")
	@ModifyExpressionValue(
			method = "tryFire",
			at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static boolean ammoConditionForBeltFed(boolean original, @Local(name = "gunItem") GunItem gunItem, @Local(name = "shooter") LivingEntity shooter, @Local(name = "ammoToConsume") int ammoToConsume) {
		if (!(gunItem instanceof BeltFedGunItem)) return original;
		if (!(shooter instanceof Player)) return original;
		return countBullets((Player) shooter) < ammoToConsume;
	}
}
