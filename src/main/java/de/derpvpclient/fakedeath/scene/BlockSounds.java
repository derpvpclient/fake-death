package de.derpvpclient.fakedeath.scene;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;

/**
 * The break, step, place, hit and fall sounds of blocks. Since 26.4 they are data (block sound sets) and no longer
 * constants in SoundEvents, but the sounds themselves are still there under the same names.
 */
public final class BlockSounds {
	public static final SoundEvent AMETHYST_BLOCK_HIT = of("block.amethyst_block.hit");
	public static final SoundEvent AMETHYST_BLOCK_PLACE = of("block.amethyst_block.place");
	public static final SoundEvent AMETHYST_CLUSTER_BREAK = of("block.amethyst_cluster.break");
	public static final SoundEvent AMETHYST_CLUSTER_PLACE = of("block.amethyst_cluster.place");
	public static final SoundEvent ANVIL_BREAK = of("block.anvil.break");
	public static final SoundEvent ANVIL_PLACE = of("block.anvil.place");
	public static final SoundEvent ANVIL_STEP = of("block.anvil.step");
	public static final SoundEvent AZALEA_LEAVES_BREAK = of("block.azalea_leaves.break");
	public static final SoundEvent AZALEA_LEAVES_STEP = of("block.azalea_leaves.step");
	public static final SoundEvent BASALT_BREAK = of("block.basalt.break");
	public static final SoundEvent CHAIN_BREAK = of("block.chain.break");
	public static final SoundEvent CHAIN_HIT = of("block.chain.hit");
	public static final SoundEvent CHAIN_PLACE = of("block.chain.place");
	public static final SoundEvent CHAIN_STEP = of("block.chain.step");
	public static final SoundEvent DEEPSLATE_BREAK = of("block.deepslate.break");
	public static final SoundEvent GLASS_BREAK = of("block.glass.break");
	public static final SoundEvent GLASS_HIT = of("block.glass.hit");
	public static final SoundEvent GRASS_STEP = of("block.grass.step");
	public static final SoundEvent GRAVEL_BREAK = of("block.gravel.break");
	public static final SoundEvent GRAVEL_FALL = of("block.gravel.fall");
	public static final SoundEvent GRAVEL_PLACE = of("block.gravel.place");
	public static final SoundEvent GRAVEL_STEP = of("block.gravel.step");
	public static final SoundEvent HONEY_BLOCK_FALL = of("block.honey_block.fall");
	public static final SoundEvent POINTED_DRIPSTONE_FALL = of("block.pointed_dripstone.fall");
	public static final SoundEvent POWDER_SNOW_BREAK = of("block.powder_snow.break");
	public static final SoundEvent POWDER_SNOW_PLACE = of("block.powder_snow.place");
	public static final SoundEvent POWDER_SNOW_STEP = of("block.powder_snow.step");
	public static final SoundEvent SAND_BREAK = of("block.sand.break");
	public static final SoundEvent SAND_STEP = of("block.sand.step");
	public static final SoundEvent SLIME_BLOCK_FALL = of("block.slime_block.fall");
	public static final SoundEvent SNOW_PLACE = of("block.snow.place");
	public static final SoundEvent SNOW_STEP = of("block.snow.step");
	public static final SoundEvent STONE_BREAK = of("block.stone.break");
	public static final SoundEvent STONE_HIT = of("block.stone.hit");
	public static final SoundEvent STONE_PLACE = of("block.stone.place");
	public static final SoundEvent STONE_STEP = of("block.stone.step");
	public static final SoundEvent SWEET_BERRY_BUSH_BREAK = of("block.sweet_berry_bush.break");
	public static final SoundEvent SWEET_BERRY_BUSH_PLACE = of("block.sweet_berry_bush.place");
	public static final SoundEvent WOOD_BREAK = of("block.wood.break");
	public static final SoundEvent WOOD_HIT = of("block.wood.hit");
	public static final SoundEvent WOOD_PLACE = of("block.wood.place");
	public static final SoundEvent WOOD_STEP = of("block.wood.step");
	public static final SoundEvent WOOL_BREAK = of("block.wool.break");

	private BlockSounds() {
	}

	/** What the block itself sounds like when it breaks, stone for a block without a break sound. */
	public static SoundEvent breaking(LevelReader level, Block block) {
		return block.defaultBlockState().getSounds(level).breakSound().map(Holder::value).orElse(STONE_BREAK);
	}

	private static SoundEvent of(String name) {
		return SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace(name));
	}
}
