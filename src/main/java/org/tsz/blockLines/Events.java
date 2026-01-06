package org.tsz.blockLines;

public enum Events {
    PlayerJoin("player_join"),
    NotAnEvent("not_an_event");

    private final String jsonName;

    Events(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
