package org.tsz.jjmc.operations.setVariable.actionOnAItem;

import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.interfaces.TextInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariableSetItemType extends Operation {
    public SetVariableSetItemType(Variable result, ItemInterface item, TextInterface text) {
        super(Operations.SetVariableSetItemType,new Option[]{
                new Option("variable",result),
                new Option("item",item),
                new Option("type",text)
        });
    }
}
