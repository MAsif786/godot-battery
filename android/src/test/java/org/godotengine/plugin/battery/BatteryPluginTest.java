//
// © 2026-present https://github.com/MAsif786
//

package org.godotengine.plugin.battery;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class BatteryPluginTest {

	@Test
	public void percent() {
		assertEquals(50, BatteryPlugin.percentOf(100, 200));
		assertEquals(-1, BatteryPlugin.percentOf(-1, 100));
		assertEquals(-1, BatteryPlugin.percentOf(10, 0));
	}

	@Test
	public void current() {
		assertEquals(1500, BatteryPlugin.currentMaOf(1_500_000L));
		assertEquals(1500, BatteryPlugin.currentMaOf(-1_500_000L));
		assertEquals(450, BatteryPlugin.currentMaOf(450L));
		assertEquals(-1, BatteryPlugin.currentMaOf(0L));
		assertEquals(-1, BatteryPlugin.currentMaOf(Long.MIN_VALUE));
	}
}
