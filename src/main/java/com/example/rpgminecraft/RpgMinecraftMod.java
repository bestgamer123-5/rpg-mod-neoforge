package com.example.rpgminecraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.javafmlmod.FMLJavaModLoadingContext;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(RpgMinecraftMod.MOD_ID)
public class RpgMinecraftMod {
    public static final String MOD_ID = "rpgminecraft";

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<RpgRocketEntity>> RPG_ROCKET = ENTITY_TYPES.register("rpg_rocket", () ->
            EntityType.Builder.<RpgRocketEntity>of(RpgRocketEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("rpg_rocket")
    );

    public static final DeferredHolder<Item, Item> RPG_LAUNCHER = ITEMS.register("rpg_launcher", () -> new RpgLauncherItem(new Item.Properties().stacksTo(1), RpgRocketEntity.RocketMode.STANDARD));
    public static final DeferredHolder<Item, Item> NUKE_LAUNCHER = ITEMS.register("nuke_launcher", () -> new RpgLauncherItem(new Item.Properties().stacksTo(1), RpgRocketEntity.RocketMode.NUKE));
    public static final DeferredHolder<Item, Item> HUNTER_LAUNCHER = ITEMS.register("hunter_launcher", () -> new RpgLauncherItem(new Item.Properties().stacksTo(1), RpgRocketEntity.RocketMode.HUNTER));

    public RpgMinecraftMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITY_TYPES.register(modBus);
        ITEMS.register(modBus);
        modBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(final FMLClientSetupEvent event) {
        RpgMinecraftClientMod.init();
    }
}
