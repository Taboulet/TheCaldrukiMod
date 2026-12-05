import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


system.runInterval(() => {

	for (const entity of world.getPlayers()) {
		const dimension = entity.dimension;
		if (entity.getDynamicProperty("PlayerCaldrukiaCreationProcessTP")) {
			dimension.runCommand("tp @p 67000 285 67000");
			dimension.runCommand("fill 67005 280 67005 66995 280 66995 thecaldrukiaddon:dirt_druki");
			if (((dimension.getBlock({ x: 67000, y: 280, z: 67000 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
				BlockPermutation.resolve("thecaldrukiaddon:dirt_druki")?.type.id) {
				entity.setDynamicProperty("PlayerCaldrukiaCreationProcessTP", false);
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
				}, 20);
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
				}, 20);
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
				}, 20);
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
				}, 20);
				system.runTimeout(() => {
					dimension.getBlock({ x: 67000, y: 275, z: 67000 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
					dimension.runCommand("tp @p 67000 285 67000");
				}, 20);
				world.setDynamicProperty("IsCaldrukiaCreated", true);
			}
		}
	}
}, 1);