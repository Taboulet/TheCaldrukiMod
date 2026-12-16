import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


system.runInterval(() => {
	var Spawn_CreationX = 0;
	var Spawn_CreationZ = 0;
	var MobTypeCaldrukiaCreation = 0;
	for (const entity of world.getPlayers()) {
		const x = entity.location.x;
		const y = entity.location.y;
		const z = entity.location.z;
		const dimension = entity.dimension;
		if (entity.getDynamicProperty("PlayerCaldrukiaCreationProcessTP")) {
			if (world.getDynamicProperty("IsCaldrukiaCreated")) { entity.setDynamicProperty("PlayerCaldrukiaCreationProcessTP", false); } else {
				dimension.runCommand("tp @p 67000 285 67000");
				dimension.runCommand("fill 67005 280 67005 66995 280 66995 thecaldrukiaddon:dirt_druki");
				if (((dimension.getBlock({ x: 67000, y: 280, z: 67000 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
					BlockPermutation.resolve("thecaldrukiaddon:dirt_druki")?.type.id) {
					entity.setDynamicProperty("PlayerCaldrukiaCreationProcessTP", false);
					dimension.runCommand("title @p title Creating Caldrukia...");
					dimension.runCommand("title @p subtitle Please wait while we create Caldrukia for you");
					dimension.runCommand("effect @p blindness 18 67");
					dimension.runCommand("effect @p slowness 18 67");
					dimension.runCommand("effect @p slow_falling 18 67");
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
								}, 20);
							}
						}, 20);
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
								}, 20);
							}
						}, 20);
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
								}, 20);
							}
						}, 20);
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
								}, 20);
							}
						}, 20);
					}, 20);
					system.runTimeout(() => {
						dimension.getBlock({ x: 67000, y: 275, z: 67000 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
						dimension.getBlock({ x: 66965, y: 275, z: 67035 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
						dimension.getBlock({ x: 67035, y: 275, z: 66965 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
						dimension.getBlock({ x: 67035, y: 275, z: 67035 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
						dimension.getBlock({ x: 66965, y: 275, z: 66965 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:caldrukia_mob_spawner"));
						dimension.runCommand("tp @p 67000 285 67000");
					}, 20);
					system.runTimeout(() => {
						dimension.getBlock({ x: 67000, y: 281, z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 1), y: 281, z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 1), y: 281, z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 2), y: 281, z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 2), y: 281, z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 2), y: (281 + 1), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 2), y: (281 + 1), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 2), y: (281 + 2), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 2), y: (281 + 2), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 2), y: (281 + 3), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 2), y: (281 + 3), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 2), y: (281 + 4), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 2), y: (281 + 4), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 + 1), y: (281 + 4), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: (67000 - 1), y: (281 + 4), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: 67000, y: (281 + 4), z: 66997 })?.setPermutation(BlockPermutation.resolve("thecaldrukiaddon:jonklerium"));
						dimension.getBlock({ x: 67000, y: (281 + 1), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: 67000, y: (281 + 2), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: 67000, y: (281 + 3), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 - 1), y: (281 + 1), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 - 1), y: (281 + 2), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 - 1), y: (281 + 3), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 + 1), y: (281 + 1), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 + 1), y: (281 + 2), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
						dimension.getBlock({ x: (67000 + 1), y: (281 + 3), z: 66997 })?.setPermutation(BlockPermutation.resolve(
							"thecaldrukiaddon:caldrukia_portal_frame"));
					}, 20);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 67000 285 66965");
						dimension.runCommand("fill 67000 280 66965 66965 270 66930 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 280 66965 67035 270 66930 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 66965 66965 247 66930 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 270 66965 67035 247 66930 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 66965 66965 245 66930 bedrock");
						dimension.runCommand("fill 67000 246 66965 67035 245 66930 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 66965, y: 246, z: 66930 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("fill 67000 280 66965 66965 270 66930 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67000 280 66965 67035 270 66930 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67000 270 66965 66965 247 66930 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67000 270 66965 67035 247 66930 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67000 246 66965 66965 245 66930 bedrock");
									dimension.runCommand("fill 67000 246 66965 67035 245 66930 bedrock");
								}, 5);
							}
						}, 5);
					}, 80);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 66965 285 67000");
						dimension.runCommand("fill 66965 280 67000 66930 270 67035 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 66965 280 67000 66930 270 66965 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 66965 270 67000 66930 247 67035 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 66965 270 67000 66930 247 66965 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 66965 246 67000 66930 245 67035 bedrock");
						dimension.runCommand("fill 66965 246 67000 66930 245 66965 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 66930, y: 246, z: 66965 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 66965 285 67000");
									dimension.runCommand("fill 66965 280 67000 66930 270 67035 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 66965 280 67000 66930 270 66965 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 66965 270 67000 66930 247 67035 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 66965 270 67000 66930 247 66965 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 66965 246 67000 66930 245 67035 bedrock");
									dimension.runCommand("fill 66965 246 67000 66930 245 66965 bedrock");
								}, 5);
							}
						}, 5);
					}, 95);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 67000 285 67035");
						dimension.runCommand("fill 67000 280 67035 66965 270 67070 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 280 67035 67035 270 67070 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67000 270 67035 66965 247 67070 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 270 67035 67035 247 67070 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67000 246 67035 66965 245 67070 bedrock");
						dimension.runCommand("fill 67000 246 67035 67035 245 67070 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 67035, y: 246, z: 67070 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 67000 285 67035");
									dimension.runCommand("fill 67000 280 67035 66965 270 67070 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67000 280 67035 67035 270 67070 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67000 270 67035 66965 247 67070 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67000 270 67035 67035 247 67070 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67000 246 67035 66965 245 67070 bedrock");
									dimension.runCommand("fill 67000 246 67035 67035 245 67070 bedrock");
								}, 5);
							}
						}, 5);
					}, 110);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 67035 285 67000");
						dimension.runCommand("fill 67035 280 67000 67070 270 67035 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67035 280 67000 67070 270 66965 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67035 270 67000 67070 247 67035 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67035 270 67000 67070 247 66965 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67035 246 67000 67070 245 67035 bedrock");
						dimension.runCommand("fill 67035 246 67000 67070 245 66965 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 67070, y: 246, z: 66965 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 67035 285 67000");
									dimension.runCommand("fill 67035 280 67000 67070 270 67035 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67035 280 67000 67070 270 66965 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67035 270 67000 67070 247 67035 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67035 270 67000 67070 247 66965 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67035 246 67000 67070 245 67035 bedrock");
									dimension.runCommand("fill 67035 246 67000 67070 245 66965 bedrock");
								}, 5);
							}
						}, 5);
					}, 125);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 67035 285 66965");
						dimension.runCommand("fill 67035 280 66965 67070 270 66930 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67035 270 66965 67070 247 66930 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67035 246 66965 67070 245 66930 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 67070, y: 246, z: 66930 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 67035 285 66965");
									dimension.runCommand("fill 67035 280 66965 67070 270 66930 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67035 270 66965 67070 247 66930 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67035 246 66965 67070 245 66930 bedrock");
								}, 5);
							}
						}, 5);
					}, 150);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 66965 285 66965");
						dimension.runCommand("fill 66965 280 66965 66930 270 66930 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 66965 270 66965 66930 247 66930 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 66965 246 66965 66930 245 66930 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 66930, y: 246, z: 66930 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 66965 285 66965");
									dimension.runCommand("fill 66965 280 66965 66930 270 66930 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 66965 270 66965 66930 247 66930 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 66965 246 66965 66930 245 66930 bedrock");
								}, 5);
							}
						}, 5);
					}, 165);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 66965 285 67035");
						dimension.runCommand("fill 66965 280 67035 66930 270 67070 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 66965 270 67035 66930 247 67070 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 66965 246 67035 66930 245 67070 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 66930, y: 246, z: 67070 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 66965 285 67035");
									dimension.runCommand("fill 66965 280 67035 66930 270 67070 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 66965 270 67035 66930 247 67070 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 66965 246 67035 66930 245 67070 bedrock");
								}, 5);
							}
						}, 5);
					}, 180);
					system.runTimeout(() => {
						dimension.runCommand("tp @p 67035 285 67035");
						dimension.runCommand("fill 67035 280 67035 67070 270 67070 thecaldrukiaddon:dirt_druki");
						dimension.runCommand("fill 67035 270 67035 67070 247 67070 thecaldrukiaddon:stone_druki");
						dimension.runCommand("fill 67035 246 67035 67070 245 67070 bedrock");
						system.runTimeout(() => {
							if (!(((dimension.getBlock({ x: 67070, y: 246, z: 67070 })?.permutation) ?? BlockPermutation.resolve("minecraft:air"))?.type.id ===
									BlockPermutation.resolve("minecraft:bedrock")?.type.id)) {
								system.runTimeout(() => {
									dimension.runCommand("tp @p 67035 285 67035");
									dimension.runCommand("fill 67035 280 67035 67070 270 67070 thecaldrukiaddon:dirt_druki");
									dimension.runCommand("fill 67035 270 67035 67070 247 67070 thecaldrukiaddon:stone_druki");
									dimension.runCommand("fill 67035 246 67035 67070 245 67070 bedrock");
								}, 5);
							}
						}, 5);
					}, 195);
					system.runTimeout(() => {
						world.setDynamicProperty("IsCaldrukiaCreated", true);
						dimension.runCommand("tp @p 67000 285 67000");
						dimension.runCommand("msg @p Caldrukia was created succesfully");
						dimension.playSound("thecaldrukiaddon:caldruki-vibe", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
					}, 210);
					system.runTimeout(() => {
						dimension.spawnEntity("thecaldrukiaddon:evi", { x: (67000 + Math.round(Math.random() * 10) * 3), y: 282, z: (67000 + Math.round(Math
							.random() * 10) * 3 * (-1)) });
						dimension.spawnEntity("thecaldrukiaddon:capt", { x: (67000 + Math.round(Math.random() * 10) * 3), y: 282, z: (67000 + Math.round(Math
								.random() * 10) * 3 * (-1)) });
						dimension.spawnEntity("thecaldrukiaddon:hamsterdam", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (67000 + Math
								.round(Math.random() * 10) * 3 * (-1)) });
						dimension.spawnEntity("thecaldrukiaddon:hamsterdam", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (67000 + Math
								.round(Math.random() * 10) * 3 * (-1)) });
						dimension.spawnEntity("thecaldrukiaddon:hamsterdam", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (67000 + Math
								.round(Math.random() * 10) * 3 * (-1)) });
						dimension.spawnEntity("thecaldrukiaddon:calzoski_dog", { x: (67000 + Math.round(Math.random() * 10) * 3), y: 282, z: (67000 + Math.round(
								Math.random() * 10) * 3) });
						dimension.spawnEntity("thecaldrukiaddon:calzoski_dog", { x: (67000 + Math.round(Math.random() * 10) * 3), y: 282, z: (67000 + Math.round(
								Math.random() * 10) * 3) });
						dimension.spawnEntity("thecaldrukiaddon:weird_ahh_crying_face", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (
								67000 + Math.round(Math.random() * 10) * 3) });
						dimension.spawnEntity("thecaldrukiaddon:weird_ahh_crying_face", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (
								67000 + Math.round(Math.random() * 10) * 3) });
						dimension.spawnEntity("thecaldrukiaddon:caldruki_boss", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (67000 + Math
								.round(Math.random() * 10) * 3) });
						dimension.spawnEntity("thecaldrukiaddon:galaxy_note", { x: (67000 + Math.round(Math.random() * 10) * 3 * (-1)), y: 282, z: (67000 + Math
								.round(Math.random() * 10) * 3) });
					}, 225);
				}
			}
		}
	}
}, 1);