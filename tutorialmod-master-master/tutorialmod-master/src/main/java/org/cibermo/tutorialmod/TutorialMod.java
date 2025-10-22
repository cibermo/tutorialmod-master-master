package org.cibermo.tutorialmod;

import net.fabricmc.api.ModInitializer;
import org.cibermo.tutorialmod.block.ModBlocks;
import org.cibermo.tutorialmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
    public static final String MOD_ID = "tutorialmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.registerModBlocks();
    }
}




