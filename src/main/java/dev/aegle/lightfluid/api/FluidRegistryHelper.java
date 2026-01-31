package dev.aegle.lightfluid.api;

import java.util.function.Supplier;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * The main API class for LightFluid.
 * Provides a simple and powerful way to register fluids with all their components in one call.
 * 
 * <p><b>Usage Pattern (Best Practice):</b></p>
 * <pre>{@code
 * public class ModFluids {
 *     public static final FluidRegistryHelper HELPER = new FluidRegistryHelper("yourmodid");
 *     
 *     // Define fluids as public static final fields
 *     public static final FluidEntry<?, ?, ?> MY_FLUID = HELPER.registerFluid("my_fluid",
 *         FluidRegistryHelper.createBuilder("my_fluid",
 *             ResourceLocation.fromNamespaceAndPath("yourmodid", "block/my_fluid_still"),
 *             ResourceLocation.fromNamespaceAndPath("yourmodid", "block/my_fluid_flow"))
 *             .tintColor(0xFF00FF00)
 *             .lightLevel(10));
 *     
 *     // Call this from your mod constructor to trigger class loading
 *     public static void register(IEventBus bus) {
 *         HELPER.register(bus);
 *     }
 * }
 * }</pre>
 */
public class FluidRegistryHelper {
    private final String modId;
    private final DeferredRegister<FluidType> fluidTypes;
    private final DeferredRegister<Fluid> fluids;
    private final DeferredRegister.Blocks blocks;
    private final DeferredRegister.Items items;
    private IEventBus eventBus;
    private final java.util.List<FluidEntry<FluidType, BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>> registeredFluids = new java.util.ArrayList<>();
    
    /**
     * Create a new FluidRegistryHelper for your mod.
     * <p>Store this as a public static final field.</p>
     * 
     * @param modId Your mod's ID
     */
    public FluidRegistryHelper(String modId) {
        this.modId = modId;
        this.fluidTypes = DeferredRegister.create(net.neoforged.neoforge.registries.NeoForgeRegistries.Keys.FLUID_TYPES, modId);
        this.fluids = DeferredRegister.create(net.minecraft.core.registries.Registries.FLUID, modId);
        this.blocks = DeferredRegister.createBlocks(modId);
        this.items = DeferredRegister.createItems(modId);
    }
    
    /**
     * Register all deferred registers to the event bus.
     * <p>Call this in your mod's constructor or in a static register() method.</p>
     * 
     * @param eventBus Your mod's event bus
     */
    public void register(IEventBus eventBus) {
        if (this.eventBus != null) {
            throw new IllegalStateException("FluidRegistryHelper has already been registered!");
        }
        this.eventBus = eventBus;
        fluidTypes.register(eventBus);
        fluids.register(eventBus);
        blocks.register(eventBus);
        items.register(eventBus);
    }
    
    /**
     * Register a fluid with all its components (FluidType, Source, Flowing, Block, Bucket)
     * @param name The name of the fluid (will be used for all components)
     * @param builder The FluidBuilder with customization
     * @return A FluidEntry containing all registered components
     */
    public FluidEntry<FluidType, BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> registerFluid(String name, FluidBuilder builder) {
        return registerFluid(name, name, name, name, builder);
    }
    
    /**
     * Register a fluid with custom names for each component
     * @param fluidTypeName Name for the FluidType
     * @param fluidName Name for the source and flowing fluids
     * @param blockName Name for the fluid block
     * @param bucketName Name for the bucket item
     * @param builder The FluidBuilder with customization
     * @return A FluidEntry containing all registered components
     */
    public FluidEntry<FluidType, BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> registerFluid(
            String fluidTypeName, 
            String fluidName, 
            String blockName, 
            String bucketName, 
            FluidBuilder builder) {
        
        // Register FluidType
        DeferredHolder<FluidType, FluidType> fluidType = fluidTypes.register(fluidTypeName, () -> {
            FluidType.Properties properties = FluidType.Properties.create()
                .descriptionId(builder.getDescriptionId())
                .sound(SoundActions.BUCKET_FILL, builder.getFillSound().get())
                .sound(SoundActions.BUCKET_EMPTY, builder.getEmptySound().get())
                .sound(SoundActions.FLUID_VAPORIZE, builder.getVaporizeSound().get())
                .canConvertToSource(builder.canConvertToSource())
                .canDrown(builder.canDrown())
                .canExtinguish(builder.canExtinguish())
                .canHydrate(builder.canHydrate())
                .canPushEntity(builder.canPushEntity())
                .canSwim(builder.canSwim())
                .supportsBoating(builder.supportsBoating())
                .lightLevel(builder.getLightLevel())
                .density(builder.getDensity())
                .temperature(builder.getTemperature())
                .viscosity(builder.getViscosity())
                .motionScale(builder.getMotionScale());
            
            // Apply custom FluidType properties
            builder.getFluidTypeCustomizer().accept(properties);
            
            return new FluidType(properties);
        });
        
        // Store client extensions for registration in the event
        FluidClientExtensions.register(fluidType, builder);
        
        // Create suppliers for fluid properties
        Supplier<FlowingFluid> sourceSupplier = () -> null; // Will be set after registration
        Supplier<FlowingFluid> flowingSupplier = () -> null; // Will be set after registration
        Supplier<LiquidBlock> blockSupplier = () -> null; // Will be set after registration
        Supplier<Item> bucketSupplier = () -> null; // Will be set after registration
        
        // Register Source Fluid
        DeferredHolder<Fluid, BaseFlowingFluid.Source> source = fluids.register(fluidName, 
            () -> new BaseFlowingFluid.Source(makeFluidProperties(
                fluidType, sourceSupplier, flowingSupplier, blockSupplier, bucketSupplier, builder)));
        
        // Register Flowing Fluid
        DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing = fluids.register(fluidName + "_flowing",
            () -> new BaseFlowingFluid.Flowing(makeFluidProperties(
                fluidType, sourceSupplier, flowingSupplier, blockSupplier, bucketSupplier, builder)));
        
        // Register Fluid Block
        DeferredBlock<LiquidBlock> block = blocks.register(blockName, () -> {
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
                .noLootTable()
                .liquid()
                .replaceable()
                .strength(100.0F)
                .lightLevel(state -> builder.getLightLevel())
                .explosionResistance(builder.getExplosionResistance());
            
            // Apply custom block properties
            builder.getBlockProperties().accept(properties);
            
            return new LiquidBlock(source.get(), properties);
        });
        
        // Register Bucket Item
        DeferredItem<BucketItem> bucket = items.register(bucketName + "_bucket", () -> {
            Item.Properties properties = new Item.Properties()
                .craftRemainder(Items.BUCKET)
                .stacksTo(1)
                .rarity(builder.getBucketRarity());
            
            // Apply custom bucket properties
            builder.getBucketProperties().accept(properties);
            
            return new BucketItem(source.get(), properties);
        });
        
        FluidEntry<FluidType, BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> entry = 
            new FluidEntry<>(fluidType, source, flowing, block, bucket);
        registeredFluids.add(entry);
        return entry;
    }
    
    /**
     * Get all registered fluids (useful for datagen)
     */
    public java.util.List<FluidEntry<FluidType, BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>> getRegisteredFluids() {
        return java.util.Collections.unmodifiableList(registeredFluids);
    }
    
    /**
     * Create a FluidBuilder with default water-like textures
     * This is a convenience method when you want to quickly test with default textures
     */
    public static FluidBuilder createBuilder(String name) {
        return new FluidBuilder(name,
            ResourceLocation.withDefaultNamespace("block/water_still"),
            ResourceLocation.withDefaultNamespace("block/water_flow"));
    }
    
    /**
     * Create a FluidBuilder with custom textures
     */
    public static FluidBuilder createBuilder(String name, ResourceLocation stillTexture, ResourceLocation flowingTexture) {
        return new FluidBuilder(name, stillTexture, flowingTexture);
    }
    
    private BaseFlowingFluid.Properties makeFluidProperties(
            Supplier<FluidType> fluidType,
            Supplier<FlowingFluid> source,
            Supplier<FlowingFluid> flowing,
            Supplier<LiquidBlock> block,
            Supplier<Item> bucket,
            FluidBuilder builder) {
        
        BaseFlowingFluid.Properties properties = new BaseFlowingFluid.Properties(
            fluidType, source, flowing)
            .block(block)
            .bucket(bucket);
        
        return properties;
    }
    
    /**
     * Get the FluidType register (for advanced usage)
     */
    public DeferredRegister<FluidType> getFluidTypeRegister() {
        return fluidTypes;
    }
    
    /**
     * Get the Fluid register (for advanced usage)
     */
    public DeferredRegister<Fluid> getFluidRegister() {
        return fluids;
    }
    
    /**
     * Get the Block register (for advanced usage)
     */
    public DeferredRegister.Blocks getBlockRegister() {
        return blocks;
    }
    
    /**
     * Get the Item register (for advanced usage)
     */
    public DeferredRegister.Items getItemRegister() {
        return items;
    }
    
    /**
     * Get the mod ID
     */
    public String getModId() {
        return modId;
    }
}
