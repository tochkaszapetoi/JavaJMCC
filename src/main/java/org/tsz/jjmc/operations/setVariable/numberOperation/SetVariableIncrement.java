package org.tsz.jjmc.operations.setVariable.numberOperation;

import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariableIncrement extends Operation {
    public SetVariableIncrement(Variable a, NumberInterface b) {
        super(Operations.SetVariableIncrement,new Option[]{new Option("variable",a),new Option("number",b)});
    }
}
