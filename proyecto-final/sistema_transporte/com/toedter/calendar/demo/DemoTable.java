/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.calendar.demo;

import com.toedter.calendar.JDateChooserCellEditor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.Date;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;

public class DemoTable
extends JPanel {
    private static final long serialVersionUID = -2823838920746867592L;

    public DemoTable() {
        super(new GridLayout(1, 0));
        this.setName("DemoTable");
        JTable jTable = new JTable(new DemoTableModel());
        jTable.setPreferredScrollableViewportSize(new Dimension(180, 32));
        jTable.setDefaultEditor(Date.class, new JDateChooserCellEditor());
        JScrollPane jScrollPane = new JScrollPane(jTable);
        this.add(jScrollPane);
    }

    class DemoTableModel
    extends AbstractTableModel {
        private static final long serialVersionUID = 3283465559187131559L;
        private final String[] columnNames = new String[]{"Empty Date", "Date set"};
        private final Object[][] data = new Object[][]{{null, new Date()}, {null, new Date()}};

        DemoTableModel() {
        }

        public int getColumnCount() {
            return this.columnNames.length;
        }

        public int getRowCount() {
            return this.data.length;
        }

        public String getColumnName(int n) {
            return this.columnNames[n];
        }

        public Object getValueAt(int n, int n2) {
            return this.data[n][n2];
        }

        public Class getColumnClass(int n) {
            return this.getValueAt(0, 1).getClass();
        }

        public boolean isCellEditable(int n, int n2) {
            return true;
        }

        public void setValueAt(Object object, int n, int n2) {
            this.data[n][n2] = object;
            this.fireTableCellUpdated(n, n2);
        }
    }
}

