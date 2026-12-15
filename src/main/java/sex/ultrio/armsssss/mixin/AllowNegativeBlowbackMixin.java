package sex.ultrio.armsssss.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.redspace.irons_artifice.item.GunplayManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({GunplayManager.class})
public abstract class AllowNegativeBlowbackMixin {
	@Definition(id = "strength", local = @Local(name = "strength", type = float.class))
	@Expression("strength <= 0.0")
	@ModifyExpressionValue(
			method = "applyCharacterBlowback",
			at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static boolean always(boolean original) {
		return false;
	}
}
