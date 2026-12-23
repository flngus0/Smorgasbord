package flingus.smorgasbord.client.datagen.provider;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import flingus.smorgasbord.index.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class HatModelProvider implements DataProvider {
    private final PackOutput output;

    public HatModelProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        return CompletableFuture.allOf(
                generateHat(ModItems.EMPTY_MASK, cache, true),
                generateHat(ModItems.JOYOUS_MASK, cache, true),
                generateHat(ModItems.SAD_MASK, cache, true),
                generateHat(ModItems.FLUSHED_MASK, cache, true),
                generateHat(ModItems.ANGRY_MASK, cache, true),
                generateHat(ModItems.EVIL_MASK, cache, true),
                generateHat(ModItems.SHY_MASK, cache, true),
                generateHat(ModItems.STONE_MASK, cache, true),
                generateHat(ModItems.SLASHER_MASK, cache, true),
                generateHat(ModItems.TOP_HAT, cache, false),
                generateHat(ModItems.BOWSER_TOP_HAT, cache, false),
                generateHat(ModItems.SANTA_HAT, cache, false),
                generateHat(ModItems.CRAZY_CAP, cache, false),
                generateHat(ModItems.SALMON_HAT, cache, false),
                generateHat(ModItems.DIMMADONE, cache, false),
                generateHat(ModItems.SUMMERTIME_HAT, cache, false),
                generateFlowerCrown(ModItems.PINK_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.FALL_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.TRANS_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.BLACK_ROSE_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.BLUE_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.DAWN_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.DARK_ROSE_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.EYEBLOSSOM_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.GREEN_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.LUCKY_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.PURPLE_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.RED_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.ROSE_GOLD_FLOWER_CROWN, cache),
                generateFlowerCrown(ModItems.ROYAL_FLOWER_CROWN, cache),
                generateDyed(ModItems.CAT_EARS, cache),
                generateDyed(ModItems.BUNNY_EARS, cache),
                generateHat(ModItems.MOTH_ANTENNAE, cache, false),
                generateHat(ModItems.HORNS, cache, false),
                generateHat(ModItems.WHISKERS, cache, false),
                generateDyed(ModItems.BASEBALL_CAP, cache)
        );
    }

    private CompletableFuture<?> generateHat(Item item, CachedOutput cache, boolean mask) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        String namespace = id.getNamespace();
        String name = id.getPath();

        JsonObject definition = new JsonObject();
        JsonObject select = new JsonObject();
        select.addProperty("type", "minecraft:select");
        select.addProperty("property", "minecraft:display_context");

        JsonArray cases = new JsonArray();
        JsonObject displayCase = new JsonObject();

        JsonObject displayModel = new JsonObject();
        displayModel.addProperty("type", "minecraft:model");
        displayModel.addProperty("model", namespace + ":item/" + name);

        displayCase.add("model", displayModel);

        JsonArray contexts = new JsonArray();
        for (String context : new String[]{
                "gui",
                "ground",
                "fixed",
                "on_shelf",
                "firstperson_righthand",
                "firstperson_lefthand",
                "thirdperson_righthand",
                "thirdperson_lefthand"
        }) {
            contexts.add(context);
        }

        displayCase.add("when", contexts);
        cases.add(displayCase);
        select.add("cases", cases);

        JsonObject fallback = new JsonObject();
        fallback.addProperty("type", "minecraft:model");
        fallback.addProperty("model", namespace + ":item/hat/" + name);

        select.add("fallback", fallback);
        definition.add("model", select);

        CompletableFuture<?> definitionFuture = DataProvider.saveStable(
                cache,
                definition,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("items")
                        .resolve(name + ".json")
        );

        if (!mask) {
            return definitionFuture;
        }

        JsonObject model = new JsonObject();
        model.addProperty("parent", namespace + ":item/hat/template_mask");

        JsonObject textures = new JsonObject();
        textures.addProperty("0", namespace + ":item/hat/" + name);
        model.add("textures", textures);

        CompletableFuture<?> modelFuture = DataProvider.saveStable(cache, model,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("models")
                        .resolve("item")
                        .resolve("hat")
                        .resolve(name + ".json")
        );

        return CompletableFuture.allOf(definitionFuture, modelFuture);
    }

    private CompletableFuture<?> generateFlowerCrown(Item item, CachedOutput cache) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        String namespace = id.getNamespace();
        String name = id.getPath();

        JsonObject definition = new JsonObject();
        JsonObject select = new JsonObject();
        select.addProperty("type", "minecraft:select");
        select.addProperty("property", "minecraft:display_context");

        JsonArray cases = new JsonArray();
        JsonObject displayCase = new JsonObject();

        JsonObject displayModel = new JsonObject();
        displayModel.addProperty("type", "minecraft:model");
        displayModel.addProperty("model", namespace + ":item/" + name);

        displayCase.add("model", displayModel);

        JsonArray contexts = new JsonArray();
        for (String context : new String[]{
                "gui",
                "ground",
                "fixed",
                "on_shelf",
                "firstperson_righthand",
                "firstperson_lefthand",
                "thirdperson_righthand",
                "thirdperson_lefthand"
        }) {
            contexts.add(context);
        }

        displayCase.add("when", contexts);
        cases.add(displayCase);
        select.add("cases", cases);

        JsonObject fallback = new JsonObject();
        fallback.addProperty("type", "minecraft:model");
        fallback.addProperty("model", namespace + ":item/hat/" + name);

        select.add("fallback", fallback);
        definition.add("model", select);

        CompletableFuture<?> definitionFuture = DataProvider.saveStable(
                cache,
                definition,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("items")
                        .resolve(name + ".json")
        );

        JsonObject model = new JsonObject();
        model.addProperty("parent", namespace + ":item/hat/template_flower_crown");

        JsonObject textures = new JsonObject();
        textures.addProperty("0", namespace + ":item/hat/" + name);
        model.add("textures", textures);

        CompletableFuture<?> modelFuture = DataProvider.saveStable(
                cache,
                model,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("models")
                        .resolve("item")
                        .resolve("hat")
                        .resolve(name + ".json")
        );

        return CompletableFuture.allOf(definitionFuture, modelFuture);
    }

    private CompletableFuture<?> generateDyed(Item item, CachedOutput cache) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        String namespace = id.getNamespace();
        String name = id.getPath();

        JsonArray dyeTints = new JsonArray();
        JsonObject dyeTint = new JsonObject();
        dyeTint.addProperty("type", "minecraft:dye");
        dyeTint.addProperty("default", -1);
        dyeTints.add(dyeTint);

        JsonObject displayModel = new JsonObject();
        displayModel.addProperty("type", "minecraft:model");
        displayModel.addProperty("model", namespace + ":item/" + name);
        displayModel.add("tints", dyeTints.deepCopy());

        JsonArray contexts = new JsonArray();
        for (String context : new String[]{
                "gui",
                "ground",
                "fixed",
                "on_shelf",
                "firstperson_righthand",
                "firstperson_lefthand",
                "thirdperson_righthand",
                "thirdperson_lefthand"
        }) {
            contexts.add(context);
        }

        JsonObject displayCase = new JsonObject();
        displayCase.add("model", displayModel);
        displayCase.add("when", contexts);

        JsonArray cases = new JsonArray();
        cases.add(displayCase);

        JsonObject fallback = new JsonObject();
        fallback.addProperty("type", "minecraft:model");
        fallback.addProperty("model", namespace + ":item/hat/" + name);
        fallback.add("tints", dyeTints.deepCopy());

        JsonObject select = new JsonObject();
        select.addProperty("type", "minecraft:select");
        select.addProperty("property", "minecraft:display_context");
        select.add("cases", cases);
        select.add("fallback", fallback);

        JsonObject definition = new JsonObject();
        definition.add("model", select);

        CompletableFuture<?> definitionFuture = DataProvider.saveStable(
                cache,
                definition,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("items")
                        .resolve(name + ".json")
        );

        JsonObject generatedModel = new JsonObject();
        generatedModel.addProperty("parent", "minecraft:item/generated");

        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", namespace + ":item/" + name);
        textures.addProperty("layer1", namespace + ":item/" + name + "_overlay");
        generatedModel.add("textures", textures);

        CompletableFuture<?> generatedModelFuture = DataProvider.saveStable(
                cache,
                generatedModel,
                output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                        .resolve(namespace)
                        .resolve("models")
                        .resolve("item")
                        .resolve(name + ".json")
        );

        return CompletableFuture.allOf(definitionFuture, generatedModelFuture);
    }

    @Override
    public String getName() {
        return "Hat Models";
    }
}