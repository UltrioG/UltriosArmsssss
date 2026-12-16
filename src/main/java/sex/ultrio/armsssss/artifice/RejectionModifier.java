package sex.ultrio.armsssss.artifice;

import io.redspace.irons_artifice.data.ShotComponentMap;
import io.redspace.irons_artifice.data.ShotComponents;
import io.redspace.irons_artifice.data.ValueModifier;
import io.redspace.irons_artifice.modifier.GunModifier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class RejectionModifier implements GunModifier {
	public RejectionModifier() {}

	@Override
	public void apply(ShotComponentMap shotComponentMap) {
		shotComponentMap
				.getOrCreate(ShotComponents.CHARACTER_BLOWBACK)
				.addModifier(new ValueModifier(-2, ValueModifier.Operation.MULTIPLY_TOTAL));
	}

	@Override
	public void getDescriptionText(Consumer<Component> builder) {
		builder.accept(Component.translatable("ultrioarmsssss.modifiers.rejection").withStyle(ChatFormatting.AQUA));
	}
}
