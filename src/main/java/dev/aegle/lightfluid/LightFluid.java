package dev.aegle.lightfluid;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import dev.aegle.lightfluid.api.FluidBuilder;
import dev.aegle.lightfluid.api.FluidEntry;
import dev.aegle.lightfluid.api.FluidRegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * LightFluid - A powerful and easy-to-use fluid registration library for NeoForge 1.21.1
 * 
 * <p>This mod provides a simple API for other mod developers to register fluids without having to
 * manually create FluidType, Source Fluid, Flowing Fluid, Block, and Bucket for each fluid.</p>
 */
@Mod(LightFluid.MODID)
public class LightFluid {
    public static final String MODID = "lightfluid";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LightFluid(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        
        LOGGER.info("LightFluid initialized - Fluid registration library ready!");
    }
    
    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("LightFluid common setup complete");
    }
}
