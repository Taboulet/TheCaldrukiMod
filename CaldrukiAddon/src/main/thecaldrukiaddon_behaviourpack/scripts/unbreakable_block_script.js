import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const UnbreakableBlockScript = {
	onBreak(event) {

		const block = event.brokenBlockPermutation;
		const x = event.block.location.x;
		const y = event.block.location.y;
		const z = event.block.location.z;
		const dimension = event.dimension;
		if (x >= 66500 && x <= 67500) { dimension.getBlock({ x: x, y: y, z: z })?.setPermutation(block); }
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:unbreakable_block_script", UnbreakableBlockScript);
});