/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.calendar;

import com.toedter.calendar.JDateChooser;
import java.awt.Component;
import java.util.Date;
import javax.swing.AbstractCellEditor;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

public class JDateChooserCellEditor
extends AbstractCellEditor
implements TableCellEditor {
    private static final long serialVersionUID = 917881575221755609L;
    private JDateChooser dateChooser = new JDateChooser();

    public Component getTableCellEditorComponent(JTable jTable, Object object, boolean bl, int n, int n2) {
        Date date = null;
        if (object instanceof Date) {
            date = (Date)object;
        }
        this.dateChooser.setDate(date);
        return this.dateChooser;
    }

    public Object getCellEditorValue() {
        return this.dateChooser.getDate();
    }
}

