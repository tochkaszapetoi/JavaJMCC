package org.tsz;

import org.tsz.blockLines.BlockLine;
import org.tsz.blockLines.Event;
import org.tsz.blockLines.Events;
import org.tsz.interfaces.ArrayInterface;
import org.tsz.operations.PlayerSendMessage;
import org.tsz.operations.SetVariableAppendValue;
import org.tsz.operations.SetVariableSetListValue;
import org.tsz.values.*;
import org.tsz.values.Number;
import org.tsz.values.Variable.ArrayVariable;
import org.tsz.values.Variable.Variable;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Handler handler = new Handler();
        BlockLine event = new Event(Events.PlayerJoin);
        Array array = new Array(List.of());
        ArrayVariable variable = new ArrayVariable("list",Scope.local);

        variable.setArray(event, array);

        variable.append(event,new Text("&cTest1",ParsingMode.legacy));
        new PlayerSendMessage(new Array(List.of(variable))).add(event);
        variable.set(event,new Number(0f),new Text("&cTest2",ParsingMode.legacy));
        new PlayerSendMessage(new Array(List.of(variable))).add(event);

        handler.add(event);
        System.out.println(handler.serialize());
    }
}