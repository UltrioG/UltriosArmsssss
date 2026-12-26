package sex.ultrio.armsssss.registry;

import com.mojang.serialization.Codec;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import sex.ultrio.armsssss.UltriosArmsssss;

import java.util.function.Supplier;

public class AttachmentTypeRegistry {
	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, UltriosArmsssss.MODID);

	public static final Supplier<AttachmentType<Double>> ANGULAR_DISPLACEMENT = ATTACHMENT_TYPES.register(
			"angular_displacement",
			() -> AttachmentType.builder(()-> 0.0).serialize(Codec.DOUBLE).build()
	);

	public static final Supplier<AttachmentType<Vec3>> LAST_LOOK_VECTOR = ATTACHMENT_TYPES.register(
			"last_look_vector",
			() -> AttachmentType.builder(() -> new Vec3(1,0,0)).serialize(Vec3.CODEC).build()
	);

	public static final Supplier<AttachmentType<Integer>> LOOKAROUND_COUNTDOWN = ATTACHMENT_TYPES.register(
			"lookaround_countdown",
			() -> AttachmentType.builder(()-> 10).serialize(Codec.INT).build()
	);

	public static void register(IEventBus modbus) {ATTACHMENT_TYPES.register(modbus);}
}
