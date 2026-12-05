import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const CreateCaldrukiaRightClick = {
	onPlayerInteract(event) {

		const entity = event.player;
		const x = event.block.location.x;
		const y = event.block.location.y;
		const z = event.block.location.z;
		const dimension = event.dimension;
		if (world.getDynamicProperty("IsCaldrukiaCreated")) { entity.setDynamicProperty("caldruki_previous_x", x);
			entity.setDynamicProperty("caldruki_previous_y", y);
			entity.setDynamicProperty("caldruki_previous_z", z);
			dimension.runCommand("tp @p 67000 285 67000"); } else { entity.setDynamicProperty("PlayerCaldrukiaCreationProcessTP", true); }
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:create_caldrukia_right_click", CreateCaldrukiaRightClick);
});