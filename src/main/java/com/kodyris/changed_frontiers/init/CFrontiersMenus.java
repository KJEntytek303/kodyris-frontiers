package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;


public class CFrontiersMenus {
	public static final DeferredRegister<MenuType<?>> CFRONTIERS_MENUS_REGISTER = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ChangedFrontiers.MODID);
}
