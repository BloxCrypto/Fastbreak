package com.lothrazar.examplemod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FastBreakHelperTest {
  @Test
  void appliesMultiplierToMiningSpeed() {
    assertEquals(12.0f, FastBreakHelper.applyMultiplier(3.0f, 4.0f), 0.001f);
  }
}
