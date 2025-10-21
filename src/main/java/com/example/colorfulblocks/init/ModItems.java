package com.example.colorfulblocks.init;

import com.example.colorfulblocks.ColorfulBlocks;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    // 这里可以添加其他物品，如果有的话
    
    // 注册物品的方法
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(ColorfulBlocks.MOD_ID, name), item);
    }
    
    // 注册所有物品
    public static void registerModItems() {
        ColorfulBlocks.LOGGER.info("Registering Mod Items for " + ColorfulBlocks.MOD_ID);
    }
}