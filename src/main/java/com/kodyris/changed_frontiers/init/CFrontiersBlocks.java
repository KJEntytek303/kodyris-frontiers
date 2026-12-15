package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.block.SyringeRackBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;


public class CFrontiersBlocks {
	public static final DeferredRegister<Block> CFRONTIERS_BLOCK_REGISTER = DeferredRegister.create(ForgeRegistries.BLOCKS, ChangedFrontiers.MODID);

	public static final RegistryObject<SyringeRackBlock> SYRINGE_RACK = registerWithItem("syringe_rack",
		() -> new SyringeRackBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)),
		new Item.Properties().stacksTo(64)
	);

	private static <T extends Block> RegistryObject<T> registerWithItem(String name, Supplier<T> supplier, Item.Properties properties) {
		var ret = CFRONTIERS_BLOCK_REGISTER.register(name, supplier);
		CFrontiersItems.CFRONTIERS_ITEM_REGISTER.register(name, () -> new BlockItem( ret.get(), properties));
		return ret;
	}
}
