import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const WeirdAhhCryingFaceUseSpecial = {
	onConsume(event) {

		const dimension = event.source.dimension;
		dimension.runCommand("effect @p minecraft:instant_health 1 67 true");
	}
};

system.beforeEvents.startup.subscribe(({ itemComponentRegistry }) => {
	itemComponentRegistry.registerCustomComponent("thecaldrukiaddon:weird_ahh_crying_face_use_special", WeirdAhhCryingFaceUseSpecial);
});