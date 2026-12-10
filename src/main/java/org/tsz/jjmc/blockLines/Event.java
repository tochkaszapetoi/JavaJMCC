package org.tsz.jjmc.blockLines;

import org.tsz.jjmc.enums.Events;
import org.tsz.jjmc.enums.LineType;
import org.tsz.jjmc.operations.Operation;

import java.util.List;

public class Event extends BlockLine{
    public Event(Events eventType, List<Operation> operations) {
        super(LineType.event,eventType,operations);
    }
    public Event(Events eventType) {
        super(LineType.event,eventType);
    }
}
