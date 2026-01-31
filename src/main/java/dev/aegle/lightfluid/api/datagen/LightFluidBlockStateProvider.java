package dev.aegle.lightfluid.api.datagen;

import dev.aegle.lightfluid.api.FluidRegistryHelper;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * Base block state provider for fluid blocks registered with LightFluid.
 * Automatically handles all fluid blocks registered with the helper.
 * Fluid blocks don't need explicit blockstate/model files as they use the fluid renderer.
 * 
 * <p>Example usage:</p>
 * <pre>{@code
 * public class ModBlockStateProvider extends LightFluidBlockStateProvider {
 *     public ModBlockStateProvider(PackOutput output, String modId, 
 *                                  FluidRegistryHelper helper, ExistingFileHelper exFileHelper) {
 *         super(output, modId, helper, exFileHelper);
 *     }
 *     
 *     @Override
 *     protected void registerStatesAndModels() {
 *         // Fluid blocks are automatically handled!
 *         // Register your other blocks here
 *         registerCustomBlockStates();
 *     }
 * }
 * }</pre>
 */
public abstract class LightFluidBlockStateProvider extends BlockStateProvider {
    protected final FluidRegistryHelper fluidHelper;
    
    public LightFluidBlockStateProvider(PackOutput output, String modId, 
                                       FluidRegistryHelper fluidHelper,
                                       ExistingFileHelper exFileHelper) {
        super(output, modId, exFileHelper);
        this.fluidHelper = fluidHelper;
    }
    
    @Override
    protected void registerStatesAndModels() {
        // Fluid blocks automatically use the fluid renderer - no explicit models needed
        // They are handled by the game's fluid rendering system
        
        // Call the user's custom registration
        registerCustomBlockStates();
    }
    
    /**
     * Override this to register custom block states for non-fluid blocks.
     * Fluid blocks are automatically handled.
     */
    protected void registerCustomBlockStates() {
        // Override in subclass if needed
    }
}
