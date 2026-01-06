package org.tsz.operations;

import org.tsz.blockLines.BlockLine;
import org.tsz.values.Array;
import org.tsz.values.Option;
import org.tsz.values.Variable.Variable;

/**
 * Add a value to an array
 *
 *
*/
public class SetVariableAppendValue extends Operation {
    public SetVariableAppendValue(Array append, Variable array) {
        super(Operations.set_variable_append_value, new Option[]{new Option("values",append),new Option("variable",array)});
    }

    public SetVariableAppendValue(Array append, Variable array, BlockLine blockLine) {
        super(Operations.set_variable_append_value, new Option[]{new Option("values",append),new Option("variable",array)},blockLine);
    }
}
