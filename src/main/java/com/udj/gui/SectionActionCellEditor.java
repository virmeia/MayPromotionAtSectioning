package com.udj.gui; 

import java.awt.Component;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

public class SectionActionCellEditor extends AbstractCellEditor implements TableCellEditor {
    
    private final JButton button;
    private final JFrame parentFrame; 
    private final StudentManagement parentPanel;
    
    private String currentProgram;
    private String currentYear;
    private String currentBlockName;
    
    public SectionActionCellEditor(JTable table, JFrame parentFrame, StudentManagement parentPanel) {
        this.parentFrame = parentFrame;
        this.parentPanel = parentPanel;
        this.button = new JButton();
        
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        
        button.setBackground(Color.decode("#3d1f5c"));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button.setText("Manage");

       button.addActionListener((ActionEvent e) -> {
           fireEditingStopped();
           
           ManageSection dialog = new ManageSection(parentFrame, true, currentBlockName, currentProgram, currentYear);
           dialog.setLocationRelativeTo(parentFrame);
           dialog.setVisible(true);
           
           if (parentPanel != null) {
               parentPanel.refreshTable();
           }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        this.currentBlockName = table.getValueAt(row, 0).toString();
        this.currentProgram = table.getValueAt(row, 1).toString();
        this.currentYear = table.getValueAt(row, 2).toString();   
        
        button.setText("Manage"); 
        if (isSelected) {
            button.setBackground(table.getSelectionBackground());
            button.setForeground(table.getSelectionForeground());
        } else {
            button.setBackground(Color.decode("#3d1f5c"));
            button.setForeground(Color.WHITE);
        }
        
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return "Manage"; 
    }
}