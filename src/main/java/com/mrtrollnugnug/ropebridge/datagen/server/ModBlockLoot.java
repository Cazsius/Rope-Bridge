package com.mrtrollnugnug.ropebridge.datagen.server;

import com.mrtrollnugnug.ropebridge.handler.ContentHandler;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Set;

public class ModBlockLoot extends BlockLootSubProvider {

	public ModBlockLoot(Context context) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
	}

	@Override
	protected void generate() {
		for (DeferredHolder<Block, ? extends Block> blockObject : ContentHandler.BLOCKS.getEntries()) {
			this.add(blockObject.get(), noDrop());
		}
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return (Iterable<Block>) ContentHandler.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
	}
}
