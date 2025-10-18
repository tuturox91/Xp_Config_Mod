package com.sniklz.xpconfig.events;

import com.sniklz.xpconfig.Config;
import com.sniklz.xpconfig.XpConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.GrindstoneEvent;

@EventBusSubscriber(modid = XpConfig.MODID)
public class onGrindStone {

    @SubscribeEvent
    public static void onGrindstoneTake(GrindstoneEvent.OnTakeItem event) {
        int originalXP = event.getXp();

        int multipliedXP = (int) (originalXP * Config.GRINDSTONE_XP_MULTIPLIER.get());

        event.setXp(multipliedXP);
    }
}
