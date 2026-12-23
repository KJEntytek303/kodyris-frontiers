package com.kodyris.changed_frontiers.item;

import com.kodyris.changed_frontiers.block.SyringeRackBlock;
import com.kodyris.changed_frontiers.init.CFrontiersBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;


public class SyringeRackBlockItem extends DoubleHighBlockItem {

	public SyringeRackBlockItem(Block pBlock, Properties pProperties) {
		super(pBlock, pProperties);
	}

	@Override
	protected boolean canPlace(BlockPlaceContext pContext, BlockState pState) {
		if( pContext.getClickedPos().getY() >= pContext.getLevel().getMaxBuildHeight()-1) {
			return false;
		}

		var ctx2 = BlockPlaceContext.at(pContext, pContext.getClickedPos().above(), pContext.getNearestLookingDirection() );
		var state2 = pContext.getLevel().getBlockState(pContext.getClickedPos().above());
		return super.canPlace(pContext, pState) && super.canPlace(ctx2, state2);
	}

	@Override
	protected boolean placeBlock(BlockPlaceContext pContext, BlockState pState) {
		Level level = pContext.getLevel();
		BlockPos blockpos = pContext.getClickedPos().above();
		BlockState blockstate = CFrontiersBlocks.SYRINGE_RACK.get().getStateForPlacement(pContext).setValue(SyringeRackBlock.HALF, DoubleBlockHalf.UPPER);
		level.setBlock(blockpos, blockstate, 27);
		return super.placeBlock(pContext, pState);
	}

	@Override
	public InteractionResult place(BlockPlaceContext pContext) {
		var ret = super.place(pContext);
		if( ret == InteractionResult.sidedSuccess(false) ) {
			BlockState blockstate = CFrontiersBlocks.SYRINGE_RACK.get().getStateForPlacement(pContext).setValue(SyringeRackBlock.HALF, DoubleBlockHalf.UPPER);
			pContext.getLevel().setBlock( pContext.getClickedPos().above(), blockstate,27);
		}
		return ret;
	}
}
