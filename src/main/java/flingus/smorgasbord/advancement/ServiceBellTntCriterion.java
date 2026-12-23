package flingus.smorgasbord.advancement;

import com.mojang.serialization.Codec;
import net.minecraft.advancements.criterion.ContextAwarePredicate;
import net.minecraft.advancements.criterion.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class ServiceBellTntCriterion extends SimpleCriterionTrigger<ServiceBellTntCriterion.Conditions> {
    public void trigger(ServerPlayer player) {
        this.trigger(player, conditions -> true);
    }

    public Codec<ServiceBellTntCriterion.Conditions> codec() {
        return ServiceBellTntCriterion.Conditions.CODEC;
    }

    public record Conditions(Optional<ContextAwarePredicate> playerPredicate) implements SimpleInstance {
        public static Codec<ServiceBellTntCriterion.Conditions> CODEC = ContextAwarePredicate.CODEC.optionalFieldOf("player")
                .xmap(Conditions::new, Conditions::player).codec();

        @Override
        public Optional<ContextAwarePredicate> player() {
            return playerPredicate;
        }
    }
}