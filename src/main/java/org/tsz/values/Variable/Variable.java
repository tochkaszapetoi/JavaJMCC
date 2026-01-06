package org.tsz.values.Variable;

import org.tsz.blockLines.BlockLine;
import org.tsz.interfaces.*;
import org.tsz.operations.SetVariableAppendValue;
import org.tsz.operations.SetVariableSetListValue;
import org.tsz.operations.SetVariableValue;
import org.tsz.values.AbstractValue;
import org.tsz.values.Array;
import org.tsz.values.Scope;
import org.tsz.values.SubvalueType;

import java.util.List;

public class Variable extends AbstractValue implements LocationInterface, NumberInterface, TextInterface {
    private final String name;
    private final Scope scope;

    public Variable(String name, Scope scope) {
        super(SubvalueType.variable);
        this.name = name;
        this.scope = scope;
    }
    public void set(BlockLine blockLine, AbstractValue value) {
        blockLine.addOperation(new SetVariableValue(this, value));
    }


    @Override
    public String serialize() {
        return super.serialize() + String.format("\"variable\":\"%s\",\"scope\":\"%s\"}", name, scope.name());
    }
}
