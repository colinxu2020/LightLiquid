package dev.aegle.lightfluid.examples;

import dev.aegle.lightfluid.api.FluidBuilder;
import dev.aegle.lightfluid.api.FluidEntry;
import dev.aegle.lightfluid.api.FluidRegistryHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;

/**
 * Example class showing how to use LightFluid API with NeoForge 1.21.1 best practices.
 * 
 * This demonstrates the recommended pattern:
 * 1. Create a FluidRegistryHelper as a public static final field
 * 2. Register fluids as public static final fields
 * 3. Provide a static register() method that calls HELPER.register(bus)
 * 4. Call YourFluids.register(modEventBus) from your mod constructor
 */
public class ExampleFluids {
    // Step 1: Create the helper
    public static final FluidRegistryHelper HELPER = new FluidRegistryHelper("examplemod");
    
    // Step 2: Register all fluids as public static final fields
    // These will be initialized when the class is loaded
    
    /**
     * Example 1: Simple water-like fluid
     */
    public static final FluidEntry<?, ?, ?> SIMPLE_FLUID = HELPER.registerFluid("simple_fluid",
        FluidRegistryHelper.createBuilder("simple_fluid",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/simple_fluid_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/simple_fluid_flow")));
    
    /**
     * Example 2: Lava-like hot fluid
     */
    public static final FluidEntry<?, ?, ?> MOLTEN_METAL = HELPER.registerFluid("molten_metal",
        FluidRegistryHelper.createBuilder("molten_metal",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/molten_metal_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/molten_metal_flow"))
            .lightLevel(15)                         // Fully glowing
            .density(3000)                          // Heavy like lava
            .temperature(1300)                      // 1300K (about 1027°C)
            .viscosity(6000)                        // Very thick, flows slowly
            .tintColor(0xFFFF6600)                 // Orange-red color
            .fogColor(255, 102, 0)                 // Orange fog
            .canSwim(false)                         // Cannot swim
            .canDrown(true)                         // Drowns entities
            .canExtinguish(false)                   // Cannot extinguish fire
            .bucketRarity(Rarity.RARE)             // Rare bucket
            .explosionResistance(1000.0F)          // High explosion resistance
            .dripParticle(() -> ParticleTypes.LAVA)); // Lava drip particles
    
    /**
     * Example 3: Gaseous fluid that floats upward
     */
    public static final FluidEntry<?, ?, ?> MAGIC_GAS = HELPER.registerFluid("magic_gas",
        FluidRegistryHelper.createBuilder("magic_gas",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/magic_gas_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/magic_gas_flow"))
            .density(-100)                          // Negative density = floats up!
            .viscosity(100)                         // Very thin
            .lightLevel(10)                         // Glowing
            .temperature(250)                       // Cool
            .tintColor(0x8000FF00)                 // Semi-transparent green
            .fogColor(0, 255, 0)                   // Green fog
            .canDrown(false)                        // Cannot drown
            .supportsBoating(false)                 // Cannot boat
            .motionScale(0.05));                    // Fast movement
    
    /**
     * Example 4: Infinite source fluid (like water)
     */
    public static final FluidEntry<?, ?, ?> ETERNAL_WATER = HELPER.registerFluid("eternal_water",
        FluidRegistryHelper.createBuilder("eternal_water",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/eternal_water_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/eternal_water_flow"))
            .canConvertToSource(true)               // Can form infinite source!
            .canHydrate(true)                       // Can hydrate farmland
            .canExtinguish(true)                    // Can extinguish fire
            .density(1000)                          // Standard water density
            .viscosity(1000)                        // Standard water viscosity
            .temperature(300));                     // Room temperature
    
    /**
     * Example 5: Custom properties fluid
     */
    public static final FluidEntry<?, ?, ?> CUSTOM_FLUID = HELPER.registerFluid("custom_fluid",
        FluidRegistryHelper.createBuilder("custom_fluid",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/custom_fluid_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/custom_fluid_flow"))
            // Custom block properties
            .blockProperties(props -> props
                .strength(50.0F)                    // Custom hardness
                .noOcclusion()                      // Not a full block
                .lightLevel(state -> 8))            // Dynamic light level
            // Custom bucket properties
            .bucketProperties(props -> props
                .fireResistant()                    // Fire resistant
                .rarity(Rarity.EPIC)               // Epic rarity
                .stacksTo(16))                      // Can stack to 16!
            // Advanced FluidType customization
            .customizeFluidType(props -> props
                .canPushEntity(false)));            // Cannot push entities
    
    /**
     * Example 6: Honey-like fluid with custom sounds
     */
    public static final FluidEntry<?, ?, ?> HONEY_FLUID = HELPER.registerFluid("honey_fluid",
        FluidRegistryHelper.createBuilder("honey_fluid",
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/honey_fluid_still"),
            ResourceLocation.fromNamespaceAndPath("examplemod", "block/honey_fluid_flow"))
            .viscosity(8000)                        // Very thick
            .density(1400)                          // Heavier than water
            .fillSound(() -> SoundEvents.BOTTLE_FILL) // Bottle fill sound
            .emptySound(() -> SoundEvents.BOTTLE_EMPTY) // Bottle empty sound
            .tintColor(0xFFFFA500));               // Orange-yellow color
    
    // Step 3: Provide a static register() method
    /**
     * Call this method from your mod constructor to trigger class loading
     * and register all deferred registers.
     * 
     * Example:
     * <pre>{@code
     * @Mod("examplemod")
     * public class ExampleMod {
     *     public ExampleMod(IEventBus modEventBus) {
     *         ExampleFluids.register(modEventBus);
     *     }
     * }
     * }</pre>
     */
    public static void register(IEventBus bus) {
        HELPER.register(bus);
    }
}
