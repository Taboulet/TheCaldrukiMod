import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const JonklAnchorPortalRightClicked = {
	onPlayerInteract(event) {

		const player = event.player;
		if (!player) return;

		const ANCHOR = "thecaldrukiaddon:jonklanchor";
		const pos = event.block.location;

		const equippable = player.getComponent("minecraft:equippable");
		if (!equippable) return;

		// Reads the destination from the item NBT, no name required
		function readAnchor(stack) {
			if (!stack) return undefined;
			if (stack.typeId !== ANCHOR) return undefined;
			try {
				const direct = stack.getDynamicProperty("jonkl:anchor");
				if (direct !== undefined && direct !== null && direct !== "") return String(direct);
			} catch (e) {}
			try {
				const ids = stack.getDynamicPropertyIds();
				for (const id of ids) {
					if (String(id).toLowerCase().indexOf("anchor") >= 0) {
						const value = stack.getDynamicProperty(id);
						if (value !== undefined && value !== null && value !== "") return String(value);
					}
				}
			} catch (e) {}
			// Last resort only: old items may still keep the value in the name
			if (stack.nameTag !== undefined && stack.nameTag !== null && stack.nameTag !== "") return String(stack.nameTag);
			return undefined;
		}

		let held = equippable.getEquipment("Mainhand");
		if (!held || held.typeId !== ANCHOR) {
			const off = equippable.getEquipment("Offhand");
			if (off && off.typeId === ANCHOR) held = off;
		}
		const isAnchor = held !== undefined && held.typeId === ANCHOR;

		let itemName;
		if (isAnchor) {
			itemName = readAnchor(held);
			if (itemName === undefined) {
				try {
					const inv = player.getComponent("minecraft:inventory");
					if (inv && inv.container) {
						itemName = readAnchor(inv.container.getItem(player.selectedSlotIndex));
					}
				} catch (e) {}
			}
			if (itemName === undefined) {
				try {
					const offSlot = equippable.getEquipmentSlot("Offhand");
					if (offSlot) itemName = readAnchor(offSlot.getItem());
				} catch (e) {}
			}
		}
		const hasItemName = itemName !== undefined && itemName !== null && itemName !== "";

		const key = "jonkl:portal:" + event.dimension.id + ":" + Math.floor(pos.x) + ":" + Math.floor(pos.y) + ":" + Math.floor(pos.z);
		const storedRaw = world.getDynamicProperty(key);
		const portalTarget = (storedRaw === undefined || storedRaw === null) ? undefined : String(storedRaw);
		const hasPortalTarget = portalTarget !== undefined && portalTarget !== "";

		// Right-click with a Jonklanchor that has an anchor: bind its destination to the portal
		if (isAnchor && hasItemName) {
			if (hasPortalTarget && portalTarget === itemName) {
				player.sendMessage("\u00a7cThis portal already has this destination.");
				return;
			}
			world.setDynamicProperty(key, itemName);
			player.sendMessage("\u00a7aPortal destination set: " + itemName);
			return;
		}

		// No destination stored: show a red error
		if (!hasPortalTarget) {
			player.sendMessage("\u00a7cThis portal has no destination set. Right-click it with a Jonklanchor that has saved an anchor.");
			return;
		}

		// Teleport to the stored destination
		const parts = portalTarget.split(";");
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
		player.sendMessage("\u00a7bTeleported to " + portalTarget);

	}
};

system.beforeEvents.startup.subscribe(({ blockComponentRegistry }) => {
	blockComponentRegistry.registerCustomComponent("thecaldrukiaddon:jonkl_anchor_portal_right_clicked", JonklAnchorPortalRightClicked);
});