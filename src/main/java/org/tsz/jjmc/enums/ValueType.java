package org.tsz.jjmc.enums;

public enum ValueType {
    //TODO: add another SubvalueType
    Variable("variable"),
    Text("text"),
    Number("number"),
    Location("location"),
    Array("array"),
    Item("item"),
    GameValue("game_value"),
    Block("block"),
    Enum("enum");

    private final String jsonName;

    ValueType(String jsonName) {
        this.jsonName = jsonName;
    }


    public String jsonName() {
        return jsonName;
    }
}
