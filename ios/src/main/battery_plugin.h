//
// © 2026-present https://github.com/MAsif786
//

#ifndef battery_plugin_h
#define battery_plugin_h

#import <Foundation/Foundation.h>

#include "core/object/class_db.h"
#include "core/object/object.h"

@class Battery;

extern const String TEMPLATE_READY_SIGNAL;
// TODO: Declare all signals

// Notes for plugin authors targeting Godot 4.8+:
// - GDCLASS types are no longer copy-assignable (the macro deletes operator=).
//   Keep engine objects behind pointers, as this singleton does; never assign one
//   Object-derived instance to another.
// - The memdelete_notnull() macro was removed. memdelete() now ignores nullptr,
//   so guard with a plain null check or call memdelete() directly.
class BatteryPlugin : public Object {
	GDCLASS(BatteryPlugin, Object);

private:
	static BatteryPlugin *instance; // Singleton instance

	static void _bind_methods();

public:
	Array get_battery();
	// TODO: Declare all methods

	BatteryPlugin();
	~BatteryPlugin();
};

#endif /* battery_plugin_h */
