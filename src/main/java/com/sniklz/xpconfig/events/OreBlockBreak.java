package com.sniklz.xpconfig.events;

import com.sniklz.xpconfig.Config;
import com.sniklz.xpconfig.XpConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = XpConfig.MODID)
public class OreBlockBreak {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        LevelAccessor level = event.getLevel();
        BlockState state = event.getState();
        Block block = state.getBlock();
        BlockPos pos = event.getPos();
        ItemStack tool = player.getMainHandItem();
        BlockEntity blockEntity = level.getBlockEntity(pos);

        if (block.builtInRegistryHolder().is(Tags.Blocks.ORES)) {
            int originalXp = state.getExpDrop(level, pos, blockEntity, player, tool);
            int newXp = (int) Math.round(originalXp * Config.MINING_XP_MULTIPLIER.get());

            if (!level.isClientSide()) {
                player.giveExperiencePoints(newXp);
            }
        }
    }
}
