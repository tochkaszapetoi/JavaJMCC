package org.tsz.jjmc.enums;

public enum Operations {
    SetVariableValue("set_variable_value"),
    PlayerSendMessage("player_send_message"),

    SetVariableAppendValue("set_variable_append_value"),
    SetVariableSetListValue("set_variable_set_list_value"),
    SetVariableGetListValue("set_variable_get_list_value"),

    SetVariableAdd("set_variable_add"),
    SetVariableSubtract("set_variable_subtract"),
    SetVariableMultiply("set_variable_multiply"),
    SetVariableDivide("set_variable_divide"),
    SetVariableRemainder("set_variable_remainder"),
    SetVariableIncrement("set_variable_increment"),
    SetVariableDecrement("set_variable_decrement"),
    SetVariablePow("set_variable_pow"),

    SetVariableGetItemType("set_variable_get_item_type"),
    SetVariableSetItemType("set_variable_set_item_type"),
    SetVariableGetItemName("set_variable_get_item_name"),
    SetVariableSetItemName("set_variable_set_item_name"),
    SetVariableGetItemEffectiveName("set_variable_get_item_effective_name"),
    SetVariableGetItemLore("set_variable_get_item_lore"),

    PlayerGiveItems("player_give_items"),
    PlayerTeleport("player_teleport"),
    PlayerShowInventoryMenu("player_show_inventory_menu"),

    GameCancelEvent("game_cancel_event"),

    IfVariableEquals("if_variable_equals"),

    Else("else"),



    NotAOperation("null");


    private final String jsonName;

    Operations(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
