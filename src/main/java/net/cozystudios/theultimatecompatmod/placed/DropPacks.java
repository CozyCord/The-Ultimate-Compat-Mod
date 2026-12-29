package net.cozystudios.theultimatecompatmod.placed;

import net.cozystudios.theultimatecompatmod.TheUltimateCompatMod;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class DropPacks {

    private static final String[][] PACKS = {
            {"alcocraftplus", "brewery"},
            {"beachparty", "biomeswevegone"},
            {"biomeswevegone", "meadow"},
            {"biomeswevegone", "natures_spirit"},
            {"clutter", "biomeswevegone"},
            {"clutter", "brewery"},
            {"farm_and_charm", "farmersdelight"},
            {"natures_spirit", "biomeswevegone"},
            {"regions_unexplored", "biomeswevegone"},
            {"regions_unexplored", "meadow"},
            {"regions_unexplored", "natures_spirit"}
    };

    private DropPacks() {}

    public static void register() {
        FabricLoader loader = FabricLoader.getInstance();
        ModContainer container = loader.getModContainer(TheUltimateCompatMod.MOD_ID).orElseThrow();
        for (String[] pack : PACKS) {
            if (!loader.isModLoaded(pack[0]) || !loader.isModLoaded(pack[1])) continue;
            ResourceManagerHelper.registerBuiltinResourcePack(
                    new Identifier(TheUltimateCompatMod.MOD_ID, pack[0] + "_to_" + pack[1]),
                    container,
                    Text.literal("The Ultimate Compat Mod"),
                    ResourcePackActivationType.ALWAYS_ENABLED);
        }
    }
}
