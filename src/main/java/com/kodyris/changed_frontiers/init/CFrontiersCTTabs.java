package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;


public class CFrontiersCTTabs {
	public static final DeferredRegister<CreativeModeTab> CFRONTIERS_CT_TAB_REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChangedFrontiers.MODID);

	public static final RegistryObject<CreativeModeTab> CFRONTIERS_MAIN_TAB = CFRONTIERS_CT_TAB_REGISTER.register(
		"changed_frontiers",
		() -> CreativeModeTab.builder()
			.title(Component.translatable("creative_tab.changed_frontiers"))
			.displayItems( (display_generator, tab_builder) -> {
				CFrontiersItems.CFRONTIERS_ITEM_REGISTER.getEntries().forEach(itemRegistryObject -> {
					tab_builder.accept(itemRegistryObject.get());
				});
			})
			.build()
	);
}
