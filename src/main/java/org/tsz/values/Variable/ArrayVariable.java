package org.tsz.values.Variable;

import org.tsz.blockLines.BlockLine;
import org.tsz.interfaces.ArrayInterface;
import org.tsz.interfaces.NumberInterface;
import org.tsz.interfaces.TextInterface;
import org.tsz.operations.SetVariableAppendValue;
import org.tsz.operations.SetVariableSetListValue;
import org.tsz.operations.SetVariableValue;
import org.tsz.values.AbstractValue;
import org.tsz.values.Array;
import org.tsz.values.Scope;
import org.tsz.values.SubvalueType;

import java.util.List;

public class ArrayVariable extends Variable implements ArrayInterface {
    private final String name;
    private final Scope scope;

    public ArrayVariable(String name, Scope scope) {
        super(name, scope);
        this.name = name;
        this.scope = scope;
    }
    public void setArray(BlockLine blockLine, ArrayInterface value) {
        blockLine.addOperation(new SetVariableValue(this, (AbstractValue) value));
    }
    public void set(BlockLine blockLine, NumberInterface number, TextInterface value) {
        blockLine.addOperation(new SetVariableSetListValue(this,this, number, value));
    }
    public void append(BlockLine blockLine, AbstractValue value) {
        blockLine.addOperation(new SetVariableAppendValue(new Array(List.of(value)), this));
    }
    public void append(BlockLine blockLine, Array value) {
        blockLine.addOperation(new SetVariableAppendValue(value, this));
    }

}
