package sex.ultrio.armsssss.arms;

import io.redspace.irons_artifice.data.FireMode;
import io.redspace.irons_artifice.data.MuzzleFlashType;
import io.redspace.irons_artifice.data.RecoilProfile;
import io.redspace.irons_artifice.data.ShotComponentTemplate;
import io.redspace.irons_artifice.gun.ArmPoseKind;
import io.redspace.irons_artifice.gun.GunProfile;

public final class Guns {
	public static final GunProfile RapidFireRotaryBarrelFirearm = GunProfile.builder(
			0,
			3,
			100,
			FireMode.AUTO,
			ArmPoseKind.RIFLE,
			ShotComponentTemplate.builder(
					2,
					2,
					0,
					0,
					RecoilProfile.of(
							4,
							1F,
							0,
							0
					)
			)
					.bulletSpeed(32)
					.muzzleFlash(MuzzleFlashType.SMALL_STAR)
					.knockback(0)
					.projectileCount(1)
					.build()
	).build();
}
