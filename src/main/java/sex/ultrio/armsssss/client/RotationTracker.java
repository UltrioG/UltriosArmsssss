package sex.ultrio.armsssss.client;

import io.redspace.irons_artifice.item.GunItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import sex.ultrio.armsssss.UltriosArmsssss;
import sex.ultrio.armsssss.registry.AttachmentTypeRegistry;
import sex.ultrio.armsssss.registry.ItemRegistry;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber
public class RotationTracker {
	private static Set<LivingEntity> trackedEntities = new HashSet<>();

	public static void resetEntityData(LivingEntity entity) {
		entity.setData(AttachmentTypeRegistry.ANGULAR_DISPLACEMENT, 0.0);
		entity.setData(AttachmentTypeRegistry.LAST_LOOK_VECTOR, entity.getLookAngle());
		entity.setData(AttachmentTypeRegistry.LOOKAROUND_COUNTDOWN, 10);
	}

	public static void startTrackEntity(LivingEntity entity) {
		trackedEntities.add(entity);
		resetEntityData(entity);
	}

	public static void stopTrackingEntity(LivingEntity entity) {
		if (!trackedEntities.contains(entity)) return;
		trackedEntities.remove(entity);
		resetEntityData(entity);
	}

	public static boolean isEntityTracked(LivingEntity entity) {
		return trackedEntities.contains(entity);
	}

	/*
		Code adapted from https://github.com/Hydraxous/UltraFunGuns/blob/master/Components/Weapons/Tricksniper/Tricksniper.cs#L142
		Thank you to Hydraxous for the reference ε> (please dont sue me)
		- U
	 */
	@SubscribeEvent
	public static void onTick(LevelTickEvent.Pre event) {
		for (LivingEntity entity : trackedEntities) {
			if (entity.onGround()) {
				resetEntityData(entity);
				return;
			}
			Vec3 currentLook = entity.getLookAngle();
			float angle = currentLook.toVector3f()
					.angleSigned(
							entity.getData(AttachmentTypeRegistry.LAST_LOOK_VECTOR).toVector3f(),
							new Vec3(0, 1, 0).toVector3f()
					);
			entity.setData(AttachmentTypeRegistry.LAST_LOOK_VECTOR, currentLook);
			if (Math.abs(angle) < Math.toRadians(2.0)) {
				int lookaroundCountdown = entity.getData(AttachmentTypeRegistry.LOOKAROUND_COUNTDOWN);
				if (lookaroundCountdown > 0) {
					entity.setData(
							AttachmentTypeRegistry.LOOKAROUND_COUNTDOWN,
							lookaroundCountdown - 1
					);
				}
				else {
					entity.setData(AttachmentTypeRegistry.ANGULAR_DISPLACEMENT, 0.0);
				}
			}
			else {
				entity.setData(AttachmentTypeRegistry.LOOKAROUND_COUNTDOWN, 10);
				entity.setData(
						AttachmentTypeRegistry.ANGULAR_DISPLACEMENT,
						entity.getData(AttachmentTypeRegistry.ANGULAR_DISPLACEMENT) + angle
				);
			}
			continue;	// Mostly here for breakpoints
		}
	}

	@SubscribeEvent
	public static void onEntityEquip(LivingEquipmentChangeEvent event) {
		if (event.getSlot() != EquipmentSlot.MAINHAND && event.getSlot() != EquipmentSlot.OFFHAND) return;
		ItemStack newStack = event.getTo();
		if (!(newStack.getItem() instanceof GunItem)) return;
		boolean hasInterventionModifier =
				newStack.get(DataComponents.CONTAINER).stream().anyMatch((item) -> item.is(ItemRegistry.INTERVENTION_MODIFIER));
		if (hasInterventionModifier) {
			startTrackEntity(event.getEntity());
		} else {
			stopTrackingEntity(event.getEntity());
		}
	}
}
