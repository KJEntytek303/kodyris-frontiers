package com.kodyris.changed_frontiers.block_entity;

import com.kodyris.changed_frontiers.client.menu.SyringeRackMenu;
import com.kodyris.changed_frontiers.init.CFrontiersBlockEntities;
import com.kodyris.changed_frontiers.tag.CFrontiersItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;


public class SyringeRackBentity extends BaseContainerBlockEntity {

	public static final int AMOUNT_OF_SLOTS = 48;
	private final ItemStackHandler item_handler = new ItemStackHandler(AMOUNT_OF_SLOTS) {
		@Override
		protected void onContentsChanged( int slot ) {
			setChanged();
			if( level != null && !level.isClientSide ) {
				level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
			}
		}
		@Override
		public boolean isItemValid(int slot, ItemStack stack) {
			return slot >= 0 && slot < AMOUNT_OF_SLOTS && stack.is(CFrontiersItemTags.SYRINGE_RACK_COMPATIBLE);
		}
	};
	private LazyOptional<IItemHandler> l_item_handler = LazyOptional.empty();


	public SyringeRackBentity(BlockPos pPos, BlockState pBlockState) {
		super(CFrontiersBlockEntities.SYRINGE_RACK_BENTITY.get(), pPos, pBlockState);
	}
	@Override
	protected Component getDefaultName() {
		return Component.translatable("block.changed_frontiers.syringe_rack");
	}
	@Override
	public AbstractContainerMenu createMenu(int pContainerId, Inventory pInventory) {
		return new SyringeRackMenu(pContainerId, pInventory, this);
	}

	@Override
	public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
		if( cap == ForgeCapabilities.ITEM_HANDLER) {
			return l_item_handler.cast();
		}
		return LazyOptional.empty();
	}

	@Override
	public int getContainerSize() {
		return AMOUNT_OF_SLOTS;
	}
	@Override
	public boolean isEmpty() {

		for( int i=0; i<item_handler.getSlots(); i++) {
			if( !item_handler.getStackInSlot(i).equals(ItemStack.EMPTY)) {
				return false;
			}
		}

		return true;
	}

	@Override
	public ItemStack getItem(int pSlot) {
		return item_handler.getStackInSlot(pSlot);
	}

	@Override
	public ItemStack removeItem(int pSlot, int pAmount) {
		return item_handler.extractItem(pSlot, pAmount, false);
	}

	@Override
	public ItemStack removeItemNoUpdate(int pSlot) {
		return item_handler.getStackInSlot(pSlot).copyAndClear();
	}

	@Override
	public void setItem(int pSlot, ItemStack pStack) {
		item_handler.getStackInSlot(pSlot).setCount(0);
		item_handler.insertItem(pSlot, pStack, false);
	}

	@Override
	public boolean stillValid(Player pPlayer) {
		return true; //Container.stillValidBlockEntity(this, pPlayer);
	}
	@Override
	public void clearContent() {
		for( int i=0; i<AMOUNT_OF_SLOTS; i++) {
			item_handler.getStackInSlot(i).setCount(0);
		}
	}

	@Override
	public void saveAdditional( CompoundTag nbt) {
		nbt.put("inventory", item_handler.serializeNBT());
	}

	@Override
	public void onLoad() {
		super.onLoad();
		l_item_handler = LazyOptional.of( () -> item_handler);
	}

	@Override
	public void load(CompoundTag pTag) {
		super.load(pTag);
		item_handler.deserializeNBT(pTag.getCompound("inventory"));
	}

	@Override
	public void invalidateCaps() {
		super.invalidateCaps();
		l_item_handler.invalidate();
	}

	@Override
	public boolean canPlaceItem(int pIndex, ItemStack pStack) {
		return item_handler.isItemValid(pIndex, pStack);
	}
}
