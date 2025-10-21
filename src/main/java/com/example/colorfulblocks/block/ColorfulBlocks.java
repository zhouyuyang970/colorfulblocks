package com.example.colorfulblocks.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Material;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class ColorfulBlock extends Block {
    // 发光等级 (0-15)
    private final int lightLevel;
    
    public ColorfulBlock(Settings settings, int lightLevel) {
        super(settings);
        this.lightLevel = lightLevel;
    }
    
    // 创建一个默认的五彩方块构造函数
    public ColorfulBlock(int lightLevel) {
        super(Settings.of(Material.STONE)
                .strength(2.0f, 6.0f)
                .sound(BlockSoundGroup.GLASS)
                .requiresTool());
        this.lightLevel = lightLevel;
    }
    
    // 方块发光等级
    @Override
    public int getLuminance(BlockState state) {
        return lightLevel;
    }
    
    // 随机生成粒子效果
    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        super.randomDisplayTick(state, world, pos, random);
        
        if (random.nextInt(10) == 0) {
            world.addParticle(
                ParticleTypes.END_ROD,
                pos.getX() + random.nextDouble(),
                pos.getY() + random.nextDouble(),
                pos.getZ() + random.nextDouble(),
                0.0D, 0.0D, 0.0D
            );
        }
    }
}