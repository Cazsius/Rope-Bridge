package com.mrtrollnugnug.ropebridge.datagen.server;

import com.mrtrollnugnug.ropebridge.handler.ContentHandler;
import com.mrtrollnugnug.ropebridge.lib.Constants;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.EnterBlockTrigger;
import net.minecraft.advancements.triggers.ImpossibleTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public class ModAdvancementsProvider{

	public static class ModAdvancementGenerator extends AdvancementSubProvider {
		private final HolderGetter<Block> blocks;

		public ModAdvancementGenerator(BootstrapContext<Advancement> output) {
			super(output);
			this.blocks = output.lookup(Registries.BLOCK);
		}

		@Override
		public void generate() {
			//Root advancement
			AdvancementHolder root = Advancement.Builder.advancement()
				.display(rootDisplay(ContentHandler.rope.get(), advancementPrefix("root.title"),
					advancementPrefix("root.desc"), Identifier.withDefaultNamespace("textures/block/oak_log_top.png")))
				.addCriterion("air", EnterBlockTrigger.TriggerInstance.entersBlock(blocks, Blocks.AIR))
				.save(output, rootID("root"));

			//Craft Bridge Builder Advancement
			AdvancementHolder craftBridge = Advancement.Builder.advancement()
				.parent(root)
				.display(simpleDisplay(ContentHandler.bridge_builder.get(), "craft_bridge_builder"))
				.addCriterion("craft_bridge_builder", InventoryChangeTrigger.TriggerInstance.hasItems(ContentHandler.bridge_builder.get()))
				.save(output, rootID("craft_bridge_builder"));

			//Build Bridge Advancement
			AdvancementHolder buildBridge = Advancement.Builder.advancement()
				.parent(craftBridge)
				.display(simpleDisplay(ContentHandler.oak_bridge.get(), "build_bridge"))
				.addCriterion("build_ladder", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()))
				.save(output, rootID("build_bridge"));


			//Craft Bridge Builder Advancement
			AdvancementHolder craftLadder = Advancement.Builder.advancement()
				.parent(root)
				.display(simpleDisplay(ContentHandler.ladder_builder.get(), "craft_ladder_builder"))
				.addCriterion("craft_ladder_builder", InventoryChangeTrigger.TriggerInstance.hasItems(ContentHandler.ladder_builder.get()))
				.save(output, rootID("craft_ladder_builder"));

			//Build Bridge Advancement
			AdvancementHolder buildLadder = Advancement.Builder.advancement()
				.parent(craftLadder)
				.display(simpleDisplay(ContentHandler.oak_rope_ladder.get(), "build_ladder"))
				.addCriterion("build_ladder", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()))
				.save(output, rootID("build_ladder"));
		}

		/**
		 * Generate a root DisplayInfo object.
		 *
		 * @param icon       The icon to use.
		 * @param titleKey   The title key.
		 * @param descKey    The description key.
		 * @param background The background texture.
		 * @return The DisplayInfo object.
		 */
		protected static DisplayInfo rootDisplay(ItemLike icon, String titleKey, String descKey, Identifier background) {
			return new DisplayInfo(new ItemStackTemplate(icon.asItem()),
				Component.translatable(titleKey),
				Component.translatable(descKey),
				Optional.of(new ClientAsset.ResourceTexture(background)), AdvancementType.TASK, true, false, false);
		}

		/**
		 * Generate a simple DisplayInfo object.
		 *
		 * @param icon The icon to use.
		 * @param name The name of the advancement.
		 * @return The DisplayInfo object.
		 */
		protected static DisplayInfo simpleDisplay(ItemLike icon, String name) {
			return new DisplayInfo(new ItemStackTemplate(icon.asItem()),
				Component.translatable(advancementPrefix(name + ".title")),
				Component.translatable(advancementPrefix(name + ".desc")),
				Optional.empty(), AdvancementType.TASK, true, false, false);
		}

		/**
		 * Generate an advancement prefix.
		 *
		 * @param name The name of the advancement.
		 * @return The prefix.
		 */
		private static String advancementPrefix(String name) {
			return "advancement." + Constants.MOD_ID + "." + name;
		}

		/**
		 * Generate a root advancement ID.
		 *
		 * @param name The name of the advancement.
		 * @return The advancement ID.
		 */
		private static String rootID(String name) {
			return Constants.modLoc("main/" + name).toString();
		}
	}
}
