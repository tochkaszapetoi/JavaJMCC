package org.tsz.operations;

import org.tsz.blockLines.BlockLine;
import org.tsz.values.Option;
import org.tsz.values.Variable.Variable;
import org.tsz.values.AbstractValue;

public class SetVariableValue extends Operation{

    public SetVariableValue(Variable variable, AbstractValue value) {
        super(Operations.set_variable_value, new Option[]{new Option("variable",variable),new Option("value",value)});
    }
    public SetVariableValue(Variable variable, AbstractValue value, BlockLine blockLine) {
        super(Operations.set_variable_value, new Option[]{new Option("variable",variable),new Option("value",value)},blockLine);
    }
}
