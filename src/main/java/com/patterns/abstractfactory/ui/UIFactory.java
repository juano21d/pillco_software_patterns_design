package com.patterns.abstractfactory.ui;

/**
 * Factory de controles UI
 */
public interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
    Menu createMenu();
    String getOSName();
}
