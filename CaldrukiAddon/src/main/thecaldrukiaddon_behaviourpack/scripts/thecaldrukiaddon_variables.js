import { world, system } from "@minecraft/server";

function initVariable(obj, key, defaultValue) {
	const v = obj.getDynamicProperty(key);
	if (v === undefined)
		obj.setDynamicProperty(key, defaultValue);
	return obj.getDynamicProperty(key);
}

function initPlayer(player) {
	initVariable(world, "caldruki_previous_x", 0);
	initVariable(world, "caldruki_previous_y", 0);
	initVariable(world, "caldruki_previous_z", 0);
	initVariable(world, "PlayerCaldrukiaCreationProcessTP", false);
	initVariable(world, "caldruki_previous_dimension", 0);
	initVariable(world, "SoundboardSelection", 0);
}

system.run(() => {
	initVariable(world, "IsCaldrukiaCreated", false);
	world.getPlayers().forEach(initPlayer);
	world.afterEvents.playerJoin.subscribe(({ player }) => initPlayer(player));
});