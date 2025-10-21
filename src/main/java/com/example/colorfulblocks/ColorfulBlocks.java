package com.example.colorfulblocks;

import com.example.colorfulblocks.init.ModBlocks;
import com.example.colorfulblocks.init.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColorfulBlocks implements ModInitializer {
    public static final String MOD_ID = "colorfulblocks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Colorful Blocks mod!");
        
        // 初始化方块和物品
        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
    }
}