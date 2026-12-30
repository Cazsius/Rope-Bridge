package com.mrtrollnugnug.ropebridge.datagen.server;

import com.mrtrollnugnug.ropebridge.handler.ContentHandler;
import com.mrtrollnugnug.ropebridge.lib.Constants;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public class ModRecipeProvider extends RecipeProvider {

	public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
		super(recipeOutput, advancementOutput);
	}

	@Override
	protected void buildRecipes() {
		shaped(RecipeCategory.TOOLS, ContentHandler.bridge_builder.get())
			.pattern("TBH")
			.define('T', ContentHandler.bridge_builder_hook.get())
			.define('B', ContentHandler.bridge_builder_barrel.get())
			.define('H', ContentHandler.bridge_builder_handle.get())
			.unlockedBy("has_hook", has(ContentHandler.bridge_builder_hook.get()))
			.unlockedBy("has_barrel", has(ContentHandler.bridge_builder_barrel.get()))
			.unlockedBy("has_handle", has(ContentHandler.bridge_builder_handle.get()))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.bridge_builder_barrel.get())
			.pattern("III")
			.pattern("RRR")
			.pattern("III")
			.define('I', Tags.Items.INGOTS_IRON)
			.define('R', ContentHandler.rope.get())
			.unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
			.unlockedBy("has_rope", has(ContentHandler.rope.get()))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.bridge_builder_handle.get())
			.pattern("I F")
			.pattern("RG ")
			.pattern("IWW")
			.define('I', Tags.Items.INGOTS_IRON)
			.define('F', Items.FLINT_AND_STEEL)
			.define('R', ContentHandler.rope.get())
			.define('G', Items.GUNPOWDER)
			.define('W', ItemTags.PLANKS)
			.unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
			.unlockedBy("has_flint_and_steel", has(Items.FLINT_AND_STEEL))
			.unlockedBy("has_rope", has(ContentHandler.rope.get()))
			.unlockedBy("has_gunpowder", has(Items.GUNPOWDER))
			.unlockedBy("has_planks", has(ItemTags.PLANKS))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.bridge_builder_hook.get())
			.pattern("I  ")
			.pattern("III")
			.pattern("I  ")
			.define('I', Tags.Items.INGOTS_IRON)
			.unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.ladder_builder.get())
			.pattern("TBH")
			.define('T', ContentHandler.ladder_hook.get())
			.define('B', ContentHandler.bridge_builder_barrel.get())
			.define('H', ContentHandler.bridge_builder_handle.get())
			.unlockedBy("has_ladder_hook", has(ContentHandler.ladder_hook.get()))
			.unlockedBy("has_bridge_builder_barrel", has(ContentHandler.bridge_builder_barrel.get()))
			.unlockedBy("has_bridge_builder_handle", has(ContentHandler.bridge_builder_handle.get()))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.ladder_hook.get())
			.pattern("R  ")
			.pattern("III")
			.pattern("I  ")
			.define('I', Tags.Items.INGOTS_IRON)
			.define('R', ContentHandler.rope.get())
			.unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
			.unlockedBy("has_rope", has(ContentHandler.rope.get()))
			.save(output);

		shaped(RecipeCategory.MISC, ContentHandler.rope.get(), 8)
			.pattern("SV")
			.pattern("VS")
			.pattern("SV")
			.define('S', Items.STRING)
			.define('V', Items.VINE)
			.unlockedBy("has_string", has(Items.STRING))
			.unlockedBy("has_vine", has(Items.VINE))
			.save(output);

		shapeless(RecipeCategory.MISC, Items.STRING, 4)
			.requires(Items.WOOL.white())
			.unlockedBy("has_white_wool", has(Items.WOOL.white()))
			.save(output, Constants.modLoc("string").toString());
	}
}
