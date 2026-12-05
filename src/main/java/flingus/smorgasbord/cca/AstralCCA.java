package flingus.smorgasbord.cca;

import flingus.smorgasbord.cca.entity.PlayerComponent;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

public class AstralCCA implements EntityComponentInitializer {
    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry entityComponentFactoryRegistry) {
        entityComponentFactoryRegistry.registerForPlayers(PlayerComponent.KEY, PlayerComponent::new, RespawnCopyStrategy.NEVER_COPY);
    }
}
