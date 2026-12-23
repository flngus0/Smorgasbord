package flingus.smorgasbord.client.hud;

import flingus.smorgasbord.block.ExtractinatorBlock;
import flingus.smorgasbord.block.entity.ExtractinatorBlockEntity;
import flingus.smorgasbord.block.entity.FueledMachineBlockEntity;
import flingus.smorgasbord.client.compat.trinkets.HatTrinketsCompat;
import flingus.smorgasbord.index.ModItems;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FueledMachinePeekOverlay implements HudElement {
    @Override
    public void render(GuiGraphics context, DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();

        if (!(FabricLoader.getInstance().isModLoaded("trinkets") && HatTrinketsCompat.hasScienceGoggles()) && !client.player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.SCIENCE_GOGGLES)) return;

        if (!(client.hitResult instanceof BlockHitResult result) || result.getType() != HitResult.Type.BLOCK) {
            return;
        }

        BlockEntity blockEntity = client.level.getBlockEntity(result.getBlockPos());
        if (!(blockEntity instanceof FueledMachineBlockEntity machine)) {
            return;
        }

        int x = context.guiWidth() / 2;
        int y = context.guiHeight() / 2 + 8;

        String baseKey = client.level.getBlockState(result.getBlockPos()).getBlock().getDescriptionId();
        Component dash = Component.literal(" - ").withStyle(ChatFormatting.GRAY);
        String[] parts = Component.translatable(baseKey + ".desc").getString().split("\\R");

        List<Component> lines = new ArrayList<>();
        lines.add(client.level.getBlockState(result.getBlockPos()).getBlock().getName());

        for (int i = 0; i < parts.length; i++) {
            Component line = Component.literal(parts[i]).withStyle(ChatFormatting.DARK_GRAY);
            lines.add(i == 0 ? dash.copy().append(line) : line);
        }

        lines.add(Component.translatable("block.smorgasbord.machine.fuel", machine.getFuelTicks()).withStyle(ChatFormatting.YELLOW));
        if (machine instanceof ExtractinatorBlockEntity extractinator) {
            if (!extractinator.inputStorage.isResourceBlank() && extractinator.inputStorage.amount > 0) {
                ItemStack activeInput = extractinator.inputStorage.getResource().toStack((int) extractinator.inputStorage.amount);
                lines.add(Component.literal(activeInput.getCount() + " ").withStyle(ChatFormatting.GRAY).append(activeInput.getHoverName().copy().withStyle(ChatFormatting.GRAY)));
            }
        }
        context.setTooltipForNextFrame(Minecraft.getInstance().font, lines, Optional.empty(), x, y);
        context.renderDeferredElements();
    }
}