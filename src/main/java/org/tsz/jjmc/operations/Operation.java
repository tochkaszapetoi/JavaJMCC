package org.tsz.jjmc.operations;

import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.values.Option;

public abstract class Operation implements Component {
    private final Operations operation_;
    protected final Option[] values;
    public Operation(Operations operation_, Option[] values) {
        this.operation_ = operation_;
        this.values = values;
    }
    public Operation add(BlockLine blockLine) {
        blockLine.addOperation(this);
        return this;
    }
    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (Component component : values) {
            builder.append(component.serialize()+",");
        }
        if (!builder.isEmpty()) {
            builder.deleteCharAt(builder.length()-1);
        }
        return String.format(
                "{\"action\": \"%s\"," +
                "\"values\": ["
                ,
        operation_.jsonName())
                +builder
                + "]}";
    }
}
