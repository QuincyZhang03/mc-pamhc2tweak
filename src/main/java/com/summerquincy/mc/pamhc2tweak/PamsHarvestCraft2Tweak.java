package com.summerquincy.mc.pamhc2tweak;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(PamsHarvestCraft2Tweak.MODID)
public class PamsHarvestCraft2Tweak {
    public static final String MODID = "pamhc2tweak";
    @SuppressWarnings("unused")

    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
   @SuppressWarnings("unused")
    public PamsHarvestCraft2Tweak(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
//        NeoForge.EVENT_BUS.register(this);
        modEventBus.register(CakeFoodFix.class);
    }


}
