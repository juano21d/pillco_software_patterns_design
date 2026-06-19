package com.patterns.abstractfactory.ui.linux;

import com.patterns.abstractfactory.ui.Button;
import com.patterns.abstractfactory.ui.Checkbox;
import com.patterns.abstractfactory.ui.Menu;
import com.patterns.abstractfactory.ui.UIFactory;

public class LinuxUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LinuxCheckbox();
    }

    @Override
    public Menu createMenu() {
        return new LinuxMenu();
    }

    @Override
    public String getOSName() {
        return "Linux";
    }
}
