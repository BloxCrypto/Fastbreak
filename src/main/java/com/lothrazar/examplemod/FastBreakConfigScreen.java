package com.lothrazar.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.common.ForgeConfigSpec;

public class FastBreakConfigScreen extends Screen {

  private final Screen parent;

  public FastBreakConfigScreen(Screen parent) {
    super(net.minecraft.network.chat.Component.literal("Fastbreak Config"));
    this.parent = parent;
  }

  @Override
  protected void init() {
    super.init();
    this.addRenderableWidget(Button.builder(net.minecraft.network.chat.Component.literal("Close"), button -> this.minecraft.setScreen(parent)).bounds(this.width / 2 - 50, this.height / 2 + 40, 100, 20).build());
  }

  @Override
  public void render(net.minecraft.client.gui.GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
    super.render(guiGraphics, mouseX, mouseY, partialTicks);
    guiGraphics.drawCenteredString(this.font, "Fastbreak Settings", this.width / 2, 40, 0xFFFFFF);
    guiGraphics.drawCenteredString(this.font, "Enabled: " + ConfigManager.ENABLE_FAST_BREAK.get(), this.width / 2, 80, 0xFFFFFF);
    guiGraphics.drawCenteredString(this.font, "Multiplier: " + ConfigManager.FAST_BREAK_MULTIPLIER.get(), this.width / 2, 100, 0xFFFFFF);
  }
}
