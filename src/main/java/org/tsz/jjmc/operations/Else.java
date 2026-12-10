package org.tsz.jjmc.operations;

import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.values.Option;

import java.util.ArrayList;
import java.util.List;

public class Else extends Operation{
    private final List<Operation> operations = new ArrayList<>();
    public Else() {
        super(Operations.Else,new Option[]{});
    }
    public Else add(Operation operation) {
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
