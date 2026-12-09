package com.provismet.additionalarmoury.registries;

import com.provismet.lilylib.renderers.WorldItemEntityRenderer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class AAEntityRenderers {
    public static void register () {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.FIREBALL, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.FROSTBALL, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.GHOSTLY_ORB, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.WIND_TORNADO, context -> new ThrownItemRenderer<>(context, 2f, false));
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.MAGIC_MISSILE, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, AAEntityTypes.BOOMERANG, WorldItemEntityRenderer::new);
    }
}
