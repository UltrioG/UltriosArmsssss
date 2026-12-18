package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.api.GunShootEvent;
import io.redspace.irons_artifice.data.ComponentType;
import io.redspace.irons_artifice.data.ShotComponentMap;
import io.redspace.irons_artifice.data.ShotComponents;
import io.redspace.irons_artifice.gun.ShotProfile;
import io.redspace.irons_artifice.modifier.GunModifier;
import io.redspace.irons_artifice.modifier.OnShotEffect;
import io.redspace.irons_artifice.modifier.OnShotEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import sex.ultrio.armsssss.damage.DamageSources;

import java.util.function.Consumer;

public class ExplosionModifier implements GunModifier {
	private static class onShoot implements OnShotEffect {
		@Override
		public void onShot(ServerLevel level, LivingEntity shooter, ShotProfile profile) {
			Vec3 offset = shooter.getLookAngle();
			level.explode(
					null,
					null,
					null,
					shooter.getX() + offset.x, shooter.getY() + offset.y + (double) shooter.getEyeHeight(), shooter.getZ() + offset.z,
					5.0F,
					false,
					Level.ExplosionInteraction.TNT
			);
		}
	}

	@Override
	public void apply(ShotComponentMap shotComponentMap) {
		OnShotEffects onShoot = new OnShotEffects();
		onShoot.add(new onShoot());
		shotComponentMap.set(ShotComponents.ON_SHOT, onShoot);
	}

	@Override
	public void getDescriptionText(Consumer<Component> builder) {
		builder.accept(Component.translatable("ultrioarmsssss.modifiers.explosion").withStyle(ChatFormatting.RED));
	}
}
