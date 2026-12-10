package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.interfaces.ValueInterface;

public abstract class AbstractValue implements Component, ValueInterface {
    private final ValueType valueType;

    public AbstractValue(ValueType valueType) {
        this.valueType = valueType;
    }

    @Override
    public String serialize() {
        return String.format("{\"type\": \"%s\",",valueType.jsonName());
    }


}
