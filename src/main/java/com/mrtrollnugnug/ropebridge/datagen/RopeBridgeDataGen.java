package com.mrtrollnugnug.ropebridge.datagen;

import com.mrtrollnugnug.ropebridge.datagen.client.ModLanguageProvider;
import com.mrtrollnugnug.ropebridge.datagen.client.ModModelProvider;
import com.mrtrollnugnug.ropebridge.datagen.client.ModSoundProvider;
import com.mrtrollnugnug.ropebridge.datagen.server.ModAdvancementsProvider;
import com.mrtrollnugnug.ropebridge.datagen.server.ModBlockLoot;
import com.mrtrollnugnug.ropebridge.datagen.server.ModDataMapProvider;
import com.mrtrollnugnug.ropebridge.datagen.server.ModRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class RopeBridgeDataGen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK));
		event.recipe(ModRecipeProvider::new);
		event.advancement(ModAdvancementsProvider.ModAdvancementGenerator::new);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.addProvider(ModDataMapProvider::new);

		event.addProvider(ModLanguageProvider::new);
		event.addProvider(ModSoundProvider::new);
		event.addProvider(ModModelProvider::new);
	}

}
