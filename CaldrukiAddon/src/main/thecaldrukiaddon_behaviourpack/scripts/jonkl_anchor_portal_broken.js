import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const JonklAnchorPortalBroken = {
	onPlayerBreak(event) {

		const pos = event.block.location;
		const key = "jonkl:portal:" + event.dimension.id + ":" + Math.floor(pos.x) + ":" + Math.floor(pos.y) + ":" + Math.floor(pos.z);

		// Clear this portal's stored destination when it is broken
		system.run(() => {
			try {
				world.setDynamicProperty(key, undefined);
			} catch (e) {}
		});

	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:jonkl_anchor_portal_broken", JonklAnchorPortalBroken);
});