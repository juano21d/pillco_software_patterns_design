package com.patterns.factorymethod;

/**
 * Factory Method - Creador abstracto
 */
public abstract class DocumentEditor {
    /**
     * Factory Method: subclases implementan qué tipo de documento crear
     */
    protected abstract Document createDocument();
    
    /**
     * Template Method: el flujo es siempre el mismo
     */
    public final void newDocument() {
        Document doc = createDocument();
        doc.create();
        doc.configure();
        doc.open();
    }
}
