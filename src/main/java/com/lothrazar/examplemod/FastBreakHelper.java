package com.lothrazar.examplemod;

public final class FastBreakHelper {

  private FastBreakHelper() {
  }

  public static float applyMultiplier(float baseSpeed, float multiplier) {
    return baseSpeed * Math.max(1.0f, multiplier);
  }
}
