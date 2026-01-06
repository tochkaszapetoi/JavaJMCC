package org.tsz.values;

import org.tsz.interfaces.NumberInterface;

public class Number extends AbstractValue implements NumberInterface {
    private final float number;
    public Number(float number) {
        super(SubvalueType.number);
        this.number = number;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"number\": %s}",String.valueOf(number).replace(",","."));
    }
}