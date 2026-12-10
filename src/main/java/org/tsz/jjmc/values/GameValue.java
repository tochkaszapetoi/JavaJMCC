package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.Selections;
import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.TextInterface;

public class GameValue extends AbstractValue implements TextInterface {
    private final String gameValue;
    private final Selections selection;
    public GameValue(String gameValue, Selections selection) {
        super(ValueType.GameValue);
        this.gameValue = gameValue;
        this.selection = selection;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format(
                "\"game_value\":\"%s\"" +
                        (selection.equals(Selections.Null) ? "" : ",\"selection\":\"{\\\"type\\\":\\\""+selection.jsonName()+"\\\"}\"")+
                        "}",gameValue);
    }
}
