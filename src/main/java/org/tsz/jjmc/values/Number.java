package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.NumberInterface;

public class Number extends AbstractValue implements NumberInterface {
    private final float number;
    public Number(float number) {
        super(ValueType.Number);
        this.number = number;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"number\": %s}",String.valueOf(number).replace(",","."));
    }
}