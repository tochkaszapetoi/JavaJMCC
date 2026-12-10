package org.tsz.jjmc.operations.setVariable.actionOnAList;

import org.tsz.jjmc.interfaces.ArrayInterface;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.AbstractValue;
import org.tsz.jjmc.values.Option;

public class SetVariableSetListValue extends Operation {
    public SetVariableSetListValue(ArrayInterface result, ArrayInterface array, NumberInterface number, TextInterface value) {
        super(Operations.SetVariableSetListValue, new Option[]{new Option("variable",((AbstractValue) result)),new Option("list",((AbstractValue) array)),new Option("number",((AbstractValue) number)),new Option("value",((AbstractValue) value))});
    }
}
