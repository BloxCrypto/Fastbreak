package com.lothrazar.examplemod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class PlayerMiningSpeedHandler {

  @SubscribeEvent
  public void onBreakSpeed(PlayerEvent.BreakSpeed event) {
    if (!ConfigManager.ENABLE_FAST_BREAK.get()) {
      return;
    }

    Player player = event.getEntity();
    ItemStack heldItem = player.getMainHandItem();
    if (heldItem.isEmpty()) {
      return;
    }

    BlockState state = event.getState();
    if (state == null) {
      return;
    }

    float multiplier = ConfigManager.FAST_BREAK_MULTIPLIER.get().floatValue();
    event.setNewSpeed(FastBreakHelper.applyMultiplier(event.getNewSpeed(), multiplier));
  }
}
