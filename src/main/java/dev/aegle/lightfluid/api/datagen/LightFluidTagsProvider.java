package dev.aegle.lightfluid.api.datagen;

import java.util.concurrent.CompletableFuture;

import dev.aegle.lightfluid.api.FluidEntry;
import dev.aegle.lightfluid.api.FluidRegistryHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Base fluid tags provider for fluids registered with LightFluid.
 * Provides helper methods for easily tagging fluids.
 * 
 * <p>Example usage:</p>
 * <pre>{@code
 * public class ModFluidTagsProvider extends LightFluidTagsProvider {
 *     public ModFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, 
 *                                 String modId, FluidRegistryHelper helper, 
 *                                 ExistingFileHelper existingFileHelper) {
 *         super(output, lookupProvider, modId, helper, existingFileHelper);
 *     }
 *     
 *     @Override
 *     protected void addTags(HolderLookup.Provider provider) {
 *         // Add fluids to tags as needed
 *         addFluidToTag(ModFluids.MY_WATER_LIKE_FLUID, FluidTags.WATER);
 *         addFluidToTag(ModFluids.MY_HOT_FLUID, FluidTags.LAVA);
 *     }
 * }
 * }</pre>
 */
public abstract class LightFluidTagsProvider extends FluidTagsProvider {
    protected final String modId;
    protected final FluidRegistryHelper fluidHelper;
    
    public LightFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, 
                                  String modId, FluidRegistryHelper fluidHelper,
                                  ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, modId, existingFileHelper);
        this.modId = modId;
        this.fluidHelper = fluidHelper;
    }
    
    /**
     * Add both source and flowing fluids from a FluidEntry to a tag.
     */
    protected void addFluidToTag(FluidEntry<?, ?, ?> fluidEntry, TagKey<Fluid> tagKey) {
        tag(tagKey)
            .add(fluidEntry.getSource().getKey())
            .add(fluidEntry.getFlowing().getKey());
    }
    
    /**
     * Add fluids to the water tag (makes them behave like water)
     */
    protected void addToWaterTag(DeferredHolder<Fluid, ?>... fluids) {
        var tagBuilder = tag(FluidTags.WATER);
        for (var fluid : fluids) {
            tagBuilder.add(fluid.getKey());
        }
    }
    
    /**
     * Add fluids to the lava tag (makes them behave like lava)
     */
    protected void addToLavaTag(DeferredHolder<Fluid, ?>... fluids) {
        var tagBuilder = tag(FluidTags.LAVA);
        for (var fluid : fluids) {
            tagBuilder.add(fluid.getKey());
        }
    }
}
