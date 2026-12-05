package flingus.smorgasbord.cca.entity;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

import java.util.Optional;
import java.util.UUID;

public class PlayerComponent implements AutoSyncedComponent {
    private boolean astralProjecting;
    private float flyingSpeed = 0.05f;

    private final Player player;
    @Nullable
    private UUID bodyMannequinUuid;

    public static final ComponentKey<PlayerComponent> KEY = ComponentRegistry.getOrCreate(
            Smorgasbord.id("astral"),
            PlayerComponent.class
    );


    public PlayerComponent(Player player) {
        this.player = player;
    }

    public boolean isAstralProjecting() {
        return this.astralProjecting;
    }

    public @Nullable UUID getBodyMannequinUuid() {
        return this.bodyMannequinUuid;
    }

    public float getFlyingSpeed() {
        return this.flyingSpeed;
    }

    public void startAstralProjection(UUID mannequinUuid, float flyingSpeed) {
        this.astralProjecting = true;
        this.bodyMannequinUuid = mannequinUuid;
        this.flyingSpeed = flyingSpeed;

        KEY.sync(this.player);
    }

    public void stopAstralProjection() {
        this.astralProjecting = false;
        this.bodyMannequinUuid = null;

        KEY.sync(this.player);
    }

    @Override
    public void readData(ValueInput valueInput) {
        this.astralProjecting = valueInput.getBooleanOr("AstralProjecting", false);
        this.bodyMannequinUuid = valueInput.getString("BodyMannequin")
                .flatMap(s -> {
                    try {
                        return Optional.of(UUID.fromString(s));
                    }
                    catch (IllegalArgumentException e) {
                        return Optional.empty();
                    }
                })
                .orElse(null);
        this.flyingSpeed = valueInput.getFloatOr("FlyingSpeed", 0.05F);
    }

    @Override
    public void writeData(ValueOutput valueOutput) {
        valueOutput.putBoolean("AstralProjecting", this.astralProjecting);
        if (this.bodyMannequinUuid != null) {
            valueOutput.putString("BodyMannequin", this.bodyMannequinUuid.toString());
        }
        valueOutput.putFloat("FlyingSpeed", this.flyingSpeed);
    }
}