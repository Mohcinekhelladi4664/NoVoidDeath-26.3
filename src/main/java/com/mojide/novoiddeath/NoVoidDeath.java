package com.mojide.novoiddeath;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.player.Player;

public class NoVoidDeath implements ModInitializer {
    @Override
    public void onInitialize() {
        // Return false to cancel the damage: only void damage, only Creative players.
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !(entity instanceof Player player
                        && player.isCreative()
                        && source.is(DamageTypes.FELL_OUT_OF_WORLD)));
    }
}
