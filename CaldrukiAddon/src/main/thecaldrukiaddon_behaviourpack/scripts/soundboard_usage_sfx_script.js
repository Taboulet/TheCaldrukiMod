import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const SoundboardUsageSfxScript = {
	onPlayerInteract(event) {

		const entity = event.player;
		const x = event.block.location.x;
		const y = event.block.location.y;
		const z = event.block.location.z;
		const dimension = event.dimension;
		if (false) { if (entity.getDynamicProperty("SoundboardSelection") <= 5) { entity.setDynamicProperty("SoundboardSelection", entity
					.getDynamicProperty("SoundboardSelection") + 1); } else { entity.setDynamicProperty("SoundboardSelection", 0); } } else {
			if (entity.getDynamicProperty("SoundboardSelection") == 0) {
				dimension.playSound("thecaldrukiaddon:adrian-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
			if (entity.getDynamicProperty("SoundboardSelection") == 1) {
				dimension.playSound("thecaldrukiaddon:enrique-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
			if (entity.getDynamicProperty("SoundboardSelection") == 2) {
				dimension.playSound("thecaldrukiaddon:grinder-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
			if (entity.getDynamicProperty("SoundboardSelection") == 3) {
				dimension.playSound("thecaldrukiaddon:far-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
			if (entity.getDynamicProperty("SoundboardSelection") == 4) {
				dimension.playSound("thecaldrukiaddon:salte-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
			if (entity.getDynamicProperty("SoundboardSelection") == 5) {
				dimension.playSound("thecaldrukiaddon:syfm-sb", { x: x, y: y, z: z }, { volume: 1, pitch: 1 });
			}
		}
	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:soundboard_usage_sfx_script", SoundboardUsageSfxScript);
});