package flingus.smorgasbord.entity;

import flingus.smorgasbord.index.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class OfficeChairEntity extends LivingEntity {
    public long lastHit;
    public float prevYaw = 0.0f;
    public float yaw = 0.0f;

    public OfficeChairEntity(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createLivingAttributes()
                .add(Attributes.STEP_HEIGHT, 0.0D)
                .add(Attributes.MAX_HEALTH, 20.0D);
    }

    @Override
    protected void addPassenger(Entity entity) {
        super.addPassenger(entity);

        if (entity instanceof Player player) {
            float chairYaw = this.getYRot();
            player.setYRot(chairYaw);
            player.yRotO = chairYaw;
            player.setYHeadRot(chairYaw);
            player.setYBodyRot(chairYaw);
        }
    }

    @Override
    public boolean canBeCollidedWith(@Nullable Entity entity) {
        if (this.level().isClientSide() && entity instanceof Player && entity.position().y >= this.getBoundingBox().maxY) {
            return true;
        }
        return false;

    }

    @Override
    public void tick() {
        super.tick();

        this.prevYaw = this.yaw;

        Entity controllingPassenger = this.getControllingPassenger();
        if (controllingPassenger instanceof Player player) {
            float bodyYaw = player.yBodyRot;
            this.yaw = bodyYaw;
            this.setYRot(bodyYaw);
            this.yBodyRot = bodyYaw;
            this.yHeadRot = bodyYaw;
        }
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity first = this.getFirstPassenger();
        return first instanceof LivingEntity living ? living : null;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand interactionHand) {
        if (!this.level().isClientSide()) {
            return player.startRiding(this) ? InteractionResult.CONSUME : InteractionResult.PASS;
        }
        return InteractionResult.SUCCESS;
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
            this.playBrokenSound();
            this.kill(level);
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
            this.brokenByPlayer(level);
            this.kill(level);
        }

        return true;
    }

    @Override
    public void knockback(double d, double e, double f) {

    }

    private void brokenByPlayer(ServerLevel level) {
        this.playBrokenSound();
        ItemStack result = new ItemStack(ModItems.OFFICE_CHAIR);
        result.set(DataComponents.CUSTOM_NAME, this.getCustomName());
        Block.popResource(level, this.blockPosition(), result);
    }

    private void playBrokenSound() {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.WOOD_BREAK, this.getSoundSource(), 1.0F, 1.0F);
    }

    @Override
    public void kill(ServerLevel level) {
        this.remove(RemovalReason.KILLED);
        this.gameEvent(GameEvent.ENTITY_DIE);
    }

    @Override
    public boolean attackable() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.WOOD_HIT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return SoundEvents.WOOD_BREAK;
    }

    @Override
    public ItemStack getPickResult() {
        return new ItemStack(ModItems.OFFICE_CHAIR);
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        float yawRad = this.getYRot() * ((float) Math.PI / 180.0F);

        double forwardX = -Math.sin(yawRad);
        double forwardZ = Math.cos(yawRad);

        double distance = 0.9;
        double targetX = this.getX() + forwardX * distance;
        double targetY = this.getY();
        double targetZ = this.getZ() + forwardZ * distance;

        AABB aabb = passenger.getDimensions(passenger.getPose()).makeBoundingBox(targetX, targetY, targetZ);
        if (this.level().noCollision(passenger, aabb)) {
            return new Vec3(targetX, targetY, targetZ);
        }

        return super.getDismountLocationForPassenger(passenger);
    }
}