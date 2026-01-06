package org.tsz.blockLines;

import org.tsz.operations.Operation;

import java.util.List;

public class Event extends BlockLine{
    public Event(Events eventType, List<Operation> operations) {
        super(LineType.event,eventType,operations);
    }
    public Event(Events eventType) {
        super(LineType.event,eventType);
    }
}
