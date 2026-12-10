package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ValueType;

public class Block extends AbstractValue{
    private final String namespaced;
    public Block(String block) {
        super(ValueType.Block);
        this.namespaced = block;
    }

    @Override
    public String serialize() {
        return super.serialize() + "\"block\":\""+namespaced+"\"}";
    }
}
