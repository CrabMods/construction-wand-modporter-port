package thetadev.constructionwand.basics;

import net.minecraft.resources.Identifier;
import thetadev.constructionwand.ConstructionWand;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;




public class ModStats {
    private static final DeferredRegister<Identifier> CUSTOM_STATS =
            DeferredRegister.create(Registries.CUSTOM_STAT, ConstructionWand.MODID);


    public static final Identifier USE_WAND = Identifier.fromNamespaceAndPath(ConstructionWand.MODID, "use_wand");

    static {
        CUSTOM_STATS.register("use_wand", () -> USE_WAND);
    }

    public static void register(IEventBus modEventBus) {
        CUSTOM_STATS.register(modEventBus);
    }

}
