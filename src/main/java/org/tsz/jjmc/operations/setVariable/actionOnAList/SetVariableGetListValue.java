package org.tsz.jjmc.operations.setVariable.actionOnAList;

import org.tsz.jjmc.interfaces.ArrayInterface;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.AbstractValue;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.enums.ParsingMode;
import org.tsz.jjmc.values.Text;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariableGetListValue extends Operation {
    public SetVariableGetListValue(Variable result, ArrayInterface array, NumberInterface index, TextInterface _default) {
        super(Operations.SetVariableGetListValue, new Option[]{new Option("variable",result),new Option("list", (AbstractValue) array),new Option("number", (AbstractValue) index),new Option("default_value", (AbstractValue) _default)});
    }
    public SetVariableGetListValue(Variable result, ArrayInterface array, NumberInterface index) {
        super(Operations.SetVariableGetListValue, new Option[]{new Option("variable",result),new Option("list", (AbstractValue) array),new Option("number", (AbstractValue) index),new Option("default_value", new Text("default(any)", ParsingMode.legacy))});
    }
}
