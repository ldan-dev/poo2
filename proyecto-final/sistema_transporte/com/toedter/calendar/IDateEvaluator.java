/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.calendar;

import java.awt.Color;
import java.util.Date;

public interface IDateEvaluator {
    public boolean isSpecial(Date var1);

    public Color getSpecialForegroundColor();

    public Color getSpecialBackroundColor();

    public String getSpecialTooltip();

    public boolean isInvalid(Date var1);

    public Color getInvalidForegroundColor();

    public Color getInvalidBackroundColor();

    public String getInvalidTooltip();
}

