package com.buuz135.findme.mixin;

import com.buuz135.findme.client.HighlightRenderer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class MixinLevelRenderer {

    @Inject(at = @At("TAIL"), method = "render")
    private void findme_onRender(GraphicsResourceAllocator resourceAllocator, boolean renderOutline, 
            CameraRenderState cameraState,
            GpuBufferSlice terrainFog, Vector4f fogColor, boolean shouldRenderSky, boolean consistentDepthRequired,
            CallbackInfo ci) {

        HighlightRenderer.render(cameraState.cameraEntityPartialTicks);
    }
}