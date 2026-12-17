package sex.ultrio.armsssss.damage;


import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;

public class DamageSources {
	public static final ResourceKey<DamageType> REJECTION_DAMAGE_TYPE = ResourceKey.create(
			Registries.DAMAGE_TYPE,
			ResourceLocation.parse("ultrio:rejection")
	);
	public static final ResourceKey<DamageType> EXPLOSION_DAMAGE_TYPE = ResourceKey.create(
			Registries.DAMAGE_TYPE,
			ResourceLocation.parse("ultrio:explosion")
	);

	public static void bootstrap(BootstrapContext<DamageType> context) {
		context.register(EXPLOSION_DAMAGE_TYPE, new DamageType("explosion", DamageScaling.ALWAYS, 5.0f, DamageEffects.HURT));
	}

	public static DamageSource explosionModifier(LivingEntity shooter) {
		return new DamageSource(
				shooter.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(EXPLOSION_DAMAGE_TYPE),
				shooter
		);
	}
}
