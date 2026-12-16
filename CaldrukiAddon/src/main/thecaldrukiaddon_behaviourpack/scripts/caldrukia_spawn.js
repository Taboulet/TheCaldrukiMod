import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const CaldrukiaSpawn = {
	onRandomTick(event) {
		var CoordinateX = 0;
		var CoordinateZ = 0;
		var MobSelection = 0;
		const dimension = event.dimension;
		world.sendMessage("Debug : Mob Spawned in Caldrukia");
		if (world.getDynamicProperty("IsCaldrukiaCreated")) { if (Math.random() == 1) { CoordinateX = Math.round(Math.random() * 10) * 3 * (-
				1); } else { CoordinateX = Math.round(Math.random() * 10) * 3; } if (Math.random() == 1) { CoordinateZ = Math.round(Math.random() * 10) * 3 * (-
					1); } else { CoordinateZ = Math.round(Math.random() * 10) * 3; } MobSelection = Math.ceil(Math.random() * 10); if (MobSelection ==
				1) { dimension.spawnEntity("thecaldrukiaddon:evi", { x: (67000 + CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } else { if (MobSelection ==
					2) { dimension.spawnEntity("thecaldrukiaddon:capt", { x: (67000 + CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } else { if (
						MobSelection == 3) { dimension.spawnEntity("thecaldrukiaddon:weird_ahh_crying_face", { x: (67000 + CoordinateZ), y: 282, z: (67000 +
								CoordinateX) }); } else { if (MobSelection == 4) { dimension.spawnEntity("thecaldrukiaddon:weird_ahh_crying_face", { x: (67000 +
									CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } else { if (MobSelection == 5) { dimension.spawnEntity(
								"thecaldrukiaddon:calzoski_dog", { x: (67000 + CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } else { if (MobSelection == 6) { dimension
										.spawnEntity("thecaldrukiaddon:calzoski_dog", { x: (67000 + CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } else { if (MobSelection >=
										7) { dimension.spawnEntity("thecaldrukiaddon:hamsterdam", { x: (67000 + CoordinateZ), y: 282, z: (67000 + CoordinateX) }); } } } } } } } }
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:caldrukia_spawn", CaldrukiaSpawn);
});