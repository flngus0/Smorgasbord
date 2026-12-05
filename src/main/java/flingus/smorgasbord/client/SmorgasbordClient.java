package flingus.smorgasbord.client;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.SmorgasbordConfig;
import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.client.compat.trinkets.WaxTrinketsCompat;
import flingus.smorgasbord.client.index.ModParticleRenderTypes;
import flingus.smorgasbord.client.model.entity.CombatDummyModel;
import flingus.smorgasbord.client.model.entity.MothModel;
import flingus.smorgasbord.client.particle.NumberParticle;
import flingus.smorgasbord.client.particle.NumberParticleGroup;
import flingus.smorgasbord.client.render.WaxedBlockOutlineRenderer;
import flingus.smorgasbord.client.render.entity.CombatDummyRenderer;
import flingus.smorgasbord.client.render.entity.MothRenderer;
import flingus.smorgasbord.client.render.entity.block.HatStandRenderer;
import flingus.smorgasbord.client.screen.CombatDummyScreen;
import flingus.smorgasbord.client.screen.LumbermillScreen;
import flingus.smorgasbord.index.*;
import flingus.smorgasbord.mixin.astral.client.GameRendererAccessor;
import flingus.smorgasbord.util.WaxUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.particle.v1.ParticleRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class SmorgasbordClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        initRenderers();
        initParticles();
        initEvents();

        MenuScreens.register(ModMenuTypes.COMBAT_DUMMY_MENU, CombatDummyScreen::new);
        MenuScreens.register(ModMenuTypes.LUMBERMILL_MENU, LumbermillScreen::new);

        if (FabricLoader.getInstance().isModLoaded("trinkets")) {
            WaxTrinketsCompat.init();
        }
    }

    private void initRenderers() {
        WaxedBlockOutlineRenderer.init();

        BlockEntityRenderers.register(ModBlockEntities.HAT_STAND, HatStandRenderer::new);

        BlockRenderLayerMap.putBlock(ModBlocks.LUMBERMILL, ChunkSectionLayer.CUTOUT);

        EntityRenderers.register(ModEntities.MOTH, MothRenderer::new);
        EntityRenderers.register(ModEntities.COMBAT_DUMMY, CombatDummyRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(MothModel.LAYER, MothModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CombatDummyModel.LAYER, CombatDummyModel::createBodyLayer);
    }

    private void initParticles() {
        ModParticleRenderTypes.init();

        ParticleFactoryRegistry.getInstance().register(ModParticleTypes.NUMBER, (type, level, x, y, z, vx, vy, vz, random) -> new NumberParticle(level, x, y, z, 0, 0, 0, Component.literal("%.1f".formatted(vx)), vz > 0 ? 0xFFFFFF55 : 0xFFFF5555, 1));

        ParticleRendererRegistry.register(ModParticleRenderTypes.NUMBER, NumberParticleGroup::new);
        ParticleRendererRegistry.registerOrdering(ModParticleRenderTypes.NUMBER, ParticleRenderType.SINGLE_QUADS);
    }

    private void initEvents() {
        ItemTooltipCallback.EVENT.register((stack, context, type, tooltip) -> {
            Integer height = stack.get(ModDataComponentTypes.GOGGLE_HEIGHT);

            if (height != null) {
                tooltip.add(1, Component.translatable("item.smorgasbord.wax_goggles.height", height).withStyle(ChatFormatting.GRAY));
            }
        });

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> WaxUtil.frozen = true);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || !SmorgasbordConfig.applyProjectionShader) {
                return;
            }

            boolean projecting = PlayerComponent.KEY.get(client.player).isAstralProjecting();
            Identifier projection = Smorgasbord.id("projection");
            Identifier current = client.gameRenderer.currentPostEffect();

            if (projecting && !projection.equals(current)) {
                ((GameRendererAccessor) client.gameRenderer).smorgasbord$astral$setPostEffect(projection);
            }
            else if (!projecting && projection.equals(current)) {
                client.gameRenderer.clearPostEffect();
            }
        });
    }
}