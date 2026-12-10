package org.tsz.jjmc.operations.setVariable.actionOnAItem;

import org.tsz.jjmc.interfaces.ItemInterface;
import org.tsz.jjmc.operations.Operation;
import org.tsz.jjmc.enums.Operations;
import org.tsz.jjmc.values.Option;
import org.tsz.jjmc.values.variable.Variable;

public class SetVariableGetItemType extends Operation {
    public SetVariableGetItemType(Variable result, ItemInterface item) {
        super(Operations.SetVariableGetItemType,new Option[]{
                new Option("variable",result),
                new Option("type",item)
        });
    }
}
