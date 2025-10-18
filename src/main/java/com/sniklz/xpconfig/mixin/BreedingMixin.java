package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Animal.class)
public class BreedingMixin {

    @ModifyArg(
            method = "finalizeSpawnChildFromBreeding",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ExperienceOrb;<init>(Lnet/minecraft/world/level/Level;DDDI)V"
            ),
            index = 4
    )
    private int modifyBreedingXp(int originalXp) {
        double multiplier = Config.BREEDING_XP_MULTIPLIER.get();
        int newXp = (int) Math.round(originalXp * multiplier);
        return Math.max(newXp, 1);
    }
}
