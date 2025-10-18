package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FishingHook.class)
public class FishingMixin {

    @ModifyArg(
            method = "retrieve",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ExperienceOrb;<init>(Lnet/minecraft/world/level/Level;DDDI)V"
            ),
            index = 4
    )
    private int modifyFishingXp(int originalXp) {
        double multiplier = Config.FISHING_XP_MULTIPLIER.get(); // твой множитель из "мультиплаера"
        int newXp = (int) Math.round(originalXp * multiplier);
        return Math.max(newXp, 1);
    }

}
