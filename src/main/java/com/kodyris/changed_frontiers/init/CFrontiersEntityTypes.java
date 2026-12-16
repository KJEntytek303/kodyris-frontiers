package com.kodyris.changed_frontiers.init;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;


public class CFrontiersEntityTypes {
	public static final DeferredRegister<EntityType<?>> CFRONTIERS_ENTITY_REGISTER = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ChangedFrontiers.MODID);
}
