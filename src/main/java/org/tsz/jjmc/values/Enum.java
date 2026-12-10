package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;

public class Enum extends AbstractValue {
    private final java.lang.Enum val;
    public Enum(java.lang.Enum val) {
        super(ValueType.Enum);
        this.val = val;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"enum\":\"%s\"}",val.name());
    }

    public java.lang.Enum getEnum() {
        return val;
    }
}
