package flingus.smorgasbord.entity;

import flingus.smorgasbord.index.ModItems;
import flingus.smorgasbord.index.ModParticleTypes;
import flingus.smorgasbord.menu.CombatDummyMenu;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CombatDummyEntity extends LivingEntity {
    private static final EntityDataAccessor<Boolean> WAXED = SynchedEntityData.defineId(CombatDummyEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ANIM = SynchedEntityData.defineId(CombatDummyEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ANIM_START = SynchedEntityData.defineId(CombatDummyEntity.class, EntityDataSerializers.INT);

    private final AnimationState hitState = new AnimationState();
    private int lastStart = -1;
    public long lastHit;

    public CombatDummyEntity(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    public final SimpleContainer inventory = new SimpleContainer(8) {
        @Override
        public void setChanged() {
            super.setChanged();
            CombatDummyEntity.this.syncEquipment();
        }
    };

    private void syncEquipment() {
        this.setItemSlot(EquipmentSlot.MAINHAND, this.inventory.getItem(0));
        this.setItemSlot(EquipmentSlot.OFFHAND, this.inventory.getItem(1));
        this.setItemSlot(EquipmentSlot.HEAD, this.inventory.getItem(2));
        this.setItemSlot(EquipmentSlot.CHEST, this.inventory.getItem(3));
        this.setItemSlot(EquipmentSlot.LEGS, this.inventory.getItem(4));
        this.setItemSlot(EquipmentSlot.FEET, this.inventory.getItem(5));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(WAXED, false);
        builder.define(ANIM, 0);
        builder.define(ANIM_START, 0);
    }

    public void playHitAnim(boolean crit) {
        int anim = crit ? 4 + this.random.nextInt(2) : 1 + this.random.nextInt(3);
        this.entityData.set(ANIM, anim);
        this.entityData.set(ANIM_START, (int) this.level().getGameTime());
    }

    public boolean isWaxed() {
        return this.entityData.get(WAXED);
    }

    public int getAnim() {
        return this.entityData.get(ANIM);
    }

    public int getAnimStart() {
        return this.entityData.get(ANIM_START);
    }

    public AnimationState getHitState(float ageInTicks) {
        int animId = this.getAnim();
        int startTick = this.getAnimStart();

        if (animId != 0 && startTick != this.lastStart) {
            this.lastStart = startTick;
            this.hitState.start((int) ageInTicks);
        }
        return this.hitState;
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec3, InteractionHand interactionHand) {
        if (player.isShiftKeyDown()) {
            if (this.entityData.get(WAXED)) {
                return InteractionResult.PASS;
            }
            if (this.level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.openMenu(new ExtendedScreenHandlerFactory<Integer>() {
                    @Override
                    public CombatDummyMenu createMenu(int containerId, Inventory playerInventory, Player menuPlayer) {
                        return new CombatDummyMenu(containerId, playerInventory, CombatDummyEntity.this);
                    }

                    @Override
                    public Integer getScreenOpeningData(ServerPlayer player) {
                        return CombatDummyEntity.this.getId();
                    }

                    @Override
                    public Component getDisplayName() {
                        return CombatDummyEntity.this.getDisplayName();
                    }
                });
            }

            return InteractionResult.SUCCESS;
        }
        if (!this.isWaxed()) {
            ItemStack heldStack = player.getItemInHand(interactionHand);
            net.minecraft.world.item.equipment.Equippable equippable = heldStack.get(DataComponents.EQUIPPABLE);

            if (equippable != null && equippable.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
                int invIndex = switch (equippable.slot()) {
                    case HEAD -> 2;
                    case CHEST -> 3;
                    case LEGS -> 4;
                    case FEET -> 5;
                    default -> -1;
                };

                if (invIndex != -1 && this.inventory.getItem(invIndex).isEmpty()) {
                    if (!this.level().isClientSide()) {
                        this.inventory.setItem(invIndex, heldStack.copyWithCount(1));
                        if (!player.getAbilities().instabuild) {
                            heldStack.shrink(1);
                        }
                        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), equippable.equipSound().value(), this.getSoundSource(), 1.0F, 1.0F);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.interactAt(player, vec3, interactionHand);
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand interactionHand) {
        if(player.getItemInHand(interactionHand).is(ModItems.WAX_PASTE) && !this.entityData.get(WAXED)) {
            this.entityData.set(WAXED, true);

            ParticleUtils.spawnParticlesOnBlockFaces(this.level(), this.blockPosition(), ParticleTypes.WAX_ON, UniformInt.of(3, 5));
            ParticleUtils.spawnParticlesOnBlockFaces(this.level(), this.blockPosition().above(), ParticleTypes.WAX_ON, UniformInt.of(3, 5));
            this.level().playLocalSound(this.blockPosition(), SoundEvents.HONEYCOMB_WAX_ON, SoundSource.NEUTRAL, 1.0F, 1.0F, false);
            player.getItemInHand(interactionHand).hurtAndBreak(1, player, interactionHand);

            return InteractionResult.SUCCESS;
        }
        else if(player.getItemInHand(interactionHand).is(ModItems.WET_WIPE) && this.entityData.get(WAXED)) {
            this.entityData.set(WAXED, false);

            this.level().playLocalSound(this.blockPosition(), SoundEvents.BRUSH_GENERIC, SoundSource.NEUTRAL, 1.0F, 1.0F, false);
            player.getItemInHand(interactionHand).hurtAndBreak(1, player, interactionHand);

            return InteractionResult.SUCCESS;
        }
        return super.interact(player, interactionHand);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        if (this.isRemoved()) {
            return false;
        }

        if (!level.getGameRules().get(GameRules.MOB_GRIEFING) && source.getEntity() instanceof Mob) {
            return false;
        }

        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            this.kill(level);
            return false;
        }

        if (this.isInvulnerableTo(level, source)) {
            return false;
        }

        if (source.is(DamageTypeTags.IS_EXPLOSION)) {
            this.brokenByAnything(level, source);
            this.kill(level);
            return false;
        }

        if (source.is(DamageTypeTags.IGNITES_ARMOR_STANDS)) {
            if (this.isOnFire()) {
                this.causeDamage(level, source, 0.15F);
            }
            else {
                this.igniteForSeconds(5.0F);
            }

            return false;
        }

        if (source.is(DamageTypeTags.BURNS_ARMOR_STANDS) && this.getHealth() > 0.5F) {
            this.causeDamage(level, source, 4.0F);
            return false;
        }

        boolean allowIncrementalBreaking = source.is(DamageTypeTags.CAN_BREAK_ARMOR_STAND);
        boolean shouldKill = source.is(DamageTypeTags.ALWAYS_KILLS_ARMOR_STANDS);

        if (!allowIncrementalBreaking && !shouldKill) {
            return false;
        }

        if (source.getEntity() instanceof Player player && !player.getAbilities().mayBuild) {
            return false;
        }

        if (source.getEntity() instanceof Player player) {
            float reducedDamage = this.getDamageAfterArmorAbsorb(source, damage);
            reducedDamage = this.getDamageAfterMagicAbsorb(source, reducedDamage);
            float hearts = Math.max(0.0F, reducedDamage / 2.0F);

            double boxWidth = this.getBbWidth() * 1.7;
            double boxHeight = this.getBbHeight();

            double spawnX = this.getX() + (this.random.nextDouble() - 0.5) * boxWidth;
            double spawnY = this.getY() + boxHeight + 0.65f;
            double spawnZ = this.getZ() + (this.random.nextDouble() - 0.5) * boxWidth;

            level.sendParticles(
                    ModParticleTypes.NUMBER,
                    spawnX,
                    spawnY,
                    spawnZ,
                    0,
                    hearts,
                    0,
                    player.canCriticalAttack(this) ? 0 : 1,
                    1
            );
            this.playHitAnim(player.canCriticalAttack(this));
        }

        if (source.isCreativePlayer()) {
            this.playBrokenSound();
            this.kill(level);
            return true;
        }

        long time = level.getGameTime();

        if (time - this.lastHit > 5L && !shouldKill) {
            level.broadcastEntityEvent(this, (byte) 32);
            this.gameEvent(GameEvent.ENTITY_DAMAGE, source.getEntity());
            this.lastHit = time;
        }
        else {
            if(this.isWaxed()) return true;
            this.brokenByPlayer(level, source);
            this.kill(level);
        }

        return true;
    }

    @Override
    public void knockback(double d, double e, double f) {}

    private void causeDamage(ServerLevel level, DamageSource source, float damage) {
        float health = this.getHealth() - damage;

        if (health <= 0.5F) {
            this.brokenByAnything(level, source);
            this.kill(level);
        }
        else {
            this.setHealth(health);
            this.gameEvent(GameEvent.ENTITY_DAMAGE, source.getEntity());
        }
    }

    private void brokenByPlayer(ServerLevel level, DamageSource source) {
        ItemStack result = new ItemStack(ModItems.COMBAT_DUMMY);
        result.set(DataComponents.CUSTOM_NAME, this.getCustomName());
        Block.popResource(this.level(), this.blockPosition(), result);
        this.brokenByAnything(level, source);
    }

    private void brokenByAnything(ServerLevel level, DamageSource source) {
        this.playBrokenSound();

        for (int i = 0; i < this.inventory.getContainerSize(); i++) {
            ItemStack stack = this.inventory.getItem(i);

            if (!stack.isEmpty()) {
                this.inventory.setItem(i, ItemStack.EMPTY);
                Block.popResource(this.level(), this.blockPosition().above(), stack);
            }
        }
    }

    private void playBrokenSound() {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ARMOR_STAND_BREAK, this.getSoundSource(), 1.0F, 1.0F);
    }

    @Override
    public void kill(ServerLevel level) {
        this.remove(RemovalReason.KILLED);
        this.gameEvent(GameEvent.ENTITY_DIE);
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    @Override
    public LivingEntity.Fallsounds getFallSounds() {
        return new LivingEntity.Fallsounds(SoundEvents.ARMOR_STAND_FALL, SoundEvents.ARMOR_STAND_FALL);
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.ARMOR_STAND_HIT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return SoundEvents.ARMOR_STAND_BREAK;
    }

    @Override
    public boolean attackable() {
        return false;
    }

    @Override
    public ItemStack getPickResult() {
        return new ItemStack(ModItems.COMBAT_DUMMY);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createLivingAttributes().add(Attributes.STEP_HEIGHT, (double)0.0F);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput valueOutput) {
        super.addAdditionalSaveData(valueOutput);
        ContainerHelper.saveAllItems(valueOutput, this.inventory.getItems());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput valueInput) {
        super.readAdditionalSaveData(valueInput);
        ContainerHelper.loadAllItems(valueInput, this.inventory.getItems());
        this.syncEquipment();
    }
}
