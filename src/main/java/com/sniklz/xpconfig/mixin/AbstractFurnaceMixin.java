package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceMixin {

    @Inject(method = "createExperience", at = @At("HEAD"), cancellable = true)
    private static void modifyCreateExperience(ServerLevel level, Vec3 pos, int recipeIndex, float experience, CallbackInfo ci) {
        double multiplier = Config.SMELTING_XP_MULTIPLIER.get();
        double totalXp = recipeIndex * experience * multiplier;

        int xp = Mth.floor(totalXp);
        double frac = Mth.frac(totalXp);
        if (frac != 0.0F && Math.random() < frac) xp++;

        ExperienceOrb.award(level, pos, xp);
        ci.cancel();
    }
}
