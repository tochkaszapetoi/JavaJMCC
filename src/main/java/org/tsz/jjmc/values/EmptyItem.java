package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.util.ItemCompressor;

public class EmptyItem extends AbstractValue implements ItemInterface {
    public EmptyItem() {
        super(ValueType.Item);
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"item\":\"%s\"}", "AAAAAAAAAAA\\u003d");
    }
}
