package sex.ultrio.armsssss.damage;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class DamageSources {
	public static final ResourceKey<DamageType> REJECTION_DAMAGE_TYPE = ResourceKey.create(
			Registries.DAMAGE_TYPE,
			ResourceLocation.parse("ultrio:rejection")
	);
}
