package org.tsz.values;

import org.tsz.interfaces.TextInterface;

public class Text extends AbstractValue implements TextInterface {
    private final String text;
    private final ParsingMode parsingMode;
    public Text(String text, ParsingMode parsingMode) {
        super(SubvalueType.text);
        this.text = text;
        this.parsingMode = parsingMode;
    }

    @Override
    public String serialize() {
        return super.serialize() + String.format("\"text\": \"%s\",\"parsing\": \"%s\"}",text,parsingMode.name());
    }
}
