import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const KeyWhenFinishedUsing = {
	onConsume(event) {

		const dimension = event.source.dimension;
		dimension.runCommand("damage @p 2 anvil");
	}
};

system.beforeEvents.startup.subscribe(({ itemComponentRegistry }) => {
	itemComponentRegistry.registerCustomComponent("thecaldrukiaddon:key_when_finished_using", KeyWhenFinishedUsing);
});