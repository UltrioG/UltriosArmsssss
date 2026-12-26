package sex.ultrio.armsssss;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import sex.ultrio.armsssss.registry.AttachmentTypeRegistry;
import sex.ultrio.armsssss.registry.CreativeTabRegistry;
import sex.ultrio.armsssss.registry.ItemRegistry;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(UltriosArmsssss.MODID)
public class UltriosArmsssss {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "ultriosarmsssss";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public UltriosArmsssss(IEventBus modEventBus, ModContainer modContainer) {
        ItemRegistry.register(modEventBus);
        CreativeTabRegistry.register(modEventBus);
        AttachmentTypeRegistry.register(modEventBus);
    }
}
