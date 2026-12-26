package sex.ultrio.armsssss.registry;

import io.redspace.irons_artifice.modifier.ModifierItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import sex.ultrio.armsssss.UltriosArmsssss;
import sex.ultrio.armsssss.arms.BeltFedGunItem;
import sex.ultrio.armsssss.arms.Guns;
import sex.ultrio.armsssss.artifice.*;

import java.util.List;

public class ItemRegistry {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltriosArmsssss.MODID);

	public static final DeferredItem<ModifierItem> REJECTION_MODIFIER_ITEM = ITEMS.registerItem(
			"rejection_modifier",
			(properties) -> new ModifierItem(properties.stacksTo(1), new RejectionModifier())
	);

	public static final DeferredItem<ModifierItem> PULVERIZATION_MODIFIER_ITEM = ITEMS.registerItem(
			"pulverization_modifier",
			(properties) -> new LimitedUseModifierItem(properties.stacksTo(1).durability(1), new PulverizationModifier())
	);

	public static final DeferredItem<ModifierItem> INTERVENTION_MODIFIER = ITEMS.registerItem(
			"intervention_modifier",
			(properties) -> new ModifierItem(properties.stacksTo(1), new InterventionModifier())
	);

	public static final DeferredItem<ModifierItem> EXPLOSION_MODIFIER_ITEM = ITEMS.registerItem(
			"explosion_modifier",
			(properties) -> new ModifierItem(properties.stacksTo(1), new ExplosionModifier())
	);

	public static final DeferredItem<BeltFedGunItem> RAPID_BELT_FED_ROTARY_BARREL_FIREARM = ITEMS.registerItem(
			"rapid_belt_fed_rotary_barrel_firearm",
			(properties) -> new BeltFedGunItem(properties.stacksTo(1)
					.attributes(ItemAttributeModifiers.builder()
							.add(
									Attributes.MOVEMENT_SPEED,
									new AttributeModifier(
											ResourceLocation.parse("ultrio:slow_down_rbfrbf"),
											-0.75,
											AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
									),
									EquipmentSlotGroup.MAINHAND
							)
							.add(
									Attributes.GRAVITY,
									new AttributeModifier(
											ResourceLocation.parse("ultrio:heavy_rbfrbf"),
											10,
											AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
									),
									EquipmentSlotGroup.MAINHAND
							)
							.add(
									Attributes.KNOCKBACK_RESISTANCE,
									new AttributeModifier(
											ResourceLocation.parse("ultrio:no_knockback_rbfrbf"),
											10,
											AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
									),
									EquipmentSlotGroup.MAINHAND
							)
							.build())
					.rarity(Rarity.EPIC)
					.component(
							DataComponents.LORE,
							new ItemLore(List.of(
									Component.translatableWithFallback("ultriosarmsssss.item.rbfrbf.tooltip", "Rapid Belt Fed Rotary Barrel Firearm").setStyle(Style.EMPTY).withStyle(ChatFormatting.DARK_GRAY)
							))
					)
					, Guns.RapidFireRotaryBarrelFirearm)
	);

	public static void register(IEventBus modBus) {


		ITEMS.register(modBus);
	}
}
