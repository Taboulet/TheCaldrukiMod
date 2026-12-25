import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const WCrineSpecial = {
	onConsume(event) {

		const dimension = event.source.dimension;
		dimension.runCommand("effect @p instant_health 1 67");
		dimension.runCommand("effect @p absorption 2 5");
		dimension.runCommand("effect @p regeneration 2 5");
	}
};

system.beforeEvents.startup.subscribe(({ itemComponentRegistry }) => {
	itemComponentRegistry.registerCustomComponent("thecaldrukiaddon:w_crine_special", WCrineSpecial);
});