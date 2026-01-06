package org.tsz.values;

import org.tsz.blockLines.BlockLine;
import org.tsz.interfaces.Component;

public abstract class AbstractValue implements Component {
    private final SubvalueType subvalue_type;

    public AbstractValue(SubvalueType subvalue_type) {
        this.subvalue_type = subvalue_type;
    }

    @Override
    public String serialize() {
        return String.format("{\"type\": \"%s\",",subvalue_type);
    }


}
