package ru.polytech.compilerlab1;

public class InvalidCharException extends RuntimeException {

    private final char ch;
    private final int position;

    public InvalidCharException(char ch, int position) {
        this.ch = ch;
        this.position = position;
    }

    public char getCh() {
        return ch;
    }

    public int getPosition() {
        return position;
    }
}