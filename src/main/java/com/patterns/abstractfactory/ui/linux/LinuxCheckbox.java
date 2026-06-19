package com.patterns.abstractfactory.ui.linux;

import com.patterns.abstractfactory.ui.Checkbox;

public class LinuxCheckbox implements Checkbox {
    @Override
    public void toggle() {
        System.out.println("    Toggle checkbox Linux");
    }

    @Override
    public void render() {
        System.out.println("  [Linux] Checkbox renderizado con estilo Linux (GTK)");
    }
}
