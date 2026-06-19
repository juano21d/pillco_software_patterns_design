package com.patterns.factorymethod;

public class LetterEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new Letter();
    }
}
