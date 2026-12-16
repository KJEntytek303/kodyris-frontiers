package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.block_entity.SyringeRackBentity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class CFrontiersBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> CFRONTIERS_BLOCK_ENTITY_REGISTER = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ChangedFrontiers.MODID);

	public static final RegistryObject<BlockEntityType<SyringeRackBentity>> SYRINGE_RACK_BENTITY= CFRONTIERS_BLOCK_ENTITY_REGISTER.register( "syringe_rack_be",
		() -> BlockEntityType.Builder.of(
				SyringeRackBentity::new,
				CFrontiersBlocks.SYRINGE_RACK.get()
			).build(null)
	);
}
