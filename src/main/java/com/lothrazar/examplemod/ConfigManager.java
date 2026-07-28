package com.lothrazar.examplemod;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;
import net.minecraftforge.common.ForgeConfigSpec.DoubleValue;

public class ConfigManager {

  private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
  public static final BooleanValue ENABLE_FAST_BREAK;
  public static final DoubleValue FAST_BREAK_MULTIPLIER;
  private static final ForgeConfigSpec CONFIG;

  static {
    BUILDER.comment("Mod settings").push(ModMain.MODID);
    ENABLE_FAST_BREAK = BUILDER.comment("Enable the fast-break mechanic").define("enabled", true);
    FAST_BREAK_MULTIPLIER = BUILDER.comment("Mining speed multiplier applied while breaking blocks").defineInRange("speedMultiplier", 4.0d, 1.0d, 64.0d);
    BUILDER.pop();
    CONFIG = BUILDER.build();
  }

  public ConfigManager() {
  }

  public static ForgeConfigSpec getConfigSpec() {
    return CONFIG;
  }
}
