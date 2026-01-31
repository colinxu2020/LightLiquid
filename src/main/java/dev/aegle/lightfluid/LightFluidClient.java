package dev.aegle.lightfluid;

import dev.aegle.lightfluid.api.FluidClientExtensions;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/**
 * Client-side initialization for LightFluid.
 * Registers client extensions for fluid rendering via RegisterClientExtensionsEvent.
 */
@Mod(value = LightFluid.MODID, dist = Dist.CLIENT)
public class LightFluidClient {
    public LightFluidClient(IEventBus modEventBus, ModContainer container) {
        // Register the client extensions event listener
        modEventBus.addListener(LightFluidClient::onRegisterClientExtensions);
        LightFluid.LOGGER.info("LightFluid client initialized");
    }
    
    /**
     * Register client extensions for fluids created with LightFluid API
     */
    private static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        FluidClientExtensions.onRegisterClientExtensions(event);
    }
}
