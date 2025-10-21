package com.example.colorfulblocks.init;

import com.example.colorfulblocks.ColorfulBlocks;
import com.example.colorfulblocks.block.ColorfulBlock;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class ModBlocks {
    // 为每种染料颜色创建一个五彩方块
    public static final Block RED_COLORFUL_BLOCK = registerBlock(
        "red_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block ORANGE_COLORFUL_BLOCK = registerBlock(
        "orange_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block YELLOW_COLORFUL_BLOCK = registerBlock(
        "yellow_colorful_block", 
        new ColorfulBlock(15),  // 黄色亮度最高
        new FabricItemSettings()
    );
    
    public static final Block LIME_COLORFUL_BLOCK = registerBlock(
        "lime_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block GREEN_COLORFUL_BLOCK = registerBlock(
        "green_colorful_block", 
        new ColorfulBlock(8), 
        new FabricItemSettings()
    );
    
    public static final Block CYAN_COLORFUL_BLOCK = registerBlock(
        "cyan_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block LIGHT_BLUE_COLORFUL_BLOCK = registerBlock(
        "light_blue_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block BLUE_COLORFUL_BLOCK = registerBlock(
        "blue_colorful_block", 
        new ColorfulBlock(7), 
        new FabricItemSettings()
    );
    
    public static final Block PURPLE_COLORFUL_BLOCK = registerBlock(
        "purple_colorful_block", 
        new ColorfulBlock(9), 
        new FabricItemSettings()
    );
    
    public static final Block MAGENTA_COLORFUL_BLOCK = registerBlock(
        "magenta_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block PINK_COLORFUL_BLOCK = registerBlock(
        "pink_colorful_block", 
        new ColorfulBlock(10), 
        new FabricItemSettings()
    );
    
    public static final Block BROWN_COLORFUL_BLOCK = registerBlock(
        "brown_colorful_block", 
        new ColorfulBlock(3), 
        new FabricItemSettings()
    );
    
    public static final Block BLACK_COLORFUL_BLOCK = registerBlock(
        "black_colorful_block", 
        new ColorfulBlock(1), 
        new FabricItemSettings()
    );
    
    public static final Block GRAY_COLORFUL_BLOCK = registerBlock(
        "gray_colorful_block", 
        new ColorfulBlock(5), 
        new FabricItemSettings()
    );
    
    public static final Block LIGHT_GRAY_COLORFUL_BLOCK = registerBlock(
        "light_gray_colorful_block", 
        new ColorfulBlock(7), 
        new FabricItemSettings()
    );
    
    public static final Block WHITE_COLORFUL_BLOCK = registerBlock(
        "white_colorful_block", 
        new ColorfulBlock(14),  // 白色亮度较高
        new FabricItemSettings()
    );
    
    // 注册方块的方法
    private static Block registerBlock(String name, Block block, Item.Settings settings) {
        registerBlockItem(name, block, settings);
        return Registry.register(Registries.BLOCK, new Identifier(ColorfulBlocks.MOD_ID, name), block);
    }
    
    // 注册方块物品的方法
    private static Item registerBlockItem(String name, Block block, Item.Settings settings) {
        return Registry.register(Registries.ITEM, new Identifier(ColorfulBlocks.MOD_ID, name), 
                new BlockItem(block, settings));
    }
    
    // 注册所有方块
    public static void registerModBlocks() {
        ColorfulBlocks.LOGGER.info("Registering Mod Blocks for " + ColorfulBlocks.MOD_ID);
    }
}