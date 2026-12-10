package org.tsz.jjmc.operations.ifVariable;

import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.interfaces.ValueInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;

import java.util.ArrayList;
import java.util.List;

public class IfVariableEquals extends Operation {
    private final List<Operation> operations = new ArrayList<>();
    public IfVariableEquals(ValueInterface value, Array compare) {
        super(Operations.IfVariableEquals,new Option[]{
                new Option("value",value),
                new Option("compare", compare)
        });
    }
    public IfVariableEquals add(Operation operation) {
        operations.add(operation);
        return this;
    }
    @Override
    public String serialize() {
        String out = super.serialize();
        StringBuilder builder = new StringBuilder();
        for (Component component : operations) {
            builder.append(component.serialize()+",");
        }
        if(!builder.isEmpty()) {
            builder.deleteCharAt(builder.length()-1);
        }

        out = out.substring(0,out.length()-1);
        out += ", \"operations\":[" +
                builder
                +"]}";
        return out;
    }
}
