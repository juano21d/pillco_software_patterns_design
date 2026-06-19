package com.patterns.factorymethod;

public class InvoiceEditor extends DocumentEditor {
    @Override
    protected Document createDocument() {
        return new Invoice();
    }
}
