package org.tsz.jjmc.operations.select;

import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.enums.Selects;
import org.tsz.jjmc.interfaces.Component;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.values.Array;
import org.tsz.jjmc.values.Option;

import java.util.List;


public class Select extends Operation {
    private final Selects select;
    private final boolean is_add;

    public Select(Selects select, boolean is_add, Array target) {
        super(Operations.NotAOperation, new Option[]{
                (target == null ? null : new Option("name_or_uuid",target))
        });

        this.select = select;
        this.is_add = is_add;
    }

    @Override
    public String serialize() {
        StringBuilder builder = new StringBuilder();
        for (Component component : values) {
            if (component != null) {
                builder.append(component.serialize()).append(",");
            }
        }
        if (!builder.isEmpty()) {
            builder.deleteCharAt(builder.length()-1);
        }
        return String.format(
                "{\"action\": \"%s\"," +
                        "\"values\": ["
                ,
                "select_" +(is_add?"add_":"")+ select.jsonName())
                +builder
                + "]}";
    }
}
