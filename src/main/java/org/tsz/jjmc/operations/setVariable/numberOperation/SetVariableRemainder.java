package org.tsz.jjmc.operations.setVariable.numberOperation;

import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariableRemainder extends Operation {
    public SetVariableRemainder(Variable result, NumberInterface dividend, NumberInterface divisor) {
        super(Operations.SetVariableRemainder,new Option[]{new Option("variable",result),new Option("dividend",dividend),new Option("divisor",divisor)});
    }
}
