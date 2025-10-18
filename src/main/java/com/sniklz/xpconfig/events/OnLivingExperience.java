package com.sniklz.xpconfig.events;

import com.sniklz.xpconfig.Config;
import com.sniklz.xpconfig.XpConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;

@EventBusSubscriber(modid = XpConfig.MODID)
public class OnLivingExperience {

    @SubscribeEvent
    public static void onLivingExperienceDrop(LivingExperienceDropEvent event) {
        if (event.getAttackingPlayer() != null) {
            int originalXP = event.getDroppedExperience();

            int multipliedXP = (int) Math.round(originalXP * Config.MOB_XP_MULTIPLIER.get());

            event.setDroppedExperience(multipliedXP);
        }
    }

}
