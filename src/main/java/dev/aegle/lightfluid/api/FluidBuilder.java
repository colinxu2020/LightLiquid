package dev.aegle.lightfluid.api;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.fluids.FluidType;
import org.joml.Vector3f;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * A powerful and highly customizable builder for fluid registration.
 * Provides a fluent API to configure all aspects of a fluid including its type, block, bucket, and rendering.
 */
public class FluidBuilder {
    private final String name;
    private final ResourceLocation stillTexture;
    private final ResourceLocation flowingTexture;
    
    // FluidType properties
    private String descriptionId;
    private Supplier<SoundEvent> fillSound = () -> SoundEvents.BUCKET_FILL;
    private Supplier<SoundEvent> emptySound = () -> SoundEvents.BUCKET_EMPTY;
    private Supplier<SoundEvent> vaporizeSound = () -> SoundEvents.FIRE_EXTINGUISH;
    private boolean canConvertToSource = false;
    private boolean canDrown = true;
    private boolean canExtinguish = true;
    private boolean canHydrate = false;
    private boolean canPushEntity = true;
    private boolean canSwim = true;
    private boolean supportsBoating = true;
    private int lightLevel = 0;
    private int density = 1000;
    private int temperature = 300;
    private int viscosity = 1000;
    private double motionScale = 0.014;
    private Supplier<ParticleOptions> dripParticle = () -> ParticleTypes.DRIPPING_WATER;
    
    // Client rendering properties
    private ResourceLocation overlayTexture;
    private int tintColor = 0xFFFFFFFF;
    private Vector3f fogColor = new Vector3f(224F / 255F, 56F / 255F, 208F / 255F);
    
    // Block properties
    private float explosionResistance = 100.0F;
    private Consumer<BlockBehaviour.Properties> blockProperties = props -> {};
    
    // Bucket properties
    private Rarity bucketRarity = Rarity.COMMON;
    private Consumer<Item.Properties> bucketProperties = props -> {};
    
    // FluidType customization
    private Consumer<FluidType.Properties> fluidTypeCustomizer = props -> {};
    
    public FluidBuilder(String name, ResourceLocation stillTexture, ResourceLocation flowingTexture) {
        this.name = name;
        this.stillTexture = stillTexture;
        this.flowingTexture = flowingTexture;
    }
    
    /**
     * Set custom description ID for translation
     */
    public FluidBuilder descriptionId(String descriptionId) {
        this.descriptionId = descriptionId;
        return this;
    }
    
    /**
     * Set the sound when filling a container with fluid
     */
    public FluidBuilder fillSound(Supplier<SoundEvent> fillSound) {
        this.fillSound = fillSound;
        return this;
    }
    
    /**
     * Set the sound when emptying a container of fluid
     */
    public FluidBuilder emptySound(Supplier<SoundEvent> emptySound) {
        this.emptySound = emptySound;
        return this;
    }
    
    /**
     * Set the sound when fluid vaporizes
     */
    public FluidBuilder vaporizeSound(Supplier<SoundEvent> vaporizeSound) {
        this.vaporizeSound = vaporizeSound;
        return this;
    }
    
    /**
     * Set whether this fluid can create source blocks (like water)
     */
    public FluidBuilder canConvertToSource(boolean canConvertToSource) {
        this.canConvertToSource = canConvertToSource;
        return this;
    }
    
    /**
     * Set whether entities can drown in this fluid
     */
    public FluidBuilder canDrown(boolean canDrown) {
        this.canDrown = canDrown;
        return this;
    }
    
    /**
     * Set whether this fluid can extinguish fire
     */
    public FluidBuilder canExtinguish(boolean canExtinguish) {
        this.canExtinguish = canExtinguish;
        return this;
    }
    
    /**
     * Set whether this fluid can hydrate farmland
     */
    public FluidBuilder canHydrate(boolean canHydrate) {
        this.canHydrate = canHydrate;
        return this;
    }
    
    /**
     * Set whether this fluid can push entities
     */
    public FluidBuilder canPushEntity(boolean canPushEntity) {
        this.canPushEntity = canPushEntity;
        return this;
    }
    
    /**
     * Set whether entities can swim in this fluid
     */
    public FluidBuilder canSwim(boolean canSwim) {
        this.canSwim = canSwim;
        return this;
    }
    
    /**
     * Set whether boats can be used on this fluid
     */
    public FluidBuilder supportsBoating(boolean supportsBoating) {
        this.supportsBoating = supportsBoating;
        return this;
    }
    
    /**
     * Set the light level emitted by this fluid (0-15)
     */
    public FluidBuilder lightLevel(int lightLevel) {
        this.lightLevel = lightLevel;
        return this;
    }
    
    /**
     * Set the density of the fluid (negative for gases that float upward)
     * Water is 1000, lava is 3000
     */
    public FluidBuilder density(int density) {
        this.density = density;
        return this;
    }
    
    /**
     * Set the temperature of the fluid in Kelvin
     * Water is 300K, lava is 1300K
     */
    public FluidBuilder temperature(int temperature) {
        this.temperature = temperature;
        return this;
    }
    
    /**
     * Set the viscosity (thickness) of the fluid
     * Water is 1000, lava is 6000
     */
    public FluidBuilder viscosity(int viscosity) {
        this.viscosity = viscosity;
        return this;
    }
    
    /**
     * Set the motion scale (affects entity movement speed)
     */
    public FluidBuilder motionScale(double motionScale) {
        this.motionScale = motionScale;
        return this;
    }
    
    /**
     * Set the drip particle for this fluid
     */
    public FluidBuilder dripParticle(Supplier<ParticleOptions> dripParticle) {
        this.dripParticle = dripParticle;
        return this;
    }
    
    /**
     * Set the overlay texture (shown when camera is inside the fluid)
     */
    public FluidBuilder overlayTexture(ResourceLocation overlayTexture) {
        this.overlayTexture = overlayTexture;
        return this;
    }
    
    /**
     * Set the tint color of the fluid in ARGB format
     */
    public FluidBuilder tintColor(int tintColor) {
        this.tintColor = tintColor;
        return this;
    }
    
    /**
     * Set the fog color when camera is inside the fluid (RGB, values 0-1)
     */
    public FluidBuilder fogColor(float r, float g, float b) {
        this.fogColor = new Vector3f(r, g, b);
        return this;
    }
    
    /**
     * Set the fog color when camera is inside the fluid (RGB, values 0-255)
     */
    public FluidBuilder fogColor(int r, int g, int b) {
        this.fogColor = new Vector3f(r / 255F, g / 255F, b / 255F);
        return this;
    }
    
    /**
     * Set the explosion resistance of the fluid block
     */
    public FluidBuilder explosionResistance(float explosionResistance) {
        this.explosionResistance = explosionResistance;
        return this;
    }
    
    /**
     * Customize the fluid block properties
     */
    public FluidBuilder blockProperties(Consumer<BlockBehaviour.Properties> blockProperties) {
        this.blockProperties = blockProperties;
        return this;
    }
    
    /**
     * Set the rarity of the bucket item
     */
    public FluidBuilder bucketRarity(Rarity bucketRarity) {
        this.bucketRarity = bucketRarity;
        return this;
    }
    
    /**
     * Customize the bucket item properties
     */
    public FluidBuilder bucketProperties(Consumer<Item.Properties> bucketProperties) {
        this.bucketProperties = bucketProperties;
        return this;
    }
    
    /**
     * Advanced: Directly customize FluidType.Properties
     */
    public FluidBuilder customizeFluidType(Consumer<FluidType.Properties> customizer) {
        this.fluidTypeCustomizer = customizer;
        return this;
    }
    
    // Getters for internal use
    public String getName() {
        return name;
    }
    
    public ResourceLocation getStillTexture() {
        return stillTexture;
    }
    
    public ResourceLocation getFlowingTexture() {
        return flowingTexture;
    }
    
    public String getDescriptionId() {
        return descriptionId != null ? descriptionId : "fluid." + name.replace(':', '.');
    }
    
    public Supplier<SoundEvent> getFillSound() {
        return fillSound;
    }
    
    public Supplier<SoundEvent> getEmptySound() {
        return emptySound;
    }
    
    public Supplier<SoundEvent> getVaporizeSound() {
        return vaporizeSound;
    }
    
    public boolean canConvertToSource() {
        return canConvertToSource;
    }
    
    public boolean canDrown() {
        return canDrown;
    }
    
    public boolean canExtinguish() {
        return canExtinguish;
    }
    
    public boolean canHydrate() {
        return canHydrate;
    }
    
    public boolean canPushEntity() {
        return canPushEntity;
    }
    
    public boolean canSwim() {
        return canSwim;
    }
    
    public boolean supportsBoating() {
        return supportsBoating;
    }
    
    public int getLightLevel() {
        return lightLevel;
    }
    
    public int getDensity() {
        return density;
    }
    
    public int getTemperature() {
        return temperature;
    }
    
    public int getViscosity() {
        return viscosity;
    }
    
    public double getMotionScale() {
        return motionScale;
    }
    
    public Supplier<ParticleOptions> getDripParticle() {
        return dripParticle;
    }
    
    public ResourceLocation getOverlayTexture() {
        return overlayTexture;
    }
    
    public int getTintColor() {
        return tintColor;
    }
    
    public Vector3f getFogColor() {
        return fogColor;
    }
    
    public float getExplosionResistance() {
        return explosionResistance;
    }
    
    public Consumer<BlockBehaviour.Properties> getBlockProperties() {
        return blockProperties;
    }
    
    public Rarity getBucketRarity() {
        return bucketRarity;
    }
    
    public Consumer<Item.Properties> getBucketProperties() {
        return bucketProperties;
    }
    
    public Consumer<FluidType.Properties> getFluidTypeCustomizer() {
        return fluidTypeCustomizer;
    }
}
