package dev.aegle.lightfluid.api;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * A convenient wrapper containing all registered fluid-related objects.
 * This class encapsulates FluidType, Source Fluid, Flowing Fluid, Fluid Block, and Bucket Item.
 * 
 * @param <T> The FluidType
 * @param <S> The Source Fluid type
 * @param <F> The Flowing Fluid type
 */
public class FluidEntry<T extends FluidType, S extends Fluid, F extends FlowingFluid> {
    private final DeferredHolder<FluidType, T> fluidType;
    private final DeferredHolder<Fluid, S> source;
    private final DeferredHolder<Fluid, F> flowing;
    private final DeferredBlock<LiquidBlock> block;
    private final DeferredItem<BucketItem> bucket;
    
    public FluidEntry(
        DeferredHolder<FluidType, T> fluidType,
        DeferredHolder<Fluid, S> source,
        DeferredHolder<Fluid, F> flowing,
        DeferredBlock<LiquidBlock> block,
        DeferredItem<BucketItem> bucket
    ) {
        this.fluidType = fluidType;
        this.source = source;
        this.flowing = flowing;
        this.block = block;
        this.bucket = bucket;
    }
    
    /**
     * Get the FluidType
     */
    public DeferredHolder<FluidType, T> getFluidType() {
        return fluidType;
    }
    
    /**
     * Get the source (still) fluid
     */
    public DeferredHolder<Fluid, S> getSource() {
        return source;
    }
    
    /**
     * Get the flowing fluid
     */
    public DeferredHolder<Fluid, F> getFlowing() {
        return flowing;
    }
    
    /**
     * Get the fluid block
     */
    public DeferredBlock<LiquidBlock> getBlock() {
        return block;
    }
    
    /**
     * Get the bucket item
     */
    public DeferredItem<BucketItem> getBucket() {
        return bucket;
    }
}
