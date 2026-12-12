import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const JonklAnchorPortalRightClicked = {
	onPlayerInteract(event) {

		const player = event.player;
		if (!player) return;

		const ANCHOR = "jonklanchorattempt:jonklanchor";
		const pos = event.block.location;

		const equippable = player.getComponent("minecraft:equippable");
		if (!equippable) return;

		let held = equippable.getEquipment("Mainhand");
		if (!held || held.typeId !== ANCHOR) {
			const off = equippable.getEquipment("Offhand");
			if (off && off.typeId === ANCHOR) held = off;
		}
		const isAnchor = held !== undefined && held.typeId === ANCHOR;

		let itemName;
		if (isAnchor) {
			if (held.maxAmount === 1) {
				try {
					itemName = held.getDynamicProperty("jonkl:anchor");
				} catch (e) {
					itemName = undefined;
				}
			}
			if (itemName === undefined) {
				itemName = held.nameTag;
			}
			if (itemName !== undefined && itemName !== null) {
				itemName = String(itemName);
			}
		}
		const hasItemName = itemName !== undefined && itemName !== null && itemName !== "";

		const key = "jonkl:portal:" + event.dimension.id + ":" + Math.floor(pos.x) + ":" + Math.floor(pos.y) + ":" + Math.floor(pos.z);
		const storedRaw = world.getDynamicProperty(key);
		const portalName = (storedRaw === undefined || storedRaw === null) ? undefined : String(storedRaw);
		const hasPortalName = portalName !== undefined && portalName !== "";

		// Right-click with a named Jonklanchor: bind its destination to the portal
		if (isAnchor && hasItemName) {
			if (hasPortalName && portalName === itemName) {
				player.sendMessage("\u00a7cThis portal already has this destination.");
				return;
			}
			world.setDynamicProperty(key, itemName);
			player.sendMessage("\u00a7aPortal destination set: " + itemName);
			return;
		}

		// No destination stored: show a red error
		if (!hasPortalName) {
			player.sendMessage("\u00a7cThis portal has no destination set. Right-click it with a named Jonklanchor.");
			return;
		}

		// Teleport to the stored destination
		const parts = portalName.split(";");
		if (parts.length !== 3 && parts.length !== 4) {
			player.sendMessage("\u00a7cThis portal destination is invalid.");
			return;
		}
		const ax = Number(parts[0]);
		const ay = Number(parts[1]);
		const az = Number(parts[2]);
		const dim = parts.length === 4 ? Number(parts[3]) : 0;
		if (isNaN(ax) || isNaN(ay) || isNaN(az) || isNaN(dim)) {
			player.sendMessage("\u00a7cThis portal destination is invalid.");
			return;
		}
		const dimName = dim === 1 ? "minecraft:nether" : (dim === 2 ? "minecraft:the_end" : "minecraft:overworld");
		player.teleport({ x: ax + 0.5, y: ay, z: az + 0.5 }, { dimension: world.getDimension(dimName) });
		player.sendMessage("\u00a7bTeleported to " + portalName);

	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:jonkl_anchor_portal_right_clicked", JonklAnchorPortalRightClicked);
});