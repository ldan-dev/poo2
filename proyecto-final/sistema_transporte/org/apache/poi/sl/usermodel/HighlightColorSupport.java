/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.sl.usermodel;

import java.awt.Color;
import org.apache.poi.sl.usermodel.PaintStyle;

public interface HighlightColorSupport {
    public PaintStyle getHighlightColor();

    public void setHighlightColor(PaintStyle var1);

    public void setHighlightColor(Color var1);
}

