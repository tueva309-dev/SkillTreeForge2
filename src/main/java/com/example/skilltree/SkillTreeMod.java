package com.example.skilltree;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.MinecraftForge;

@Mod(SkillTreeMod.MODID)
public class SkillTreeMod {
    public static final String MODID = "skilltree";
    public SkillTreeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        Network.register();
        MinecraftForge.EVENT_BUS.register(new SkillEffects());
    }
}
