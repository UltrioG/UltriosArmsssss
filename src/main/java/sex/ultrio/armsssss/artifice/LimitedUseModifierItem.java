package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.modifier.GunModifier;
import io.redspace.irons_artifice.modifier.ModifierItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class LimitedUseModifierItem extends ModifierItem {

	public LimitedUseModifierItem(Properties properties, GunModifier modifier) {
		super(properties, modifier);
	}

	@Override
	public void appendHoverText(@NotNull ItemStack itemStack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
		super.appendHoverText(itemStack, context, tooltipComponents, tooltipFlag);
		tooltipComponents.add(
				Component.translatableWithFallback("ultrioarmsssss.modifiers.limited_use", "Limited use!")
						.withStyle(ChatFormatting.BOLD)
						.withStyle(ChatFormatting.GOLD)
		);
		// TODO: Figure out how to do dynamic tooltips
//		tooltipComponents.add(
//				Component.literal(itemStack.getDamageValue() + "/" + itemStack.getMaxDamage())
//						.withStyle(ChatFormatting.GOLD)
//		);
	}
}
