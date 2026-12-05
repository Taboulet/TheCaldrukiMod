import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const MakeCaldrukiaPortal = {
	onPlayerInteract(event) {

		const x = event.block.location.x;
		const y = event.block.location.y;
		const z = event.block.location.z;
		const dimension = event.dimension;
		dimension.getBlock({ x: x, y: y, z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 1), y: y, z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 1), y: y, z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 2), y: y, z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 2), y: y, z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 2), y: (y + 1), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 2), y: (y + 1), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 2), y: (y + 2), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 2), y: (y + 2), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 2), y: (y + 3), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 2), y: (y + 3), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 2), y: (y + 4), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 2), y: (y + 4), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x + 1), y: (y + 4), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: (x - 1), y: (y + 4), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: x, y: (y + 4), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
		dimension.getBlock({ x: x, y: (y + 1), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: x, y: (y + 2), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: x, y: (y + 3), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x - 1), y: (y + 1), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x - 1), y: (y + 2), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x - 1), y: (y + 3), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x + 1), y: (y + 1), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x + 1), y: (y + 2), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
		dimension.getBlock({ x: (x + 1), y: (y + 3), z: z })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_portal_frame"));
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:make_caldrukia_portal", MakeCaldrukiaPortal);
});