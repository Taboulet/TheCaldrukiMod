import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";


const JonklAnchorRightClicked = {
	onUse(event) {

		const player = event.source;
		const usedItem = event.itemStack;
		if (!player) return;
		if (!usedItem) return;

		const viewHit = player.getBlockFromViewDirection({ maxDistance: 6 });
		if (viewHit && viewHit.block.typeId === "jonklanchorattempt:jonklanchor_portal") return;

		const equippable = player.getComponent("minecraft:equippable");
		if (!equippable) return;

		// Find the hand that is actually holding this item
		let slot = "Mainhand";
		let held = equippable.getEquipment(slot);
		if (!held) return;
		if (held.typeId !== usedItem.typeId) {
			slot = "Offhand";
			held = equippable.getEquipment(slot);
		}
		if (!held) return;
		if (held.typeId !== usedItem.typeId) return;

		// Bedrock only allows item NBT (dynamic properties) on non-stackable items
		const key = "jonkl:anchor";
		const useNbt = held.maxAmount === 1;
		let stored;
		if (useNbt) {
			try {
				stored = held.getDynamicProperty(key);
			} catch (e) {
				stored = undefined;
			}
		}
		if (stored === undefined) {
			stored = held.nameTag;
		}

		// Save when there is no anchor yet, or when the player is crouching
		if (stored === undefined || player.isSneaking) {
			const px = Math.round(player.location.x);
			const py = Math.round(player.location.y);
			const pz = Math.round(player.location.z);
			let dim = 0;
			if (player.dimension.id === "minecraft:nether") dim = 1;
			if (player.dimension.id === "minecraft:the_end") dim = 2;
			const value = px + ";" + py + ";" + pz + ";" + dim;
			let saved = false;
			if (useNbt) {
				try {
					held.setDynamicProperty(key, value);
					saved = true;
				} catch (e) {
					saved = false;
				}
			}
			if (!saved) {
				held.nameTag = value;
			}
			equippable.setEquipment(slot, held);
			player.sendMessage("\u00a7aAnchor saved: " + value);
			return;
		}

		// Otherwise teleport back to the stored anchor
		const parts = String(stored).split(";");
		if (parts.length !== 3 && parts.length !== 4) return;
		const ax = Number(parts[0]);
		const ay = Number(parts[1]);
		const az = Number(parts[2]);
		const dim = parts.length === 4 ? Number(parts[3]) : 0;
		if (isNaN(ax)) return;
		if (isNaN(ay)) return;
		if (isNaN(az)) return;
		if (isNaN(dim)) return;

		const dimName = dim === 1 ? "minecraft:nether" : (dim === 2 ? "minecraft:the_end" : "minecraft:overworld");
		player.teleport({ x: ax + 0.5, y: ay, z: az + 0.5 }, { dimension: world.getDimension(dimName) });
		equippable.setEquipment(slot, held);
		player.sendMessage("\u00a7bTeleported to " + stored);

	}
};

system.beforeEvents.startup.subscribe(({ itemComponentRegistry }) => {
	itemComponentRegistry.registerCustomComponent("thecaldrukiaddon:jonkl_anchor_right_clicked", JonklAnchorRightClicked);
});