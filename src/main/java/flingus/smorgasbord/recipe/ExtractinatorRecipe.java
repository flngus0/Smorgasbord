package flingus.smorgasbord.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import flingus.smorgasbord.index.ModRecipeTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Objects;

public record ExtractinatorRecipe(String group, Ingredient ingredient, List<Entry> entries) implements Recipe<SingleRecipeInput> {
    public int nullWeight() {
        return Math.max(0, 100 - this.entries.stream().mapToInt(entry -> Math.max(0, entry.weight())).sum());
    }

    public ItemStack rollOutput(RandomSource random) {
        int nullWeight = this.nullWeight();
        int totalWeight = nullWeight;

        for (Entry entry : this.entries) {
            totalWeight += Math.max(0, entry.weight());
        }

        if (totalWeight <= 0) {
            return ItemStack.EMPTY;
        }

        int roll = random.nextInt(totalWeight);

        if (roll < nullWeight) {
            return ItemStack.EMPTY;
        }

        int cursor = nullWeight;

        for (Entry entry : this.entries) {
            cursor += Math.max(0, entry.weight());

            if (roll < cursor) {
                return new ItemStack(entry.item(), entry.count());
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public boolean matches(SingleRecipeInput input, @NonNull Level level) {
        return this.ingredient.test(input.item());
    }

    @Override
    public @NonNull ItemStack assemble(@NonNull SingleRecipeInput input, HolderLookup.Provider registries) {
        return ItemStack.EMPTY;
    }

    @Override
    public @NonNull RecipeSerializer<? extends Recipe<SingleRecipeInput>> getSerializer() {
        return ModRecipeTypes.EXTRACTING;
    }

    @Override
    public @NonNull RecipeType<? extends Recipe<SingleRecipeInput>> getType() {
        return ModRecipeTypes.EXTRACTINATOR;
    }

    @Override
    public @NonNull PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public @NonNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    public record Entry(Item item, int weight, int count) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(Entry::item),
                Codec.INT.fieldOf("weight").forGetter(Entry::weight),
                Codec.INT.optionalFieldOf("count", 1).forGetter(Entry::count)
        ).apply(instance, Entry::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, Entry> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.registry(Registries.ITEM), Entry::item, ByteBufCodecs.VAR_INT, Entry::weight, ByteBufCodecs.VAR_INT, Entry::count, Entry::new);
    }

    public static class Serializer<T extends ExtractinatorRecipe> implements RecipeSerializer<T> {
        private final MapCodec<T> codec;
        private final StreamCodec<RegistryFriendlyByteBuf, T> streamCodec;

        public Serializer(Factory<T> factory) {
            Objects.requireNonNull(factory);

            this.codec = RecordCodecBuilder.mapCodec(instance -> instance.group(Codec.STRING.optionalFieldOf("group", "").forGetter(ExtractinatorRecipe::group), Ingredient.CODEC.fieldOf("ingredient").forGetter(ExtractinatorRecipe::ingredient), Entry.CODEC.listOf().fieldOf("entries").forGetter(ExtractinatorRecipe::entries)).apply(instance, factory::create));

            this.streamCodec = StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8,
                    ExtractinatorRecipe::group,
                    Ingredient.CONTENTS_STREAM_CODEC,
                    ExtractinatorRecipe::ingredient,
                    Entry.STREAM_CODEC.apply(ByteBufCodecs.list()),
                    ExtractinatorRecipe::entries,
                    factory::create
            );
        }

        @Override
        public @NonNull MapCodec<T> codec() {
            return this.codec;
        }

        @Override
        public @NonNull StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
            return this.streamCodec;
        }
    }

    @FunctionalInterface
    public interface Factory<T extends ExtractinatorRecipe> {
        T create(String group, Ingredient ingredient, List<Entry> entries);
    }
}