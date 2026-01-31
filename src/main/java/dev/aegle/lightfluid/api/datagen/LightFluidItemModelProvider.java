package dev.aegle.lightfluid.api.datagen;

import dev.aegle.lightfluid.api.FluidEntry;
import dev.aegle.lightfluid.api.FluidRegistryHelper;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Base item model provider for bucket items registered with LightFluid.
 * Automatically generates bucket models for all fluids registered with the helper.
 * 
 * <p>Example usage:</p>
 * <pre>{@code
 * public class ModItemModelProvider extends LightFluidItemModelProvider {
 *     public ModItemModelProvider(PackOutput output, String modId, 
 *                                 FluidRegistryHelper helper, ExistingFileHelper existingFileHelper) {
 *         super(output, modId, helper, existingFileHelper);
 *     }
 *     
 *     @Override
 *     protected void registerModels() {
 *         // Bucket models are automatically generated!
 *         // Register your other item models here
 *     }
 * }
 * }</pre>
 */
public abstract class LightFluidItemModelProvider extends ItemModelProvider {
    protected final FluidRegistryHelper fluidHelper;
    
    public LightFluidItemModelProvider(PackOutput output, String modId, 
                                      FluidRegistryHelper fluidHelper, 
                                      ExistingFileHelper existingFileHelper) {
        super(output, modId, existingFileHelper);
        this.fluidHelper = fluidHelper;
    }
    
    @Override
    protected void registerModels() {
        // Automatically generate bucket models for all registered fluids
        for (FluidEntry<?, ?, ?> entry : fluidHelper.getRegisteredFluids()) {
            String bucketName = entry.getBucket().getId().getPath();
            // Use NeoForge's bucket item model - just need to parent to neoforge:item/bucket
            // The loader is handled automatically by NeoForge when the item is a BucketItem
            withExistingParent(bucketName, ResourceLocation.fromNamespaceAndPath("neoforge", "item/bucket"));
        }
        
        // Call the user's custom registration
        registerCustomModels();
    }
    
    /**
     * Override this to register additional custom item models.
     * Bucket models are automatically generated.
     */
    protected void registerCustomModels() {
        // Override in subclass if needed
    }
    
    /**
     * Manually create a bucket item model using NeoForge's bucket template.
     * Usually not needed as buckets are auto-generated.
     */
    protected ItemModelBuilder bucketItem(DeferredItem<?> bucket) {
        return withExistingParent(bucket.getId().getPath(), 
                                 ResourceLocation.fromNamespaceAndPath("neoforge", "item/bucket"));
    }
}
