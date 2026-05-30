/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.calendar.demo;

import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JSpinnerDateEditor;
import com.toedter.calendar.demo.BirthdayEvaluator;
import com.toedter.calendar.demo.DemoTable;
import com.toedter.calendar.demo.TestDateEvaluator;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Date;
import java.util.Locale;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DateChooserPanel
extends JPanel
implements PropertyChangeListener {
    private static final long serialVersionUID = -1282280858252793253L;
    private final JComponent[] components;

    public DateChooserPanel() {
        this.setName("JDateChooser");
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.fill = 1;
        this.setLayout(gridBagLayout);
        this.components = new JComponent[6];
        this.components[0] = new JDateChooser();
        this.components[1] = new JDateChooser();
        ((JDateChooser)this.components[1]).getJCalendar().getDayChooser().addDateEvaluator(new BirthdayEvaluator());
        ((JDateChooser)this.components[1]).getJCalendar().getDayChooser().addDateEvaluator(new TestDateEvaluator());
        ((JDateChooser)this.components[1]).getJCalendar().setTodayButtonVisible(true);
        ((JDateChooser)this.components[1]).getJCalendar().setNullDateButtonVisible(true);
        this.components[2] = new JDateChooser(new Date());
        this.components[3] = new JDateChooser(null, null, null, new JSpinnerDateEditor());
        this.components[4] = new JDateChooser("yyyy/MM/dd", "####/##/##", '_');
        this.components[5] = new DemoTable();
        this.addEntry("Default", this.components[0], gridBagLayout);
        this.addEntry("Default (with addons)", this.components[1], gridBagLayout);
        this.addEntry("Default with date set", this.components[2], gridBagLayout);
        this.addEntry("Spinner Editor", this.components[3], gridBagLayout);
        this.addEntry("Explicite date pattern and mask", this.components[4], gridBagLayout);
        this.addEntry("Table with date editors", this.components[5], gridBagLayout);
    }

    private void addEntry(String string, JComponent jComponent, GridBagLayout gridBagLayout) {
        JLabel jLabel = new JLabel(string + ": ", null, 4);
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 1;
        gridBagLayout.setConstraints(jLabel, gridBagConstraints);
        this.add(jLabel);
        gridBagConstraints.gridwidth = 0;
        gridBagLayout.setConstraints(jComponent, gridBagConstraints);
        this.add(jComponent);
        JPanel jPanel = new JPanel(){
            private static final long serialVersionUID = 4514530330521503732L;

            public Dimension getPreferredSize() {
                return new Dimension(10, 3);
            }
        };
        gridBagLayout.setConstraints(jPanel, gridBagConstraints);
        this.add(jPanel);
    }

    public String getDateFormatString() {
        return ((JDateChooser)this.components[1]).getDateFormatString();
    }

    public void setDateFormatString(String string) {
        for (int i = 0; i < 4; ++i) {
            ((JDateChooser)this.components[i]).setDateFormatString(string);
        }
    }

    public Date getDate() {
        return ((JDateChooser)this.components[1]).getDate();
    }

    public void setDate(Date date) {
        for (int i = 0; i < 4; ++i) {
            ((JDateChooser)this.components[i]).setDate(date);
        }
    }

    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if (propertyChangeEvent.getPropertyName().equals("date")) {
            this.setDate((Date)propertyChangeEvent.getNewValue());
        }
    }

    public Locale getLocale() {
        return ((JDateChooser)this.components[0]).getLocale();
    }

    public void setLocale(Locale locale) {
        for (int i = 0; i < 5; ++i) {
            this.components[i].setLocale(locale);
        }
    }

    public boolean isEnabled() {
        return ((JDateChooser)this.components[0]).isEnabled();
    }

    public void setEnabled(boolean bl) {
        for (int i = 0; i < 5; ++i) {
            this.components[i].setEnabled(bl);
        }
    }

    public Date getMinSelectableDate() {
        return ((JDateChooser)this.components[0]).getMinSelectableDate();
    }

    public void setMinSelectableDate(Date date) {
        for (int i = 0; i < 4; ++i) {
            ((JDateChooser)this.components[i]).setMinSelectableDate(date);
        }
    }

    public Date getMaxSelectableDate() {
        return ((JDateChooser)this.components[0]).getMaxSelectableDate();
    }

    public void setMaxSelectableDate(Date date) {
        for (int i = 0; i < 4; ++i) {
            ((JDateChooser)this.components[i]).setMaxSelectableDate(date);
        }
    }
}

