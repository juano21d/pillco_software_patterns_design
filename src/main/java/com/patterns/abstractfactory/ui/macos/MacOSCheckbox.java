package com.patterns.abstractfactory.ui.macos;

import com.patterns.abstractfactory.ui.Checkbox;

public class MacOSCheckbox implements Checkbox {
    @Override
    public void toggle() {
        System.out.println("    Toggle checkbox macOS");
    }

    @Override
    public void render() {
        System.out.println("  [macOS] Checkbox renderizado con estilo macOS");
    }
}
