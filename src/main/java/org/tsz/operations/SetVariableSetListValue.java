package org.tsz.operations;

import org.tsz.blockLines.BlockLine;
import org.tsz.interfaces.ArrayInterface;
import org.tsz.interfaces.NumberInterface;
import org.tsz.interfaces.TextInterface;
import org.tsz.values.AbstractValue;
import org.tsz.values.Option;

public class SetVariableSetListValue extends Operation {
    public SetVariableSetListValue(ArrayInterface result, ArrayInterface array, NumberInterface number, TextInterface value) {
        super(Operations.set_variable_set_list_value, new Option[]{new Option("variable",((AbstractValue) result)),new Option("list",((AbstractValue) array)),new Option("number",((AbstractValue) number)),new Option("value",((AbstractValue) value))});
    }
}
