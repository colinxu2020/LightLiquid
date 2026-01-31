package dev.aegle.lightfluid.api;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Internal class for managing fluid client extensions.
 * Stores builder data and registers client extensions via event.
 */
public class FluidClientExtensions {
    private static final Map<DeferredHolder<FluidType, FluidType>, FluidBuilder> PENDING_REGISTRATIONS = new HashMap<>();
    
    /**
     * Store a fluid builder for later client extension registration
     */
    public static void register(DeferredHolder<FluidType, FluidType> fluidType, FluidBuilder builder) {
        PENDING_REGISTRATIONS.put(fluidType, builder);
    }
    
    /**
     * Register all client extensions via the event
     * This should be called in response to RegisterClientExtensionsEvent
     */
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        PENDING_REGISTRATIONS.forEach((fluidType, builder) -> {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return builder.getStillTexture();
                }
                
                @Override
                public ResourceLocation getFlowingTexture() {
                    return builder.getFlowingTexture();
                }
                
                @Override
                public ResourceLocation getOverlayTexture() {
                    return builder.getOverlayTexture() != null 
                        ? builder.getOverlayTexture() 
                        : IClientFluidTypeExtensions.super.getOverlayTexture();
                }
                
                @Override
                public int getTintColor() {
                    return builder.getTintColor();
                }
                
                @Override
                public org.joml.Vector3f modifyFogColor(net.minecraft.client.Camera camera, float partialTick, 
                        net.minecraft.client.multiplayer.ClientLevel level, int renderDistance, float darkenWorldAmount,
                        org.joml.Vector3f fluidFogColor) {
                    return builder.getFogColor();
                }
            }, fluidType.value());
        });
    }
}
