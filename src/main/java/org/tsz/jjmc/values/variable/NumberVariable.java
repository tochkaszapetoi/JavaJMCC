package org.tsz.jjmc.values.variable;

import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.interfaces.NumberInterface;
import org.tsz.jjmc.operations.setVariable.SetVariableValue;
import org.tsz.jjmc.operations.setVariable.numberOperation.*;
import org.tsz.jjmc.values.AbstractValue;
import org.tsz.jjmc.enums.Scope;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Enum;

import java.util.List;

public class NumberVariable extends Variable implements NumberInterface {
    public NumberVariable(String name, Scope scope) {
        super(name, scope);
    }
    public void set(BlockLine blockLine, NumberInterface value) {
        blockLine.addOperation(new SetVariableValue(this, (AbstractValue) value));
    }
    // +
    public void addAndStore(BlockLine blockLine, Array values) {
        blockLine.addOperation(new SetVariableAdd(this, values));
    }
    // -
    public void subtractAndStore(BlockLine blockLine, Array values) {
        blockLine.addOperation(new SetVariableSubtract(this, values));
    }
    // *
    public void multiplyAndStore(BlockLine blockLine, Array values) {
        blockLine.addOperation(new SetVariableMultiply(this, values));
    }
    // /
    public void divideAndStore(BlockLine blockLine, Array values, Enum _enum) {
        blockLine.addOperation(new SetVariableDivide(this, values,_enum));
    }
    // %
    public void remainderAndStore(BlockLine blockLine, NumberInterface dividend, NumberInterface divisor) {
        blockLine.addOperation(new SetVariableRemainder(this, dividend, divisor));
    }
    public void increment(BlockLine blockLine, NumberInterface b) {
        blockLine.addOperation(new SetVariableIncrement(this, b));
    }
    public void decrement(BlockLine blockLine, NumberInterface b) {
        blockLine.addOperation(new SetVariableDecrement(this, b));
    }
    // ^
    public void powAndStore(BlockLine blockLine, NumberInterface base, NumberInterface power) {
        blockLine.addOperation(new SetVariablePow(this, base, power));
    }
}
