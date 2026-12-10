package org.tsz.jjmc.operations.setVariable.actionOnAList;

import org.tsz.jjmc.interfaces.ValueInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

import java.util.List;

/**
 * Add a value to an array
 *
 *
*/
public class SetVariableAppendValue extends Operation {
    public SetVariableAppendValue(Variable array, Array append) {
        super(Operations.SetVariableAppendValue, new Option[]{new Option("values",append),new Option("variable",array)});
    }
}
