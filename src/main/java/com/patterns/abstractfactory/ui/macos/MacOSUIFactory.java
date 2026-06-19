package com.patterns.abstractfactory.ui.macos;

import com.patterns.abstractfactory.ui.Button;
import com.patterns.abstractfactory.ui.Checkbox;
import com.patterns.abstractfactory.ui.Menu;
import com.patterns.abstractfactory.ui.UIFactory;

public class MacOSUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacOSCheckbox();
    }

    @Override
    public Menu createMenu() {
        return new MacOSMenu();
    }

    @Override
    public String getOSName() {
        return "macOS";
    }
}
