package org.tsz.jjmc.operations.setVariable.numberOperation;

import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

import java.util.List;

public class SetVariableSubtract extends Operation {
    public SetVariableSubtract(Variable result, Array variables) {
        super(Operations.SetVariableSubtract,new Option[]{new Option("variable",result),new Option("value",variables)});
    }
}
