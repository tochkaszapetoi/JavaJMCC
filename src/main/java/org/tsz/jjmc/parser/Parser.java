package org.tsz.jjmc.parser;

import org.tsz.jjmc.Handler;
import org.tsz.jjmc.blockLines.BlockLine;
import org.tsz.jjmc.blockLines.Event;
import org.tsz.jjmc.enums.Events;
import org.tsz.jjmc.enums.ParsingMode;
import org.tsz.jjmc.enums.Scope;
import org.tsz.jjmc.enums.TokenType;
import org.tsz.jjmc.values.*;
import org.tsz.jjmc.values.Number;
import org.tsz.jjmc.values.variable.Variable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Parser {
    private final List<Token> tokens;
    private final int size;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        size = tokens.size();
    }
    private int position = 0;
    public Handler parse() {
        Handler handler = new Handler();
        while (position<size) {
            Token token = tokens.get(position);
            if (token.type().equals(TokenType.BLOCK_LINE)) {
                handler.add(parseLine());
            } else {
                throw new RuntimeException("Illegal statement");
            }
        }
        return handler;
    }
    private BlockLine parseLine() {
        Events eventType = Events.NotAnEvent;
        BlockLine line = new Event(eventType);
        while (position<size) {
            Token token = tokens.get(position);
            switch (token.type()) {
                case BLOCK_LINE -> {
                    if (eventType == Events.NotAnEvent) eventType = contains(token.text()) ? Events.valueOf(token.text()) : null;
                    else return line;
                }
                case WORD -> {
                    switch (token.text()) {
                        case "var":
                            parseVariable(line);
                    }
                }
                case EOF -> {return line;}
            }

            position++;
        }
        return line;
    }
    private Variable parseVariable(BlockLine event) {
        position++;
        String variableName = tokens.get(position).text();
        position += 1;
        Token token = tokens.get(position);
        AbstractValue value = switch (token.type()) {
            case BLOCK_LINE, EOF -> null;
            case WORD -> parseTextFromString(token.text());
            case NUMBER -> new Number(Float.parseFloat(token.text()));
            case SPECIAL -> parseArray();
        };
        Variable variable = parseVariableFromString(variableName);
        variable.set(event,value);
        return variable;
    }
    private Text parseTextFromString(String value) {
        String[] data = value.split("%%");
        if (data.length == 2) {
            return new Text(data[0], ParsingMode.valueOf(data[1]));
        } else {
            return new Text(value,ParsingMode.legacy);
        }
    }
    private Variable parseVariableFromString(String value) {
        String[] data = value.split("%%");
        if (data.length == 2) {
            return new Variable(data[0], Scope.valueOf(data[1]));
        } else {
            return new Variable(value,Scope.local);
        }
    }

    private Array parseArray() {
        List<AbstractValue> values = new ArrayList<>();
        while (position<size) {
            Token token = tokens.get(position);
            switch (token.type()) {
                case NUMBER -> values.add(new Number(Float.parseFloat(token.text())));
                case WORD -> values.add(parseTextFromString(token.text()));
                case SPECIAL -> {
                    switch (token.text()) {
                        case "]":
                            break;
                        case "[":
                            values.add(parseArray());
                    }
                }
            }
            if (Objects.equals(token.text(), "]")) {
                break;
            }
            position++;
        }
        return new Array(values);
    }

    private static boolean contains(String text) {
        for (Events e : Events.values()) {
            if (e.name().equals(text)) {
                return true;
            }
        }
        return false;
    }
}
