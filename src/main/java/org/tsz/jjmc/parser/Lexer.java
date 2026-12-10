package org.tsz.jjmc.parser;

import org.tsz.jjmc.enums.TokenType;

import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final List<Character> specials = new ArrayList<>(){

    };

    private final String input;
    private final int length;
    private int position;
    private final List<Token> tokens = new ArrayList<>();

    public Lexer(String input) {
        this.input = input;
        length = input.length();
    }
    public List<Token> tokenize() {
        while (position < length) {
            char current = peak();
            if(Character.isDigit(current)) tokenizeNumber();
            else if (current == ':') tokenizeBlockLine();
            else if (Character.isLetter(current)) tokenizeText();
            else if(!Character.isSpaceChar(current)) tokenizeOther();
            else next();
        }
        addToken(TokenType.EOF);
        return tokens;
    }
    private final String canBeInWord = "%_#$";
    private void tokenizeBlockLine() {
        final StringBuilder buffer = new StringBuilder();
        char current = next();
        while (Character.isLetterOrDigit(current)) {
            buffer.append(current);
            current = next();
        }
        addToken(TokenType.BLOCK_LINE,buffer.toString());
    }

    private void tokenizeNumber() {
        final StringBuilder buffer = new StringBuilder();
        char current = peak();
        while (true) {
            if(current == '.') {
                if (buffer.indexOf(".") != -1) throw new RuntimeException("Coder INVALID");
            } else if(!Character.isDigit(current)) {
                break;
            }
            buffer.append(current);
            current = next();
        }
        addToken(TokenType.NUMBER,buffer.toString());
    }

    private void tokenizeText() {
        final StringBuilder buffer = new StringBuilder();
        char current = peak();
        while (Character.isLetterOrDigit(current) || canBeInWord.contains(String.valueOf(current))) {
            buffer.append(current);
            current = next();
        }
        addToken(TokenType.WORD,buffer.toString());
    }
    private void tokenizeOther() {
        final StringBuilder buffer = new StringBuilder();
        char current = peak();
        while (!Character.isSpaceChar(current) && !Character.isLetterOrDigit(current) && current != '\0') {
            buffer.append(current);
            current = next();
        }
        addToken(TokenType.SPECIAL,buffer.toString());
    }

    private char next() {
        position++;
        return peak();
    }

    private char peak() {
        if(position >= length) return '\0';
        return input.charAt(position);
    }

    private void addToken(TokenType type) {
        tokens.add(new Token(type,""));
    }
    private void addToken(TokenType type, String text) {
        tokens.add(new Token(type,text));
    }
}
