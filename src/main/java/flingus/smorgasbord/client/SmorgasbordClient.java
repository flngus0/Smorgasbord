package flingus.smorgasbord.client;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.SmorgasbordConfig;
import flingus.smorgasbord.cca.entity.PlayerComponent;
import flingus.smorgasbord.client.compat.trinkets.HatTrinketsCompat;
import flingus.smorgasbord.client.event.PorterChargeHudEvent;
import flingus.smorgasbord.client.hud.FueledMachinePeekOverlay;
import flingus.smorgasbord.client.hud.PorterChargeHudElement;
import flingus.smorgasbord.client.index.ModParticleRenderTypes;
import flingus.smorgasbord.client.model.entity.CombatDummyModel;
import flingus.smorgasbord.client.model.entity.MothModel;
import flingus.smorgasbord.client.model.entity.OfficeChairModel;
import flingus.smorgasbord.client.model.entity.RoachModel;
import flingus.smorgasbord.client.particle.NumberParticle;
import flingus.smorgasbord.client.particle.NumberParticleGroup;
import flingus.smorgasbord.client.particle.TeleportRingParticle;
import flingus.smorgasbord.client.render.WaxedBlockOutlineRenderer;
import flingus.smorgasbord.client.render.entity.CombatDummyRenderer;
import flingus.smorgasbord.client.render.entity.MothRenderer;
import flingus.smorgasbord.client.render.entity.OfficeChairRenderer;
import flingus.smorgasbord.client.render.entity.RoachRenderer;
import flingus.smorgasbord.client.render.entity.block.HatStandRenderer;
import flingus.smorgasbord.client.screen.CombatDummyScreen;
import flingus.smorgasbord.client.screen.LumbermillScreen;
import flingus.smorgasbord.client.util.PorterChargeHelper;
import flingus.smorgasbord.index.*;
import flingus.smorgasbord.mixin.astral.client.GameRendererAccessor;
import flingus.smorgasbord.util.WaxUtil;
import moriyashiine.strawberrylib.api.event.client.DisableHudBarEvent;
import moriyashiine.strawberrylib.api.event.client.ReplaceHeartTexturesEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.particle.v1.ParticleRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;

public class SmorgasbordClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        initRenderers();
        initParticles();
        initEvents();

        MenuScreens.register(ModMenuTypes.COMBAT_DUMMY_MENU, CombatDummyScreen::new);
        MenuScreens.register(ModMenuTypes.LUMBERMILL_MENU, LumbermillScreen::new);

        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR, Smorgasbord.id("porter_charge"), new PorterChargeHudElement());
        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR, Smorgasbord.id("fuel_peek"), new FueledMachinePeekOverlay());

        if (FabricLoader.getInstance().isModLoaded("trinkets")) {
            HatTrinketsCompat.init();
        }
    }

    private void initRenderers() {
        WaxedBlockOutlineRenderer.init();

        BlockEntityRenderers.register(ModBlockEntities.HAT_STAND, HatStandRenderer::new);

        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, ModBlocks.LUMBERMILL, ModBlocks.CAST_IRON_GRATE, ModBlocks.CAST_IRON_DOOR, ModBlocks.CAST_IRON_TRAPDOOR);

        EntityRenderers.register(ModEntities.MOTH, MothRenderer::new);
        EntityRenderers.register(ModEntities.COMBAT_DUMMY, CombatDummyRenderer::new);
        EntityRenderers.register(ModEntities.OFFICE_CHAIR, OfficeChairRenderer::new);
        EntityRenderers.register(ModEntities.ROACH, RoachRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(MothModel.LAYER, MothModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CombatDummyModel.LAYER, CombatDummyModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(OfficeChairModel.LAYER, OfficeChairModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(RoachModel.LAYER, RoachModel::createBodyLayer);
    }

    private void initParticles() {
        ModParticleRenderTypes.init();

        ParticleFactoryRegistry.getInstance().register(ModParticleTypes.NUMBER, (type, level, x, y, z, vx, vy, vz, random) -> new NumberParticle(level, x, y, z, 0, 0, 0, Component.literal("%.1f".formatted(vx)), vz > 0 ? 0xFFFFFF55 : 0xFFFF5555, 1));
        ParticleFactoryRegistry.getInstance().register(ModParticleTypes.TELEPORT_RING, TeleportRingParticle.Provider::new);

        ParticleRendererRegistry.register(ModParticleRenderTypes.NUMBER, NumberParticleGroup::new);
        ParticleRendererRegistry.registerOrdering(ModParticleRenderTypes.NUMBER, ParticleRenderType.SINGLE_QUADS);
    }

    private void initEvents() {
        ReplaceHeartTexturesEvent.EVENT.register(player -> {
            if (player.hasEffect(ModEffects.IRRADIATED)) {
                return new ReplaceHeartTexturesEvent.TextureSet(
                        Smorgasbord.id("hud/heart/irradiated/full"),
                        Smorgasbord.id("hud/heart/irradiated/full_blinking"),
                        Smorgasbord.id("hud/heart/irradiated/half"),
                        Smorgasbord.id("hud/heart/irradiated/half_blinking"),
                        Smorgasbord.id("hud/heart/irradiated/hardcore_full"),
                        Smorgasbord.id("hud/heart/irradiated/hardcore_full_blinking"),
                        Smorgasbord.id("hud/heart/irradiated/hardcore_half"),
                        Smorgasbord.id("hud/heart/irradiated/hardcore_half_blinking")
                );
            }
            return null;
        });

        DisableHudBarEvent.EVENT.register(new PorterChargeHudEvent());

        ItemTooltipCallback.EVENT.register((stack, context, type, tooltip) -> {
            if(stack.is(ModItems.MANNEQUIN_OBLITERATOR)) {
                tooltip.add(Component.literal("Kills bugged mannequins :("));
            }
            Integer height = stack.get(ModDataComponentTypes.GOGGLE_HEIGHT);
            GlobalPos pos = stack.get(ModDataComponentTypes.LINK_SOURCE);

            if (height != null) {
                tooltip.add(1, Component.translatable("item.smorgasbord.wax_goggles.height", height).withStyle(ChatFormatting.GRAY));
            }

            if (pos != null) {
                MutableComponent distanceText;

                if (Minecraft.getInstance().player != null && Minecraft.getInstance().player.level().dimension().equals(pos.dimension())) {
                    double dist = Math.sqrt(Minecraft.getInstance().player.blockPosition().distSqr(pos.pos()));
                    ChatFormatting style = dist >= 500 ? ChatFormatting.RED : ChatFormatting.GREEN;
                    distanceText = Component.literal("%.0f".formatted(dist)).withStyle(style);
                }
                else {
                    distanceText = Component.empty();
                }

                tooltip.add(1, Component.translatable("item.smorgasbord.linking_compass.tooltip", Component.literal(pos.pos().toShortString()).withStyle(ChatFormatting.GOLD)).append(Component.literal(" (").append(Component.translatable("item.smorgasbord.linking_compass.tooltip.distance", distanceText)).append(Component.literal(")"))).withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
            }
        });

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> WaxUtil.frozen = true);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            PorterChargeHelper.tickClient(Minecraft.getInstance().player);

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