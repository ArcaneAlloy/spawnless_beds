package me.khajiitos.spawnlessbeds.mixin;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {

    // m_9208_ is the SRG name for setRespawnPosition in 1.20.1
    @Inject(method = {"setRespawnPosition", "m_9208_"}, at = @At("HEAD"), cancellable = true)
    public void cancelSetRespawnPosition(CallbackInfo ci) {
        ci.cancel();
    }
}
