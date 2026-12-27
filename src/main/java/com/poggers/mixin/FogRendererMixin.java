package com.poggers.mixin;

import com.poggers.utils.FogUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogRendererMixin {

    @Inject(
        method = "setupFog",
        at = @At("RETURN"),
        cancellable = true
    )
    private void onSetupFog(
            Camera camera,
            int renderDistanceInChunks,
            DeltaTracker deltaTracker,
            float darkenWorldAmount,
            ClientLevel level,
            boolean extraFlag,
            CallbackInfoReturnable<FogData> cir
    ) {
        if (!FogUtils.shouldRemoveFog(level)) {
            return;
        }

        removeFog(cir.getReturnValue());
    }

    @Inject(
        method = "updateBuffer(Lnet/minecraft/client/renderer/fog/FogData;)V",
        at = @At("HEAD")
    )
    private void onUpdateBuffer(
            FogData fog,
            CallbackInfo ci
    ) {
        ClientLevel level = Minecraft.getInstance().level;

        if (level == null || !FogUtils.shouldRemoveFog(level)) {
            return;
        }

        removeFog(fog);
    }

    private static void removeFog(FogData fog) {
        if (fog == null) {
            return;
        }

        fog.renderDistanceStart = Float.MAX_VALUE;
        fog.renderDistanceEnd = Float.MAX_VALUE;

        fog.environmentalStart = Float.MAX_VALUE;
        fog.environmentalEnd = Float.MAX_VALUE;

        fog.skyEnd = Float.MAX_VALUE;
        fog.cloudEnd = Float.MAX_VALUE;
    }
}
