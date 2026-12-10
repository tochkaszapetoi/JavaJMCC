package org.tsz.jjmc.values.variable;

import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.interfaces.*;
import org.tsz.jjmc.operations.setVariable.SetVariableValue;
import org.tsz.jjmc.values.AbstractValue;
import org.tsz.jjmc.enums.Scope;
import org.tsz.jjmc.enums.ValueType;

public class Variable extends AbstractValue implements LocationInterface, TextInterface, ItemInterface {
    private final String name;
    private final Scope scope;

    public Variable(String name, Scope scope) {
        super(ValueType.Variable);
        this.name = name;
        this.scope = scope;
    }
    public Variable set(BlockLine blockLine, AbstractValue value) {
        blockLine.addOperation(new SetVariableValue(this, value));
        return this;
    }


    @Override
    public String serialize() {
        return super.serialize() + String.format("\"variable\":\"%s\",\"scope\":\"%s\"}", name, scope.name());
    }
}
