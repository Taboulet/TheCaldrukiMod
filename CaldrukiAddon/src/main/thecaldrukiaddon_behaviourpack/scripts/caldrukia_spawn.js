import { world, system, BlockPermutation, ItemStack } from "@minecraft/server";

system.runInterval(() => {
	var CoordinateX = 0;
	var CoordinateZ = 0;
	var MobSelection = 0;
	if (Math.round(Math.random() * 1000) == 100) { if (Math.random() == 1) { CoordinateX = Math.round(Math.random() * 10) * 3 * (-
			1); } else { CoordinateX = Math.round(Math.random() * 10) * 3; } if (Math.random() == 1) { CoordinateZ = Math.round(Math.random() * 10) * 3 * (-
				1); } else { CoordinateZ = Math.round(Math.random() * 10) * 3; } MobSelection = Math.ceil(Math.random() * 10); if (MobSelection == 1) { world
				.getDimension("overworld").runCommand(("summon thecaldrukiaddon:evi " + ((67000 + CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 +
					CoordinateX))))))); } else { if (MobSelection == 2) { world.getDimension("overworld").runCommand(("summon thecaldrukiaddon:capt " + ((67000 +
					CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 + CoordinateX))))))); } else { if (MobSelection == 3) { world.getDimension("overworld")
						.runCommand(("summon thecaldrukiaddon:weird_ahh_crying_face " + ((67000 + CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 +
							CoordinateX))))))); } else { if (MobSelection == 4) { world.getDimension("overworld").runCommand((
							"summon thecaldrukiaddon:weird_ahh_crying_face " + ((67000 + CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 + CoordinateX)))))
							)); } else { if (MobSelection == 5) { world.getDimension("overworld").runCommand(("summon thecaldrukiaddon:calzoski_dog " + ((67000 +
								CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 + CoordinateX))))))); } else { if (MobSelection == 6) { world.getDimension("overworld")
									.runCommand(("summon thecaldrukiaddon:calzoski_dog " + ((67000 + CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 +
									CoordinateX))))))); } else { if (MobSelection >= 7) { world.getDimension("overworld").runCommand(("summon thecaldrukiaddon:hamsterdam " + (
										(67000 + CoordinateZ) + "" + (" " + (282 + "" + (" " + (67000 + CoordinateX))))))); } } } } } } } }
}, 1);