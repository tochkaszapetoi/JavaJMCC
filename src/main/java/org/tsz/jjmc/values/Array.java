package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.ArrayInterface;
import org.tsz.jjmc.interfaces.ValueInterface;

import java.util.List;

public class Array extends AbstractValue implements ArrayInterface {
    private final List<? extends ValueInterface> values;
    public Array(List<? extends ValueInterface> values) {
        super(ValueType.Array);
        this.values = values;
    }


    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (ValueInterface valueInterface : values) {
            builder.append(valueInterface.serialize()).append(",");
        }
        if(!builder.isEmpty()) {
            builder.deleteCharAt(builder.length()-1);
        }
        return super.serialize() + "\"values\":["+builder+"]}";
    }
}
