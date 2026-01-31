# LightFluid - 轻量级流体注册库

**LightFluid** 是一个专为 NeoForge 1.21.1 开发的流体注册库，旨在极大简化流体注册过程。

## 🌟 特性

- **极简 API**：一行代码注册完整的流体系统（FluidType + Source Fluid + Flowing Fluid + Block + Bucket）
- **高度可定制**：支持所有流体属性的细粒度控制，30+ 可配置属性
- **Builder 模式**：流畅的 API 设计，易于使用
- **自动 Datagen**：内置 datagen 基类，自动生成流体标签、方块状态和物品模型
- **现代化实践**：遵循 NeoForge 1.21.1 最佳实践（RegisterClientExtensionsEvent, 静态字段模式）
- **零依赖**：仅依赖 NeoForge，无额外依赖
- **完整文档**：代码内置详细的 JavaDoc 和使用示例

## 🚀 Quick Start

### Basic Usage

```java
// In your fluids class:
public class MyFluids {
    // 1. Create helper as public static final field
    public static final FluidRegistryHelper HELPER = new FluidRegistryHelper("yourmodid");
    
    // 2. Register fluids as public static final fields
    public static final FluidEntry<?, ?, ?> MY_FLUID = HELPER.registerFluid("my_fluid",
        FluidRegistryHelper.createBuilder("my_fluid",
            ResourceLocation.fromNamespaceAndPath("yourmodid", "block/my_fluid_still"),
            ResourceLocation.fromNamespaceAndPath("yourmodid", "block/my_fluid_flow")));
    
    // 3. Provide register() method
    public static void register(IEventBus bus) {
        HELPER.register(bus);
    }
}

// In your mod class:
@Mod("yourmodid")
public class YourMod {
    public YourMod(IEventBus modEventBus) {
        MyFluids.register(modEventBus);  // Register all fluids
    }
}

// Access components:
FluidType fluidType = MyFluids.MY_FLUID.getFluidType();
Supplier<? extends FlowingFluid> source = MyFluids.MY_FLUID.getSourceFluid();
Block block = MyFluids.MY_FLUID.getBlock().get();
Item bucket = MyFluids.MY_FLUID.getBucket().get();
```

### Advanced Usage

```java
public static final FluidEntry<?, ?, ?> MOLTEN_METAL = HELPER.registerFluid("molten_metal",
    FluidRegistryHelper.createBuilder("molten_metal",
        ResourceLocation.fromNamespaceAndPath("yourmodid", "block/molten_metal_still"),
        ResourceLocation.fromNamespaceAndPath("yourmodid", "block/molten_metal_flow"))
        .lightLevel(15)                    // Fully glowing
        .density(3000)                     // Heavy like lava
        .temperature(1300)                 // 1300K (hot!)
        .viscosity(6000)                   // Very thick
        .tintColor(0xFFFF6600)            // Orange-red color
        .canSwim(false)                    // Cannot swim in this
        .canDrown(true)                    // Drowns entities
        .canExtinguish(false)              // Cannot extinguish fire
        .bucketRarity(Rarity.RARE));      // Rare bucket item
```

[更多示例代码](docs/examples/) 也有提供。

## 📊 Datagen 支持

LightFluid 提供了三个基类来简化数据生成：

### 1. 流体标签生成器

```java
public class MyFluidTagsProvider extends LightFluidTagsProvider {
    public MyFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               FluidRegistryHelper helper, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, "yourmodid", lookupProvider, helper, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // 使用简化方法自动添加源流体和流动流体
        addFluidToTag(ModFluids.MAGIC_WATER, FluidTags.WATER);
        addFluidToTag(ModFluids.MOLTEN_METAL, FluidTags.LAVA);
    }
}
```

### 2. 方块状态生成器

```java
public class MyBlockStateProvider extends LightFluidBlockStateProvider {
    public MyBlockStateProvider(PackOutput output, String modId, 
                               FluidRegistryHelper helper, ExistingFileHelper exFileHelper) {
        super(output, modId, helper, exFileHelper);
    }

    @Override
    protected void registerCustomBlockStates() {
        // 流体方块自动处理！
        // 在这里注册其他非流体方块
    }
}
```

### 3. 物品模型生成器

```java
public class MyItemModelProvider extends LightFluidItemModelProvider {
    public MyItemModelProvider(PackOutput output, String modId, 
                              FluidRegistryHelper helper, ExistingFileHelper existingFileHelper) {
        super(output, modId, helper, existingFileHelper);
    }

    @Override
    protected void registerCustomModels() {
        // 桶模型自动生成！使用NeoForge的桶模板
        // 在这里注册其他物品模型
    }
}
```

### 在 DataGenerators 中注册

```java
@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        
        // 传入 FluidRegistryHelper 以启用自动化！
        generator.addProvider(event.includeServer(), 
            new MyFluidTagsProvider(output, lookupProvider, ModFluids.HELPER, helper));
        generator.addProvider(event.includeClient(), 
            new MyBlockStateProvider(output, "yourmodid", ModFluids.HELPER, helper));
        generator.addProvider(event.includeClient(), 
            new MyItemModelProvider(output, "yourmodid", ModFluids.HELPER, helper));
    }
}
```

## 📄 许可证

本项目采用 LGPL-v3.0-only 许可证 - 查看 [COPYRIGHT](COPYRIGHT) 文件了解详情。
