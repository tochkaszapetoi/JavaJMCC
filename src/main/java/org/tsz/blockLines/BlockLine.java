package org.tsz.blockLines;

import org.tsz.interfaces.Component;
import org.tsz.operations.Operation;

import java.util.ArrayList;
import java.util.List;

public abstract class BlockLine implements Component {
    private final LineType lineType;
    private final Events eventType;
    private int position;
    private final List<Operation> operations;

    public BlockLine(LineType lineType, Events eventType, List<Operation> operations) {
        this.lineType = lineType;
        this.eventType = eventType;
        this.operations = operations;
    }
    public BlockLine(LineType lineType, Events eventType) {
        this.lineType = lineType;
        this.eventType = eventType;
        this.operations = new ArrayList<>();
    }
    public void setPosition(int position) {
        this.position = position;
    }
    public void addOperation(Operation operation) {
        operations.add(operation);
    }
    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (Component component : operations) {
            builder.append(component.serialize()+",");
        }
        if(builder.length()!=0) {
            builder.deleteCharAt(builder.length()-1);
        }

        return String.format("{\"type\":\"%s\"," +
                (eventType == Events.NotAnEvent ? "" : "\"event\": \"%s\",") +
                "\"position\": %d," +
                "\"operations\": [" +
                builder +
                "]}",
                lineType.name(),
                eventType.jsonName(),
                position);
    }
}
