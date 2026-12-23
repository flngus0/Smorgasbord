package flingus.smorgasbord;

import eu.midnightdust.lib.config.MidnightConfig;
import flingus.smorgasbord.index.*;
import flingus.smorgasbord.item.WaxPasteItem;
import flingus.smorgasbord.util.AstralProjectionUtil;
import flingus.smorgasbord.util.WaxUtil;
import moriyashiine.strawberrylib.api.SLib;
import moriyashiine.strawberrylib.api.event.client.ReplaceHeartTexturesEvent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashSet;
import java.util.Set;

public class Smorgasbord implements ModInitializer {
    public static final String MOD_ID = "smorgasbord";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        SLib.init(MOD_ID);
        MidnightConfig.init(MOD_ID, SmorgasbordConfig.class);

        ModBlocks.init();
        ModBlockEntities.init();
        ModItems.init();
        ModEntities.init();
        ModMenuTypes.init();
        ModDataComponentTypes.init();
        ModParticleTypes.init();
        ModRecipeTypes.init();
        ModPlacedFeatures.init();
        ModSounds.init();
        ModItemGroups.init();
        ModCriteria.init();
        ModEffects.init();

        RecipeSynchronization.synchronizeRecipeSerializer(ModRecipeTypes.LUMBERING);
        RecipeSynchronization.synchronizeRecipeSerializer(ModRecipeTypes.EXTRACTING);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.ORE_NETHER_ONYX);

        FuelRegistryEvents.BUILD.register((builder, context) -> {
            builder.add(ModItems.URANIUM_ROD, 20000);
        });
        ItemStorage.SIDED.registerForBlockEntity((be, side) -> {
            if (side == Direction.DOWN) {
                return be.outputStorage;
            }
            if (side == Direction.UP) {
                return be.inputStorage;
            }
            return null;
        }, ModBlockEntities.EXTRACTINATOR);

        initEvents();
        AstralProjectionUtil.initEvents();

        LOGGER.info("Smorgasboard");
        LOGGER.info("FUCK YOU PICKLE!!!!!!!!!!!!!!!!!!! RAHHHHHHHHHH");
    }

    private void initEvents() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register((livingEntity, damageSource, v, v1, b) -> {
            if(livingEntity instanceof ServerPlayer player) {
                player.getCooldowns().addCooldown(ModItems.RECALL_POTION.getDefaultInstance(), 1200);
            }
        });

        LootTableEvents.MODIFY.register((resourceKey, builder, source, provider) -> {
            if (source.isBuiltin() && BuiltInLootTables.PIGLIN_BARTERING.equals(resourceKey)) {
                builder.modifyPools(poolBuilder -> {
                    poolBuilder.add(LootItem.lootTableItem(ModItems.ONYX_CRYSTAL).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))));
                });
            }
        });

        AttackBlockCallback.EVENT.register((player, level, hand, blockPos, direction) -> {
            if (!player.isCreative() && WaxUtil.isWaxed(level, blockPos) && level.getBlockState(blockPos).is(ModTags.ATTACK_INTERACTABLE)) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        UseBlockCallback.EVENT.register((player, level, hand, blockHitResult) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(ModItems.WAX_PASTE)) {
                return InteractionResult.PASS;
            }
            return WaxPasteItem.applyPaste(player, level, hand, blockHitResult);
        });

        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack itemStack = player.getItemInHand(hand);
            if (!itemStack.is(Items.PAPER)) return InteractionResult.PASS;

            Vec3 vec3 = player.getEyePosition();
            Vec3 vec32 = vec3.add(player.calculateViewVector(player.getXRot(), player.getYRot()).scale(player.blockInteractionRange()));

            BlockHitResult blockHitResult = level.clip(new ClipContext(vec3, vec32, ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));
            if (blockHitResult.getType() != HitResult.Type.BLOCK) return InteractionResult.PASS;

            BlockPos blockPos = blockHitResult.getBlockPos();
            if (!level.mayInteract(player, blockPos)) return InteractionResult.PASS;

            if (level.getFluidState(blockPos).is(FluidTags.WATER)) {
                if (level instanceof ServerLevel serverLevel) {
                    boolean wasLastItem = itemStack.getCount() == 1 && !player.isCreative();
                    ItemStack result = ItemUtils.createFilledResult(itemStack, player, new ItemStack(ModItems.WET_WIPE));

                    if (wasLastItem) {
                        player.setItemInHand(hand, result);
                    }

                    player.awardStat(Stats.ITEM_USED.get(Items.PAPER));
                    serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_SPLASH, SoundSource.NEUTRAL, 1.0F, 1.0F);
                    serverLevel.gameEvent(player, GameEvent.FLUID_PICKUP, blockPos);
                    player.inventoryMenu.broadcastChanges();
                }

                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        });

        PlayerBlockBreakEvents.AFTER.register((level, player, blockPos, blockState, blockEntity) -> {
            if (!(level instanceof ServerLevel serverLevel)) return;

            Set<BlockPos> targets = new LinkedHashSet<>(WaxUtil.getConnectedPositions(blockState, blockPos));
            Set<BlockPos> firstPass = new LinkedHashSet<>(targets);

            for (BlockPos pos : firstPass) {
                BlockState neighborState = serverLevel.getBlockState(pos);
                targets.addAll(WaxUtil.getConnectedPositions(neighborState, pos));
            }
        });

        ServerLifecycleEvents.SERVER_STARTING.register(server -> WaxUtil.frozen = true);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}