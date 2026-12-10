package org.tsz.jjmc.parser;

import org.tsz.jjmc.enums.TokenType;

public class Token {
    private TokenType type;
    private String text;
    public Token() {

    }
    public Token(TokenType type, String text) {
        this.type = type;
        this.text = text;
    }

    public TokenType type() {
        return type;
    }

    public void setType(TokenType type) {
        this.type = type;
    }

    public String text() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Token{" +
                "type=" + type +
                ", text='" + text + '\'' +
                '}';
    }
}
