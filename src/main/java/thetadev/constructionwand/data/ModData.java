package thetadev.constructionwand.data;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.server.packs.resources.ResourceManager;
import net.neoforged.neoforge.data.event.GatherDataEvent.Client;
import net.minecraft.core.HolderLookup;


public class ModData
{
    public static void gatherData(Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ResourceManager fileHelper = event.getResourceManager(net.minecraft.server.packs.PackType.CLIENT_RESOURCES);

        if(true) {
            generator.addProvider(true, thetadev.constructionwand.data.RecipeGenerator.modporterRunner(packOutput, event.getLookupProvider()));
        }

        if(true) {
            generator.addProvider(true, new ItemModelGenerator(packOutput, fileHelper));
        }
    }
}
