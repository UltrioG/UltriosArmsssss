package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.data.*;
import io.redspace.irons_artifice.modifier.ValueStackModifier;
import sex.ultrio.armsssss.registry.ItemRegistry;

import java.util.Map;

public class PulverizationModifier extends ValueStackModifier implements ILimitedUseModifierFragment {
	public PulverizationModifier() {
		super(Map.of(
				ShotComponents.CAMERA_RECOIL_MULTIPLIER, new ValueModifier(4.0, ValueModifier.Operation.ADD),
				ShotComponents.BULLET_SPEED, new ValueModifier(2, ValueModifier.Operation.MULTIPLY_BASE),
				ShotComponents.DAMAGE, new ValueModifier(10, ValueModifier.Operation.ADD),
				ShotComponents.CHARACTER_BLOWBACK, new ValueModifier(2, ValueModifier.Operation.ADD),
				ShotComponents.FIRE_DELAY, new ValueModifier(10, ValueModifier.Operation.ADD)
		));
	}

	@Override
	public void apply(ShotComponentMap components) {
		super.apply(components);
		addOnShotDamage(ItemRegistry.PULVERIZATION_MODIFIER_ITEM, components);
	}
}
