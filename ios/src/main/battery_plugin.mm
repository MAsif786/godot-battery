//
// © 2026-present https://github.com/MAsif786
//

#import "battery_plugin.h"

#import "battery_plugin-Swift.h"

#import "battery_logger.h"

const String TEMPLATE_READY_SIGNAL = "template_ready";
// TODO: Define all signals

BatteryPlugin *BatteryPlugin::instance = NULL;

void BatteryPlugin::_bind_methods() {
	ClassDB::bind_method(D_METHOD("get_battery"), &BatteryPlugin::get_battery);
	// TODO: Register all methods

	ADD_SIGNAL(MethodInfo(TEMPLATE_READY_SIGNAL, PropertyInfo(Variant::DICTIONARY, "a_dict")));
	// TODO: Register all signals
}

Array BatteryPlugin::get_battery() {
	os_log_debug(battery_log, "::get_battery()");

	Array godot_array = Array();

	return godot_array;
}

BatteryPlugin::BatteryPlugin() {
	os_log_debug(battery_log, "Plugin singleton constructor");

	ERR_FAIL_COND(instance != NULL);

	instance = this;
}

BatteryPlugin::~BatteryPlugin() {
	os_log_debug(battery_log, "Plugin singleton destructor");

	if (instance == this) {
		instance = nullptr;
	}
}
