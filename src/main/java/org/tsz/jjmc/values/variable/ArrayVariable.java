package org.tsz.jjmc.values.variable;

import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.interfaces.ArrayInterface;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.interfaces.ValueInterface;
import org.tsz.jjmc.operations.setVariable.actionOnAList.SetVariableAppendValue;
import org.tsz.jjmc.operations.setVariable.actionOnAList.SetVariableGetListValue;
import org.tsz.jjmc.operations.setVariable.actionOnAList.SetVariableSetListValue;
import org.tsz.jjmc.operations.setVariable.SetVariableValue;
import org.tsz.jjmc.values.AbstractValue;
import org.tsz.jjmc.enums.Scope;
import org.tsz.jjmc.values.Array;

import java.util.List;

public class ArrayVariable extends Variable implements ArrayInterface {
    private final String name;
    private final Scope scope;

    public ArrayVariable(String name, Scope scope) {
        super(name, scope);
        this.name = name;
        this.scope = scope;
    }
    public void set(BlockLine blockLine, ArrayInterface value) {
        blockLine.addOperation(new SetVariableValue(this, (AbstractValue) value));
    }
    public void setValue(BlockLine blockLine, NumberInterface number, TextInterface value) {
        blockLine.addOperation(new SetVariableSetListValue(this,this, number, value));
    }
    public void append(BlockLine blockLine, AbstractValue value) {
        blockLine.addOperation(new SetVariableAppendValue(this,new Array(List.of(value))));
    }
    public void append(BlockLine blockLine, Array value) {
        blockLine.addOperation(new SetVariableAppendValue( this, value));
    }
    public void get(BlockLine blockLine,Variable result, NumberInterface index,TextInterface _default) {
        blockLine.addOperation(new SetVariableGetListValue(result,this,index,_default));
    }
    public void get(BlockLine blockLine,Variable result, NumberInterface index) {
        blockLine.addOperation(new SetVariableGetListValue(result,this,index));
    }

}
