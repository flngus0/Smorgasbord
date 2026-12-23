package flingus.smorgasbord.index;

import flingus.smorgasbord.entity.CombatDummyEntity;
import flingus.smorgasbord.entity.MothEntity;
import flingus.smorgasbord.entity.OfficeChairEntity;
import flingus.smorgasbord.entity.RoachEntity;
import moriyashiine.strawberrylib.api.module.SLibRegistries;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntities {
    public static final EntityType<MothEntity> MOTH = SLibRegistries.registerEntityType("moth",
            EntityType.Builder.of(MothEntity::new, MobCategory.AMBIENT)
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

    public static final EntityType<OfficeChairEntity> OFFICE_CHAIR = SLibRegistries.registerEntityType("office_chair",
            EntityType.Builder.of(OfficeChairEntity::new, MobCategory.MISC)
                    .sized(0.9F, 0.7F)
                    .clientTrackingRange(8)
                    .updateInterval(3)
    );

    public static final EntityType<RoachEntity> ROACH = SLibRegistries.registerEntityType("roach",
            EntityType.Builder.of(RoachEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.5F)
                    .clientTrackingRange(8)
                    .updateInterval(3)
                    .eyeHeight(0.25f)
    );

    public static void init() {
        FabricDefaultAttributeRegistry.register(MOTH, MothEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(COMBAT_DUMMY, CombatDummyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(OFFICE_CHAIR, OfficeChairEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ROACH, RoachEntity.createAttributes());

        SpawnPlacements.register(MOTH, SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING, MothEntity::checkMothSpawnRules);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_FOREST), MobCategory.AMBIENT, MOTH, 10, 1, 2);
    }
}