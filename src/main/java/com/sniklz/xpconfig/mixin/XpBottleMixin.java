package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.world.entity.projectile.ThrownExperienceBottle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ThrownExperienceBottle.class)
public class XpBottleMixin {

    @ModifyArg(
            method = "onHit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ExperienceOrb;awardWithDirection(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)V"
            ),
            index = 3
    )
    private int modifyBottleXpAmount(int originalXp) {
        double multiplier = Config.BOTTLE_XP_MULTIPLIER.get();
        int newXp = (int) Math.round(originalXp * multiplier);
        return Math.max(newXp, 1);
    }
}
