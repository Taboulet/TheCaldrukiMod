import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const OldCreateCaldrukia = {
	onPlayerInteract(event) {

		const dimension = event.dimension;
		dimension.runCommand("tp @p 67000 285 67000");
		system.runTimeout(() => {
			dimension.runCommand("fill 67001 280 67001 66999 280 66999 thecaldrukiaddon:dirt_druki");
			dimension.runCommand("tp @p 67000 285 67000");
			if (!(((dimension.getBlock({ x: 67000, y: 280, z: 67000 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
					BlockPermutation.resolve("thecaldrukiaddon:dirt_druki")?.type.id)) {
				system.runTimeout(() => {
					dimension.runCommand("fill 67001 280 67001 66999 280 66999 thecaldrukiaddon:dirt_druki");
					dimension.runCommand("tp @p 67000 285 67000");
					if (!(((dimension.getBlock({ x: 67000, y: 280, z: 67000 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
							BlockPermutation.resolve("thecaldrukiaddon:dirt_druki")?.type.id)) {
						system.runTimeout(() => {
							dimension.runCommand("fill 67001 280 67001 66999 280 66999 thecaldrukiaddon:dirt_druki");
							dimension.runCommand("tp @p 67000 285 67000");
							if (!(((dimension.getBlock({ x: 67000, y: 280, z: 67000 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("thecaldrukiaddon:dirt_druki")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("fill 67001 280 67001 66999 280 66999 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("tp @p 67000 285 67000");
								}, 20);
							}
						}, 20);
					}
				}, 20);
			}
		}, 60);
		system.runTimeout(() => {
			dimension.runCommand("fill 67000 280 67000 67035 270 67035 thecaldrukiaddon:dirt_druki");
			dimension.runCommand("fill 67000 270 67000 67035 247 67035 thecaldrukiaddon:stone_druki");
			dimension.runCommand("fill 67000 246 67000 67035 245 67035 bedrock");
			system.runTimeout(() => {
				if (!(((dimension.getBlock({ x: 67035, y: 246, z: 67035 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
						BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
					system.runTimeout(() => {
						dimension.runCommand("fill 67000 280 67000 67035 270 67035 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 67000 67035 247 67035 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 67000 67035 245 67035 bedrock");
					}, 40);
				}
			}, 40);
		}, 200);
		system.runTimeout(() => {
			dimension.runCommand("fill 67000 280 67000 66965 270 66965 thecaldrukiaddon:dirt_druki");
			dimension.runCommand("fill 67000 270 67000 66965 247 66965 thecaldrukiaddon:stone_druki");
			dimension.runCommand("fill 67000 246 67000 66965 245 66965 bedrock");
			system.runTimeout(() => {
				if (!(((dimension.getBlock({ x: 66965, y: 246, z: 66965 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
						BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
					system.runTimeout(() => {
						dimension.runCommand("fill 67000 280 67000 66965 270 66965 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 67000 66965 247 66965 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 67000 66965 245 66965 bedrock");
					}, 40);
				}
			}, 40);
		}, 200);
		system.runTimeout(() => {
			dimension.runCommand("fill 67000 280 67000 67035 270 66965 thecaldrukiaddon:dirt_druki");
			dimension.runCommand("fill 67000 270 67000 67035 247 66965 thecaldrukiaddon:stone_druki");
			dimension.runCommand("fill 67000 246 67000 67035 245 66965 bedrock");
			system.runTimeout(() => {
				if (!(((dimension.getBlock({ x: 67035, y: 246, z: 66965 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
						BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
					system.runTimeout(() => {
						dimension.runCommand("fill 67000 280 67000 67035 270 66965 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 67000 67035 247 66965 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 67000 67035 245 66965 bedrock");
					}, 40);
				}
			}, 40);
		}, 200);
		system.runTimeout(() => {
			dimension.runCommand("fill 67000 280 67000 66965 270 67035 thecaldrukiaddon:dirt_druki");
			dimension.runCommand("fill 67000 270 67000 66965 247 67035 thecaldrukiaddon:stone_druki");
			dimension.runCommand("fill 67000 246 67000 66965 245 67035 bedrock");
			system.runTimeout(() => {
				if (!(((dimension.getBlock({ x: 66965, y: 246, z: 67035 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
						BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
					system.runTimeout(() => {
						dimension.runCommand("fill 67000 280 67000 66965 270 67035 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 67000 66965 247 67035 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 67000 66965 245 67035 bedrock");
					}, 40);
				}
			}, 40);
		}, 200);
		system.runTimeout(() => {
			world.setDynamicProperty("IsCaldrukiaCreated", true);
			dimension.getBlock({ x: 67000, y: 275, z: 67000 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
		}, 240);
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:old_create_caldrukia", OldCreateCaldrukia);
});