/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.components;

import com.toedter.components.LocaleEditor;
import java.awt.Image;
import java.beans.PropertyEditorManager;
import java.beans.SimpleBeanInfo;
import java.util.Locale;

public class GenericBeanInfo
extends SimpleBeanInfo {
    protected Image iconColor16;
    protected Image iconColor32;
    protected Image iconMono16;
    protected Image iconMono32;

    public GenericBeanInfo(String string, boolean bl) {
        try {
            this.iconColor16 = this.loadImage("images/" + string + "Color16.gif");
            this.iconColor32 = this.loadImage("images/" + string + "Color32.gif");
            this.iconMono16 = this.loadImage("images/" + string + "Mono16.gif");
            this.iconMono32 = this.loadImage("images/" + string + "Mono32.gif");
        }
        catch (RuntimeException runtimeException) {
            System.out.println("GenericBeanInfo.GenericBeanInfo(): " + runtimeException);
        }
        if (bl) {
            PropertyEditorManager.registerEditor(Locale.class, LocaleEditor.class);
        }
    }

    public Image getIcon(int n) {
        switch (n) {
            case 1: {
                return this.iconColor16;
            }
            case 2: {
                return this.iconColor32;
            }
            case 3: {
                return this.iconMono16;
            }
            case 4: {
                return this.iconMono32;
            }
        }
        return null;
    }
}

