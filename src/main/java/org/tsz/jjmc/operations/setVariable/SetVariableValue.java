package org.tsz.jjmc.operations.setVariable;

import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;
import org.tsz.jjmc.values.AbstractValue;

public class SetVariableValue extends Operation {

    public SetVariableValue(Variable variable, AbstractValue value) {
        super(Operations.SetVariableValue, new Option[]{new Option("variable",variable),new Option("value",value)});
    }
}
