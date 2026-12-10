package org.tsz.jjmc.operations.setVariable.numberOperation;

import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariablePow extends Operation {
    public SetVariablePow(Variable result, NumberInterface base, NumberInterface power) {
        super(Operations.SetVariablePow,new Option[]{new Option("variable",result),new Option("base",base),new Option("power",power)});
    }
}
