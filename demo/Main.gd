#
# Copyright (c) 2026-present https://github.com/MAsif786
#

extends Node

var _active_texture_rect: TextureRect

@onready var battery_node: Battery = $Battery
@onready var get_battery_button: Button = %GetButton
@onready var _label: RichTextLabel = $CanvasLayer/MainContainer/VBoxContainer/RichTextLabel
@onready var _android_texture_rect: TextureRect = %AndroidTextureRect
@onready var _ios_texture_rect: TextureRect = %iOSTextureRect


func _ready() -> void:
	if OS.has_feature("ios"):
		_android_texture_rect.hide()
		_active_texture_rect = _ios_texture_rect
	else:
		_ios_texture_rect.hide()
		_active_texture_rect = _android_texture_rect
	battery_node.battery_changed.connect(func(info: Dictionary) -> void: _print_to_screen("battery_changed %s" % info))
	battery_node.start_monitoring()


func _on_get_button_pressed() -> void:
	_print_to_screen(str(battery_node.get_battery()))


func _print_to_screen(a_message: String, a_is_error: bool = false) -> void:
	if a_is_error:
		_label.push_color(Color.CRIMSON)

	_label.add_text("%s\n\n" % a_message)

	if a_is_error:
		_label.pop()
		printerr("Demo app:: " + a_message)
	else:
		print("Demo app:: " + a_message)

	_label.scroll_to_line(_label.get_line_count() - 1)
