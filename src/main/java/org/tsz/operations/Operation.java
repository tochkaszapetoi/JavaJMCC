package org.tsz.operations;

import org.tsz.interfaces.Component;
import org.tsz.blockLines.BlockLine;
import org.tsz.values.Option;

public abstract class Operation implements Component {
    private final Operations operation_;
    private final Option[] values;
    public Operation(Operations operation_, Option[] values) {
        this.operation_ = operation_;
        this.values = values;
    }
    public Operation(Operations operation_, Option[] values, BlockLine blockLine) {
        this(operation_, values);
        blockLine.addOperation(this);
    }
    public void add(BlockLine blockLine) {
        blockLine.addOperation(this);
    }
    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (Component component : values) {
            builder.append(component.serialize()+",");
        }
        builder.deleteCharAt(builder.length()-1);
        return String.format(
                "{\"action\": \"%s\"," +
                "\"values\": ["
                +builder

                + "]}"
                ,
        operation_.name());
    }
}
