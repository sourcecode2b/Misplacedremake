/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.misplacedremake.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.misplacedremake.block.BaseBlock;
import net.mcreator.misplacedremake.MisplacedremakeMod;

public class MisplacedremakeModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, MisplacedremakeMod.MODID);
	public static final RegistryObject<Block> BASE = REGISTRY.register("base", () -> new BaseBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}