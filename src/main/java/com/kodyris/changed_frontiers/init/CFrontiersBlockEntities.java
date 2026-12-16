package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;


public class CFrontiersBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> CFRONTIERS_BLOCK_ENTITY_REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ChangedFrontiers.MODID);
}
