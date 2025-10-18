package com.sniklz.xpconfig.mixin;

import com.sniklz.xpconfig.Config;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AdvancementRewards.class)
public class AdvancementMixin {

    @Redirect(
            method = "grant",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerPlayer;giveExperiencePoints(I)V"
            )
    )
    private void modifyXp(ServerPlayer player, int originalXp) {
        double multiplier = Config.ADVANCEMENTS_XP_MULTIPLIER.get(); // твой множитель, можно из конфига
        int xp = (int) (originalXp * multiplier);

        player.giveExperiencePoints(xp);
    }
}
