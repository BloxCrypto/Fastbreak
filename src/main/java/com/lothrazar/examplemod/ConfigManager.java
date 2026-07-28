package com.lothrazar.examplemod;

import com.lothrazar.library.config.ConfigTemplate;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;
import net.minecraftforge.common.ForgeConfigSpec.DoubleValue;

public class ConfigManager extends ConfigTemplate {

  private static ForgeConfigSpec CONFIG;
  public static BooleanValue ENABLE_FAST_BREAK;
  public static DoubleValue FAST_BREAK_MULTIPLIER;

  static {
    final ForgeConfigSpec.Builder BUILDER = builder();
    BUILDER.comment("Mod settings").push(ModMain.MODID);
    ENABLE_FAST_BREAK = BUILDER.comment("Enable the fast-break mechanic").define("enabled", true);
    FAST_BREAK_MULTIPLIER = BUILDER.comment("Mining speed multiplier applied while breaking blocks").defineInRange("speedMultiplier", 4.0d, 1.0d, 64.0d);
    BUILDER.pop();
    CONFIG = BUILDER.build();
  }

  public ConfigManager() {
    CONFIG.setConfig(setup(ModMain.MODID));
  }
}
