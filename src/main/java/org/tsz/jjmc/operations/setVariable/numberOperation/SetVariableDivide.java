package org.tsz.jjmc.operations.setVariable.numberOperation;

import org.tsz.jjmc.enums.Enums;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Enum;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

import java.util.List;

public class SetVariableDivide extends Operation {
    public SetVariableDivide(Variable result, Array variables, Enum _enum) {
        super(Operations.SetVariableDivide,new Option[]{
                new Option("variable",result),
                new Option("value",variables),
                (_enum.getEnum() == Enums.NULL ? null : new Option("division_mode",_enum))
        });
    }
}
