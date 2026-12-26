package net.silkmc.silk.commands.mixin.client;

import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.silkmc.silk.commands.internal.ClientCommandHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class MixinClientCommonPacketListenerImpl {

    @Inject(
        method = "handleCommands",
        at = @At("RETURN")
    )
    private void onHandleCommands(ClientboundCommandsPacket packet, CallbackInfo ci) {
        if ((Object) this instanceof ClientPacketListener listener) {
            ClientCommandHandler.INSTANCE.applyCommands(listener);
        }
    }
}
