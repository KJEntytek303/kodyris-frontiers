package com.kodyris.changed_frontiers.block;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.block_entity.SyringeRackBentity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;


public class SyringeRackBlock extends BaseEntityBlock {

	public SyringeRackBlock(Properties pProperties) {
		super(pProperties);
	}

	public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF; //TODO: Implement as 2 tall block

	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
		return new SyringeRackBentity(pPos, pState);
	}

	@Override
	public RenderShape getRenderShape(BlockState pState) {
		return RenderShape.MODEL;
	}

	@Override
	public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
		if(pLevel.isClientSide) {
			return InteractionResult.sidedSuccess(true);
		}

		if( isLocked() ) {
			return InteractionResult.FAIL;
		}

		if( pLevel.getBlockEntity(pPos) instanceof SyringeRackBentity bentity ) {
			NetworkHooks.openScreen((ServerPlayer) pPlayer, bentity, pPos);
			return InteractionResult.sidedSuccess(false);
		}

		ChangedFrontiers.LOGGER.error("Assertion failed: Missing container provider in SyringeRackBlock");
		for( var str : Thread.currentThread().getStackTrace()) {
			ChangedFrontiers.LOGGER.error(str.toString());
		}
		return InteractionResult.FAIL;
	}

	public boolean isLocked() {
		return false;
	}
}
