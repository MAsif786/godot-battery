//
// © 2026-present https://github.com/MAsif786
//

package org.godotengine.plugin.battery;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

import java.util.HashSet;
import java.util.Set;

import org.godotengine.godot.Dictionary;
import org.godotengine.godot.Godot;
import org.godotengine.godot.plugin.GodotPlugin;
import org.godotengine.godot.plugin.SignalInfo;
import org.godotengine.godot.plugin.UsedByGodot;


/**
 * Reads the battery. Android needs no permission for this: the battery state is a "sticky" broadcast that any app may
 * read. Nothing is stored or sent anywhere.
 */
public class BatteryPlugin extends GodotPlugin {
	public static final String CLASS_NAME = BatteryPlugin.class.getSimpleName();
	static final String BATTERY_CHANGED_SIGNAL = "battery_changed";

	private BroadcastReceiver receiver;

	public BatteryPlugin(Godot godot) {
		super(godot);
	}

	@Override
	public String getPluginName() {
		return CLASS_NAME;
	}

	@Override
	public Set<SignalInfo> getPluginSignals() {
		Set<SignalInfo> signals = new HashSet<>();
		signals.add(new SignalInfo(BATTERY_CHANGED_SIGNAL, Dictionary.class));
		return signals;
	}

	/** The current battery state, or an empty dictionary when the device gives none. */
	@UsedByGodot
	public Dictionary get_battery() {
		Context context = context();
		if (context == null) {
			return new Dictionary();
		}
		return read(context, context.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED)));
	}

	/** Starts emitting battery_changed whenever Android reports a change. */
	@UsedByGodot
	public void start_monitoring() {
		Context context = context();
		if (context == null || receiver != null) {
			return;
		}
		receiver = new BroadcastReceiver() {
			@Override
			public void onReceive(Context c, Intent intent) {
				emitSignal(BATTERY_CHANGED_SIGNAL, read(c, intent));
			}
		};
		context.registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
	}

	@UsedByGodot
	public void stop_monitoring() {
		Context context = context();
		if (context != null && receiver != null) {
			context.unregisterReceiver(receiver);
		}
		receiver = null;
	}

	@Override
	public void onMainDestroy() {
		stop_monitoring();
	}

	private Context context() {
		Activity activity = getActivity();
		return activity == null ? null : activity.getApplicationContext();
	}

	private Dictionary read(Context context, Intent battery) {
		Dictionary info = new Dictionary();
		if (battery == null) {
			return info;
		}
		int plug = battery.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
		info.put("percent", percentOf(battery.getIntExtra(BatteryManager.EXTRA_LEVEL, -1),
				battery.getIntExtra(BatteryManager.EXTRA_SCALE, -1)));
		info.put("plugged", plug != 0);
		info.put("plug_type", plug);
		info.put("voltage_mv", battery.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0));
		BatteryManager manager = (BatteryManager) context.getSystemService(Context.BATTERY_SERVICE);
		info.put("current_ma", manager == null ? -1
				: currentMaOf(manager.getLongProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW)));
		return info;
	}

	/** Whole percent 0..100, or -1 when unknown. */
	static int percentOf(int level, int scale) {
		return (level < 0 || scale <= 0) ? -1 : Math.round(100f * level / scale);
	}

	/**
	 * Current in milliamps without sign, or -1 when not reported. Android documents microamps, but some phones report
	 * milliamps, so only values above 20000 are treated as microamps.
	 */
	static int currentMaOf(long raw) {
		if (raw == Long.MIN_VALUE || raw == 0) {
			return -1;
		}
		long abs = Math.abs(raw);
		return (int) (abs > 20000 ? abs / 1000 : abs);
	}
}
