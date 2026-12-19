package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.client.menu.SyringeRackMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class CFrontiersMenus {
	public static final DeferredRegister<MenuType<?>> CFRONTIERS_MENUS_REGISTER = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ChangedFrontiers.MODID);

	public static final RegistryObject<MenuType<SyringeRackMenu>> SYRINGE_RACK_MENU = CFRONTIERS_MENUS_REGISTER.register(
		"syringe_rack_menu",
		() -> IForgeMenuType.create(SyringeRackMenu::new)
	);
}
