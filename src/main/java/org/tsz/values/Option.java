package org.tsz.values;

import org.tsz.interfaces.Component;

public class Option implements Component {
    private final AbstractValue abstractValue;
    private final String name;
    public Option(String name, AbstractValue abstractValue) {
        this.name = name;
        this.abstractValue = abstractValue;
    }

    @Override
    public String serialize() {
        // "name":"variable",
        //          "value":
        return String.format("{\"name\":\"%s\",\"value\": %s}",name,abstractValue.serialize());
    }
}
