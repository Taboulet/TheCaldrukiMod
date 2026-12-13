package net.taboulet.caldrukimod.network;

import net.taboulet.caldrukimod.procedures.JonklanchorButtonSet4Procedure;
import net.taboulet.caldrukimod.procedures.JonklanchorButtonSet3Procedure;
import net.taboulet.caldrukimod.procedures.JonklanchorButtonSet2Procedure;
import net.taboulet.caldrukimod.procedures.JonklanchorButtonSet1Procedure;
import net.taboulet.caldrukimod.procedures.JonklanchorButtonSet0Procedure;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public record JonklanchortestButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<JonklanchortestButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, "jonklanchortest_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, JonklanchortestButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, JonklanchortestButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new JonklanchortestButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<JonklanchortestButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final JonklanchortestButtonMessage message, final ServerPlayNetworking.Context context) {
		context.server().execute(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z));
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 1) {

			JonklanchorButtonSet0Procedure.execute(entity);
		}
		if (buttonID == 2) {

			JonklanchorButtonSet1Procedure.execute(entity);
		}
		if (buttonID == 3) {

			JonklanchorButtonSet2Procedure.execute(entity);
		}
		if (buttonID == 4) {

			JonklanchorButtonSet3Procedure.execute(entity);
		}
		if (buttonID == 5) {

			JonklanchorButtonSet4Procedure.execute(entity);
		}
	}
}