package net.chocomint.more_ores.block.entity;

import net.chocomint.more_ores.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;

public class PedestalBlockEntity extends BlockEntity {
	private ItemStack item = ItemStack.EMPTY;

	public PedestalBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.PEDESTAL_BLOCK_ENTITY, pos, state);
	}

	public ItemStack getItem() {
		return item;
	}

	public void setItem(ItemStack item) {
		this.item = item;
		this.markDirty();
	}

	public void interact(PlayerEntity player) {
		ItemStack mainHand = player.getMainHandStack();
		if (item.isEmpty()) {
			if (!mainHand.isEmpty()) {
				this.setItem(mainHand.copy());
				player.getInventory().decrementSelectedStack(1);
			}
		} else {
			ItemStack toGive = this.item.copy();
			this.setItem(ItemStack.EMPTY);
			player.getInventory().offerOrDrop(toGive);
		}
	}

	@Override
	public void readNbt(NbtCompound nbt) {
		super.readNbt(nbt);
		this.item = nbt.getItem("item");
	}

	@Override
	public void writeNbt(NbtCompound nbt) {
		super.writeNbt(nbt);
		nbt.putItem("item", item);
	}
}
