package com.example.rpgminecraft;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class RpgMinecraftClientMod {
    private RpgMinecraftClientMod() {}

    public static void init() {
        NeoForge.EVENT_BUS.addListener(RpgMinecraftClientMod::registerEntityRenderers);
    }

    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(RpgMinecraftMod.RPG_ROCKET.get(), ThrownItemRenderer::new);
    }
}
