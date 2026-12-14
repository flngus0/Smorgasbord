package flingus.smorgasbord.entity;

import flingus.smorgasbord.entity.ai.goal.MothSeekLightGoal;
import flingus.smorgasbord.entity.ai.goal.MothWanderGoal;
import flingus.smorgasbord.index.ModEntities;
import flingus.smorgasbord.index.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import org.jetbrains.annotations.Nullable;

public class MothEntity extends TamableAnimal {
    public MothEntity(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);

        this.moveControl = new FlyingMoveControl(this, 20, true);

        this.setPathfindingMalus(PathType.DANGER_FIRE, -1.0F);
        this.setPathfindingMalus(PathType.WATER, -1.0F);
        this.setPathfindingMalus(PathType.WATER_BORDER, 16.0F);
        this.setPathfindingMalus(PathType.COCOA, -1.0F);
        this.setPathfindingMalus(PathType.FENCE, -1.0F);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);

        if(itemStack.is(Items.BRUSH)) {
            this.drop(ModItems.MOTH_FLUFF.getDefaultInstance(), false, true);
            player.getItemInHand(interactionHand).hurtAndBreak(8, player, interactionHand.asEquipmentSlot());
            this.playSound(SoundEvents.BRUSH_GENERIC);
            player.swing(interactionHand);
        }

        if (this.isFood(itemStack)) {
            if (!this.isTame()) {
                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                }

                if (!this.level().isClientSide()) {
                    if (this.random.nextInt(3) == 0) {
                        this.tame(player);
                        this.level().broadcastEntityEvent(this, (byte) 7);
                    }
                    else {
                        this.level().broadcastEntityEvent(this, (byte) 6);
                    }
                }

                return InteractionResult.SUCCESS;
            }
            else if (this.level() instanceof ServerLevel && this.getAge() == 0 && !this.isInLove()) {
                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                }
                this.setInLove(player);
                return InteractionResult.SUCCESS;
            }
        }

        return super.mobInteract(player, interactionHand);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(Items.STRING);
    }

    @Override
    public boolean causeFallDamage(double d, float f, DamageSource damageSource) {
        return false;
    }

    public static boolean checkMothSpawnRules(EntityType<MothEntity> moth, LevelAccessor levelAccessor, EntitySpawnReason entitySpawnReason, BlockPos blockPos, RandomSource randomSource) {
        BlockState below = levelAccessor.getBlockState(blockPos.below());
        boolean spawnable = below.is(BlockTags.ANIMALS_SPAWNABLE_ON) || below.is(BlockTags.LEAVES) || below.is(BlockTags.LOGS);

        if (!spawnable) {
            return false;
        }

        if (EntitySpawnReason.ignoresLightRequirements(entitySpawnReason)) {
            return true;
        }

        int blockLight = levelAccessor.getBrightness(LightLayer.BLOCK, blockPos);
        int skyDarken = levelAccessor.getBrightness(LightLayer.SKY, blockPos) - levelAccessor.getSkyDarken();

        boolean nearLight = blockLight >= 6 && skyDarken <= 7;
        boolean dimForestSpot = skyDarken <= 6 && blockLight <= 6;

        return nearLight || dimForestSpot;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.0, stack -> stack.is(Items.STRING), false));
        this.goalSelector.addGoal(3, new MothSeekLightGoal(this, 13, 1.14, 10));
        this.goalSelector.addGoal(4, new MothWanderGoal(this));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public float getWalkTargetValue(BlockPos blockPos, LevelReader levelReader) {
        return levelReader.getBlockState(blockPos).isAir() ? 10.0F : 0.0F;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level) {
            @Override
            public boolean isStableDestination(BlockPos blockPos) {
                return !this.level.getBlockState(blockPos.below()).isAir();
            }
        };

        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(false);
        navigation.setRequiredPathLength(48.0F);

        return navigation;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 14.0)
                .add(Attributes.MOVEMENT_SPEED, 0.4)
                .add(Attributes.FLYING_SPEED, 0.65)
                .add(Attributes.ATTACK_DAMAGE, 3.5)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.TEMPT_RANGE, 8.0);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return (MothEntity)ModEntities.MOTH.create(serverLevel, EntitySpawnReason.BREEDING);
    }
}
