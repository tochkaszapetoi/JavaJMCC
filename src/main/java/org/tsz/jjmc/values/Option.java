package org.tsz.jjmc.values;

import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.interfaces.ValueInterface;

public class Option implements Component {
    private final ValueInterface valueInterface;
    private final String name;
    public Option(String name, ValueInterface valueInterface) {
        this.name = name;
        this.valueInterface = valueInterface;
    }

    @Override
    public String serialize() {
        // "name":"variable",
        //          "value":
        return String.format("{\"name\":\"%s\",\"value\": %s}",name,valueInterface.serialize());
    }
}
