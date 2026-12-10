package org.tsz.jjmc.values;

import org.tsz.jjmc.enums.ParsingMode;
import org.tsz.jjmc.enums.ValueType;
import org.tsz.jjmc.interfaces.BlockInterface;
import org.tsz.jjmc.interfaces.TextInterface;

public class Text extends AbstractValue implements TextInterface, BlockInterface {
    private final String text;
    private final ParsingMode parsingMode;
    public Text(String text, ParsingMode parsingMode) {
        super(ValueType.Text);
        this.text = text;
        this.parsingMode = parsingMode;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"text\": \"%s\",\"parsing\": \"%s\"}",text,parsingMode.name());
    }
}
