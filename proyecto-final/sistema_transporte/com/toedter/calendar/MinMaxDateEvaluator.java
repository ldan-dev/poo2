/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.calendar;

import com.toedter.calendar.DateUtil;
import com.toedter.calendar.IDateEvaluator;
import java.awt.Color;
import java.util.Date;

public class MinMaxDateEvaluator
implements IDateEvaluator {
    private DateUtil dateUtil = new DateUtil();

    public boolean isSpecial(Date date) {
        return false;
    }

    public Color getSpecialForegroundColor() {
        return null;
    }

    public Color getSpecialBackroundColor() {
        return null;
    }

    public String getSpecialTooltip() {
        return null;
    }

    public boolean isInvalid(Date date) {
        return !this.dateUtil.checkDate(date);
    }

    public Color getInvalidForegroundColor() {
        return null;
    }

    public Color getInvalidBackroundColor() {
        return null;
    }

    public String getInvalidTooltip() {
        return null;
    }

    public Date setMaxSelectableDate(Date date) {
        return this.dateUtil.setMaxSelectableDate(date);
    }

    public Date setMinSelectableDate(Date date) {
        return this.dateUtil.setMinSelectableDate(date);
    }

    public Date getMaxSelectableDate() {
        return this.dateUtil.getMaxSelectableDate();
    }

    public Date getMinSelectableDate() {
        return this.dateUtil.getMinSelectableDate();
    }
}

