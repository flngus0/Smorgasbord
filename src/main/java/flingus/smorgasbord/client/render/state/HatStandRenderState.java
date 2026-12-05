package flingus.smorgasbord.client.render.state;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;

public class HatStandRenderState extends BlockEntityRenderState {
    public ItemStack hat = ItemStack.EMPTY;
    public Direction facing = Direction.NORTH;
    public final ItemStackRenderState itemRenderState = new ItemStackRenderState();
}