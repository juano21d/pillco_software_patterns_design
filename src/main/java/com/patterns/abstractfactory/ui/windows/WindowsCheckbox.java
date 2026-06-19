package com.patterns.abstractfactory.ui.windows;

import com.patterns.abstractfactory.ui.Checkbox;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void toggle() {
        System.out.println("    Toggle checkbox Windows");
    }

    @Override
    public void render() {
        System.out.println("  [Windows] Checkbox renderizado con estilo Windows");
    }
}
