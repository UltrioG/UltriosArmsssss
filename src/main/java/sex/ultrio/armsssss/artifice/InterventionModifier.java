package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.data.ShotComponentMap;
import io.redspace.irons_artifice.data.ShotComponents;
import io.redspace.irons_artifice.data.ValueModifier;
import io.redspace.irons_artifice.gun.ShotProfile;
import io.redspace.irons_artifice.item.GunItem;
import io.redspace.irons_artifice.modifier.GunModifier;
import io.redspace.irons_artifice.modifier.OnShotEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Math;
import sex.ultrio.armsssss.client.RotationTracker;
import sex.ultrio.armsssss.registry.AttachmentTypeRegistry;
import sex.ultrio.armsssss.registry.ItemRegistry;

import java.util.function.Consumer;

public class InterventionModifier implements GunModifier {
	public static final class OnShot implements OnShotEffect {
		@Override
		public void onShot(ServerLevel level, LivingEntity shooter, ShotProfile shotProfile) {
			ItemStack stack = shotProfile.itemStack();
			double angularDisplacement = shooter.getData(AttachmentTypeRegistry.ANGULAR_DISPLACEMENT);
			// :P
			int erventionCount = java.lang.Math.toIntExact(stack
					.get(DataComponents.CONTAINER)
					.nonEmptyStream()
					.filter((item) -> item.is(ItemRegistry.INTERVENTION_MODIFIER))
					.count());
			shotProfile.components().getOrCreate(ShotComponents.DAMAGE).addModifier(new ValueModifier(
					Math.lerp(0.00, 0.75, Math.abs(angularDisplacement)/2.0/Math.PI) * erventionCount,
					ValueModifier.Operation.MULTIPLY_BASE
			));
			if (GunItem.isScoping(shooter)) {
				shotProfile.components().getOrCreate(ShotComponents.DAMAGE).addModifier(new ValueModifier(
						-0.25,
						ValueModifier.Operation.MULTIPLY_BASE
				));
			}
			RotationTracker.resetEntityData(shooter);
		}
	}

	@Override
	public void apply(ShotComponentMap shotComponentMap) {
		shotComponentMap.getOrCreate(ShotComponents.ON_SHOT).add(new OnShot());
		shotComponentMap.getOrCreate(ShotComponents.DAMAGE).addModifier(new ValueModifier(
				-0.25, ValueModifier.Operation.MULTIPLY_BASE
		));
	}

	@Override
	public void getDescriptionText(Consumer<Component> builder) {
		builder.accept(
				Component.translatableWithFallback(
						"ultrioarmsssss.modifiers.intervention",
						"+75% Damage Bonus per Revolution while in the air"
						)
						.withStyle(ChatFormatting.AQUA)
		);
		builder.accept(
				Component.translatableWithFallback(
								"ultrioarmsssss.modifiers.intervention_downside",
								"-25% Damage"
						)
						.withStyle(ChatFormatting.RED)
		);
		builder.accept(
				Component.translatableWithFallback(
								"ultrioarmsssss.modifiers.intervention_downside3",
								"-25% Damage while scoped"
						)
						.withStyle(ChatFormatting.RED)
		);
		builder.accept(
				Component.translatableWithFallback(
								"ultrioarmsssss.modifiers.intervention_downside2",
								"Bonus damage does not apply while on ground"
						)
						.withStyle(ChatFormatting.RED)
		);
	}
}
