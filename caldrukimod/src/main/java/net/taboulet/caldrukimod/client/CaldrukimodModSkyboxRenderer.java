package net.taboulet.caldrukimod.client;

import org.joml.Vector4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4f;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelTerrainRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import java.util.OptionalDouble;
import java.util.Optional;

import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;

@Environment(EnvType.CLIENT)
public class CaldrukimodModSkyboxRenderer {
	private static GpuBuffer sunBuffer;
	private static GpuBuffer moonBuffer;
	private static GpuBuffer skyboxBuffer;
	private static final ResourceKey CALDRUKIA = ResourceKey.create(Registries.DIMENSION, Identifier.parse("caldrukimod:caldrukia"));
	private static AbstractTexture CALDRUKIA_SKYBOX_TEXTURE;
	private static final Identifier CALDRUKIA_SKYBOX = Identifier.parse("caldrukimod:textures/skybox/caldrukia.png");
	private static AbstractTexture CALDRUKIA_SUN_TEXTURE;
	private static final Identifier CALDRUKIA_SUN = Identifier.parse("caldrukimod:textures/jonklerfromtmu.png");
	private static final Identifier CALDRUKIA_MOON = Identifier.parse("caldrukimod:textures/jonklerfromtmu.png");
	private static AbstractTexture CALDRUKIA_MOON_TEXTURE;

	private static void initBuffers() {
		if (sunBuffer == null)
			sunBuffer = buildSunBuffer();
		if (moonBuffer == null)
			moonBuffer = buildMoonBuffer();
		if (skyboxBuffer == null)
			skyboxBuffer = buildSkyboxBuffer();
	}

	private static void initTextures() {
		Minecraft mc = Minecraft.getInstance();

		if (CALDRUKIA_SKYBOX_TEXTURE == null)
			CALDRUKIA_SKYBOX_TEXTURE = mc.getTextureManager().getTexture(CALDRUKIA_SKYBOX);

		if (CALDRUKIA_SUN_TEXTURE == null)
			CALDRUKIA_SUN_TEXTURE = mc.getTextureManager().getTexture(CALDRUKIA_SUN);

		if (CALDRUKIA_MOON_TEXTURE == null)
			CALDRUKIA_MOON_TEXTURE = mc.getTextureManager().getTexture(CALDRUKIA_MOON);
	}

	public static void renderSky() {
		ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
			initTextures();
			initBuffers();
		});
		LevelRenderEvents.BEFORE_RENDER_PASS.register(context -> {
			Minecraft mc = Minecraft.getInstance();
			PoseStack poseStack = new PoseStack();
			if (mc.player == null)
				return;
			if (CALDRUKIA_SKYBOX_TEXTURE == null || CALDRUKIA_SUN_TEXTURE == null || CALDRUKIA_MOON_TEXTURE == null)
				return;
			if (mc.player.level().dimension() == CALDRUKIA) {
				renderCustomSkybox(CALDRUKIA_SKYBOX_TEXTURE);
				renderCustomSun(context, poseStack, CALDRUKIA_SUN_TEXTURE);
				renderCustomMoon(context, poseStack, CALDRUKIA_MOON_TEXTURE);
			}
		});
	}

	public static void renderCustomSun(LevelTerrainRenderContext event, PoseStack poseStack, AbstractTexture texture) {
		Minecraft mc = Minecraft.getInstance();
		SkyRenderState state = event.levelState().skyRenderState;
		poseStack.pushPose();
		poseStack.rotateDegrees(Axis.YP, -90.0F);
		poseStack.rotate(Axis.XP, state.sunAngle);
		Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
		modelViewStack.pushMatrix();
		modelViewStack.mul(poseStack.last().pose());
		modelViewStack.translate(0.0F, 100.0F, 0.0F);
		modelViewStack.scale(30.0F, 1.0F, 30.0F);
		Matrix4f modelViewMatrix = new Matrix4f(modelViewStack);
		modelViewStack.popMatrix();
		GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms().writeTransform(modelViewMatrix, new Vector4f(1.0F, 1.0F, 1.0F, state.rainBrightness));
		GpuTextureView color = mc.gameRenderer.mainRenderTarget().getColorTextureView();
		GpuTextureView depth = mc.gameRenderer.mainRenderTarget().getDepthTextureView();
		GpuBuffer indexBuffer = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).getBuffer(6);
		try (RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "caldrukimod Sun", color, Optional.empty(), depth, OptionalDouble.empty())) {
			renderPass.setPipeline(RenderSystem.getCompiledPipeline(RenderPipelines.CELESTIAL));
			RenderSystem.bindDefaultUniforms(renderPass);
			renderPass.setUniform("DynamicTransforms", dynamicTransforms);
			renderPass.setUniform("Sampler0", texture.getTextureView(), texture.getSampler());
			renderPass.setVertexBuffer(0, sunBuffer.slice());
			renderPass.setIndexBuffer(indexBuffer, RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).type());
			renderPass.drawIndexed(6, 1, 0, 0, 0);
		}
		poseStack.popPose();
	}

	public static void renderCustomMoon(LevelTerrainRenderContext event, PoseStack poseStack, AbstractTexture texture) {
		Minecraft mc = Minecraft.getInstance();
		SkyRenderState state = event.levelState().skyRenderState;
		poseStack.pushPose();
		poseStack.rotateDegrees(Axis.YP, -90.0F);
		poseStack.rotate(Axis.XP, state.moonAngle);
		Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
		modelViewStack.pushMatrix();
		modelViewStack.mul(poseStack.last().pose());
		modelViewStack.translate(0.0F, 100.0F, 0.0F);
		modelViewStack.scale(20.0F, 1.0F, 20.0F);
		Matrix4f modelViewMatrix = new Matrix4f(modelViewStack);
		modelViewStack.popMatrix();
		GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms().writeTransform(modelViewMatrix, new Vector4f(1.0F, 1.0F, 1.0F, state.rainBrightness));
		GpuTextureView color = mc.gameRenderer.mainRenderTarget().getColorTextureView();
		GpuTextureView depth = mc.gameRenderer.mainRenderTarget().getDepthTextureView();
		GpuBuffer indexBuffer = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).getBuffer(6);
		int baseVertex = state.moonPhase.index() * 4;
		try (RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "caldrukimod Moon", color, Optional.empty(), depth, OptionalDouble.empty())) {
			renderPass.setPipeline(RenderSystem.getCompiledPipeline(RenderPipelines.CELESTIAL));
			RenderSystem.bindDefaultUniforms(renderPass);
			renderPass.setUniform("DynamicTransforms", dynamicTransforms);
			renderPass.setUniform("Sampler0", texture.getTextureView(), texture.getSampler());
			renderPass.setVertexBuffer(0, moonBuffer.slice());
			renderPass.setIndexBuffer(indexBuffer, RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).type());
			renderPass.drawIndexed(6, 1, 0, baseVertex, 0);
		}
		poseStack.popPose();
	}

	public static void renderCustomSkybox(AbstractTexture texture) {
		Minecraft mc = Minecraft.getInstance();
		GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms().writeTransform(RenderSystem.getModelViewMatrixCopy());
		GpuTextureView color = mc.gameRenderer.mainRenderTarget().getColorTextureView();
		GpuTextureView depth = mc.gameRenderer.mainRenderTarget().getDepthTextureView();
		GpuBuffer indexBuffer = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).getBuffer(36);
		try (RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "caldrukimod Skybox", color, Optional.empty(), depth, OptionalDouble.empty())) {
			renderPass.setPipeline(RenderSystem.getCompiledPipeline(RenderPipelines.END_SKY));
			RenderSystem.bindDefaultUniforms(renderPass);
			renderPass.setUniform("DynamicTransforms", dynamicTransforms);
			renderPass.setUniform("Sampler0", texture.getTextureView(), texture.getSampler());
			renderPass.setVertexBuffer(0, skyboxBuffer.slice());
			renderPass.setIndexBuffer(indexBuffer, RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).type());
			renderPass.drawIndexed(36, 1, 0, 0, 0);
		}
	}

	private static GpuBuffer buildSunBuffer() {
		VertexFormat format = DefaultVertexFormat.POSITION_TEX;
		try (ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(4 * format.getVertexSize())) {
			BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, format);
			bufferBuilder.addVertex(-1.0F, 0.0F, -1.0F).setUv(0.0F, 0.0F);
			bufferBuilder.addVertex(1.0F, 0.0F, -1.0F).setUv(1.0F, 0.0F);
			bufferBuilder.addVertex(1.0F, 0.0F, 1.0F).setUv(1.0F, 1.0F);
			bufferBuilder.addVertex(-1.0F, 0.0F, 1.0F).setUv(0.0F, 1.0F);
			try (MeshData mesh = bufferBuilder.buildOrThrow()) {
				return RenderSystem.getDevice().createBuffer(() -> "caldrukimod Sun", 32, mesh.vertexBuffer());
			}
		}
	}

	private static GpuBuffer buildMoonBuffer() {
		VertexFormat format = DefaultVertexFormat.POSITION_TEX;
		try (ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(8 * 4 * format.getVertexSize())) {
			BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, format);
			for (int k = 0; k < 8; k++) {
				int l = k % 4;
				int i1 = k / 4 % 2;
				float f13 = (float) (l) / 4.0F;
				float f14 = (float) (i1) / 2.0F;
				float f15 = (float) (l + 1) / 4.0F;
				float f16 = (float) (i1 + 1) / 2.0F;
				bufferBuilder.addVertex(-1.0F, 0.0F, -1.0F).setUv(f15, f16);
				bufferBuilder.addVertex(1.0F, 0.0F, -1.0F).setUv(f13, f16);
				bufferBuilder.addVertex(1.0F, 0.0F, 1.0F).setUv(f13, f14);
				bufferBuilder.addVertex(-1.0F, 0.0F, 1.0F).setUv(f15, f14);
			}
			try (MeshData mesh = bufferBuilder.buildOrThrow()) {
				return RenderSystem.getDevice().createBuffer(() -> "caldrukimod Moon", 32, mesh.vertexBuffer());
			}
		}
	}

	private static GpuBuffer buildSkyboxBuffer() {
		VertexFormat format = DefaultVertexFormat.POSITION_TEX_COLOR;
		try (ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(24 * format.getVertexSize())) {
			BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, format);
			float distance = 100.0F;
			float size = 100.0F;
			int color = 0xFFFFFFFF;
			addSkyboxFace(bufferBuilder, -size, distance, -size, 1.0F / 4.0F, 1.0F / 3.0F, size, distance, -size, 2.0F / 4.0F, 1.0F / 3.0F, size, distance, size, 2.0F / 4.0F, 0.0F, -size, distance, size, 1.0F / 4.0F, 0.0F, color);
			addSkyboxFace(bufferBuilder, -size, -distance, -size, 1.0F / 4.0F, 2.0F / 3.0F, -size, -distance, size, 1.0F / 4.0F, 3.0F / 3.0F, size, -distance, size, 2.0F / 4.0F, 3.0F / 3.0F, size, -distance, -size, 2.0F / 4.0F, 2.0F / 3.0F, color);
			addSkyboxFace(bufferBuilder, -distance, -size, size, 0.0F, 2.0F / 3.0F, -distance, -size, -size, 1.0F / 4.0F, 2.0F / 3.0F, -distance, size, -size, 1.0F / 4.0F, 1.0F / 3.0F, -distance, size, size, 0.0F, 1.0F / 3.0F, color);
			addSkyboxFace(bufferBuilder, -size, -size, -distance, 1.0F / 4.0F, 2.0F / 3.0F, size, -size, -distance, 2.0F / 4.0F, 2.0F / 3.0F, size, size, -distance, 2.0F / 4.0F, 1.0F / 3.0F, -size, size, -distance, 1.0F / 4.0F, 1.0F / 3.0F, color);
			addSkyboxFace(bufferBuilder, distance, -size, -size, 2.0F / 4.0F, 2.0F / 3.0F, distance, -size, size, 3.0F / 4.0F, 2.0F / 3.0F, distance, size, size, 3.0F / 4.0F, 1.0F / 3.0F, distance, size, -size, 2.0F / 4.0F, 1.0F / 3.0F, color);
			addSkyboxFace(bufferBuilder, size, -size, distance, 3.0F / 4.0F, 2.0F / 3.0F, -size, -size, distance, 4.0F / 4.0F, 2.0F / 3.0F, -size, size, distance, 4.0F / 4.0F, 1.0F / 3.0F, size, size, distance, 3.0F / 4.0F, 1.0F / 3.0F, color);
			try (MeshData meshData = bufferBuilder.buildOrThrow()) {
				return RenderSystem.getDevice().createBuffer(() -> "caldrukimod Skybox", 40, meshData.vertexBuffer());
			}
		}
	}

	private static void addSkyboxFace(BufferBuilder bufferBuilder, float x1, float y1, float z1, float u1, float v1, float x2, float y2, float z2, float u2, float v2, float x3, float y3, float z3, float u3, float v3, float x4, float y4, float z4,
			float u4, float v4, int color) {
		bufferBuilder.addVertex(x1, y1, z1).setUv(u1, v1).setColor(color);
		bufferBuilder.addVertex(x2, y2, z2).setUv(u2, v2).setColor(color);
		bufferBuilder.addVertex(x3, y3, z3).setUv(u3, v3).setColor(color);
		bufferBuilder.addVertex(x4, y4, z4).setUv(u4, v4).setColor(color);
	}
}