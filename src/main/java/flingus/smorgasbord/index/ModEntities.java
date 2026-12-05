package flingus.smorgasbord.index;

import flingus.smorgasbord.entity.CombatDummyEntity;
import flingus.smorgasbord.entity.MothEntity;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<MothEntity> MOTH = SLibRegistries.registerEntityType("moth",
            EntityType.Builder.of(MothEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.5F)
                    .clientTrackingRange(8)
                    .updateInterval(3)
                    .eyeHeight(0.25f)
    );

    public static final EntityType<CombatDummyEntity> COMBAT_DUMMY = SLibRegistries.registerEntityType("combat_dummy",
            EntityType.Builder.of(CombatDummyEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(8)
                    .updateInterval(3)
                    .eyeHeight(1.62f)
    );

    public static void init() {
        FabricDefaultAttributeRegistry.register(MOTH, MothEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(COMBAT_DUMMY, CombatDummyEntity.createAttributes());
    }
}