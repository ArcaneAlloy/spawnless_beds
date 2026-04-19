package me.khajiitos.spawnlessbeds;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerSetSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(SpawnlessBeds.MOD_ID)
public class SpawnlessBeds {
    public static final String MOD_ID = "spawnlessbeds";

    public SpawnlessBeds() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onPlayerSetSpawn(PlayerSetSpawnEvent event) {
        // Cancel any attempt to set the spawn point (including from sleeping in a bed)
        event.setCanceled(true);
    }
}
