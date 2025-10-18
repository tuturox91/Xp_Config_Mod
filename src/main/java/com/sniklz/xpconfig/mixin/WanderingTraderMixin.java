package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.world.entity.npc.WanderingTrader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(WanderingTrader.class)
public class WanderingTraderMixin {

    @ModifyArg(
            method = "rewardTradeXp",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ExperienceOrb;<init>(Lnet/minecraft/world/level/Level;DDDI)V"
            ),
            index = 4
    )
    private int modifyFishingXp(int originalXp) {
        double multiplier = Config.TRADING_XP_MULTIPLIER.get();
        int newXp = (int) Math.round(originalXp * multiplier);
        return Math.max(newXp, 1);
    }
}
