package org.tsz.jjmc.enums;

public enum Events {
    PlayerRightClick("player_right_click"),
    PlayerLeftClick("player_left_click"),
//PlayerInteract
    PlayerPlaceBlock("player_place_block"),



    PlayerJoin("player_join"),
    PlayerRejoin("player_rejoin"),
    PlayerChat("player_chat"),



    WorldStart("world_start"),
    NotAnEvent("not_an_event"),


    ;

    private final String jsonName;

    Events(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
