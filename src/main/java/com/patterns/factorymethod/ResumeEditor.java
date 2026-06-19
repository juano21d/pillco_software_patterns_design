package com.patterns.factorymethod;

public class ResumeEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new Resume();
    }
}
