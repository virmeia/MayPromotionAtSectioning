package com.udj.gui; 

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class SectionActionCellRenderer extends JButton implements TableCellRenderer {

    public SectionActionCellRenderer() {
        setOpaque(true); 
        setContentAreaFilled(true); 
        setBorderPainted(false); 
        setFocusPainted(false);
        
        setFont(new Font("Arial", Font.BOLD, 12));
        setForeground(Color.WHITE); 
        
        setBackground(Color.decode("#3d1f5c")); 
        
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        setText("Manage");
        
        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(Color.decode("#3d1f5c"));
            setForeground(Color.WHITE);
        }
        
        return this;
    }
}