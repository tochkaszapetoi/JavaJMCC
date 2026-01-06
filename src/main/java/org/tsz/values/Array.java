package org.tsz.values;

import org.tsz.interfaces.ArrayInterface;

import java.util.ArrayList;
import java.util.List;

public class Array extends AbstractValue implements ArrayInterface {
    private final List<AbstractValue> values;
    public Array(List<AbstractValue> values) {
        super(SubvalueType.array);
        this.values = values;
    }


    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (AbstractValue abstractValue : values) {
            builder.append(abstractValue.serialize()+",");
        }
        if(!builder.isEmpty()) {
            builder.deleteCharAt(builder.length()-1);
        }
        return super.serialize() + "\"values\":["+builder+"]}";
    }
}
