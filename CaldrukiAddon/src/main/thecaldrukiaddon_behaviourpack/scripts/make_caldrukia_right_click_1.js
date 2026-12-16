import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const MakeCaldrukiaRightClick1 = {
	onPlayerInteract(event) {

		const entity = event.player;
		const x = event.block.location.x;
		const y = event.block.location.y;
		const z = event.block.location.z;
		const dimension = event.dimension;
		if (world.getDynamicProperty("IsCaldrukiaCreated")) {
			if (x >= 66500 && x <= 67500) { if (entity.getDynamicProperty("caldruki_previous_x") == 0 && entity.getDynamicProperty("caldruki_previous_y") ==
					0) { dimension.runCommand("msg @p No return coordinates found, did you tp yourself to Caldrukia with commands?"); } else { if (entity
						.getDynamicProperty("caldruki_previous_dimension") == 0) { world.getDimension("overworld").runCommand(("tp @p " + (entity.getDynamicProperty(
							"caldruki_previous_x") + "" + (" " + (entity.getDynamicProperty("caldruki_previous_y") + "" + (" " + (entity.getDynamicProperty(
							"caldruki_previous_z") + "")))))));
						dimension.runCommand("stopsound @p"); } else { if (entity.getDynamicProperty("caldruki_previous_dimension") == 1) { world.getDimension(
								"nether").runCommand(("tp @p " + (entity.getDynamicProperty("caldruki_previous_x") + "" + (" " + (entity.getDynamicProperty(
								"caldruki_previous_y") + "" + (" " + (entity.getDynamicProperty("caldruki_previous_z") + "")))))));
							dimension.runCommand("stopsound @p"); } else { world.getDimension("the_end").runCommand(("tp @p " + (entity.getDynamicProperty(
								"caldruki_previous_x") + "" + (" " + (entity.getDynamicProperty("caldruki_previous_y") + "" + (" " + (entity.getDynamicProperty(
								"caldruki_previous_z") + "")))))));
							dimension.runCommand("stopsound @p"); } } } } else {
				dimension.playSound("thecaldrukiaddon:caldruki-vibe", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
				entity.setDynamicProperty("caldruki_previous_x", x);
				entity.setDynamicProperty("caldruki_previous_y", y);
				entity.setDynamicProperty("caldruki_previous_z", z);
				entity.setDynamicProperty("caldruki_previous_dimension", Number(entity.dimension.id === "minecraft:nether" ? 1 : entity.dimension.id ===
					"minecraft:the_end" ? 2 : 0));
				dimension.runCommand("tp @p 67000 285 67000");
				world.getDimension("overworld").runCommand("tp @p 67000 285 67000");
			}
		} else { entity.setDynamicProperty("caldruki_previous_y", y);
			entity.setDynamicProperty("caldruki_previous_z", z);
			entity.setDynamicProperty("caldruki_previous_x", x);
			entity.setDynamicProperty("caldruki_previous_dimension", Number(entity.dimension.id === "minecraft:nether" ? 1 : entity.dimension.id ===
				"minecraft:the_end" ? 2 : 0));
			world.getDimension("overworld").runCommand("tp @p 67000 285 67000");
			entity.setDynamicProperty("PlayerCaldrukiaCreationProcessTP", true); }
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:make_caldrukia_right_click_1", MakeCaldrukiaRightClick1);
});