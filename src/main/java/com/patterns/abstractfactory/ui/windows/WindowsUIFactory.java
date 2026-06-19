package com.patterns.abstractfactory.ui.windows;

import com.patterns.abstractfactory.ui.Button;
import com.patterns.abstractfactory.ui.Checkbox;
import com.patterns.abstractfactory.ui.Menu;
import com.patterns.abstractfactory.ui.UIFactory;

public class WindowsUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }

    @Override
    public Menu createMenu() {
        return new WindowsMenu();
    }

    @Override
    public String getOSName() {
        return "Windows";
    }
}
