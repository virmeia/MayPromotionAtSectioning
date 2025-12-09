package com.udj.gui;

import com.udj.logic.AccountManager;
import com.udj.logic.StudentManager; // Import Student Manager
import com.udj.logic.FacultyManager; // Import Faculty Manager
import com.udj.gui.SystemAccountManagement;
import com.udj.gui.ViewStudent;
import com.udj.gui.ViewFaculty; // Import View Faculty Dialog
import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;

public class PendingActionCellEditor extends AbstractCellEditor implements TableCellEditor {
    private final PendingActionPanel panel;
    private final JTable table;
    private final SystemAccountManagement parentPanel;
    private int currentRow;
    
    public PendingActionCellEditor(JTable table, SystemAccountManagement parentPanel) {
        this.table = table;
        this.parentPanel = parentPanel;
        panel = new PendingActionPanel();
        
        // --- VIEW ACTION ---
        panel.addViewListener(e -> {
            fireEditingStopped();
            viewRecord(currentRow); // Changed method name to generic "viewRecord"
        });
        
        // --- CREATE ACTION ---
        panel.addCreateListener(e -> {
            fireEditingStopped();
            createAccount(currentRow);
        });
    }
    
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        currentRow = row;
        panel.setBackground(table.getSelectionBackground());
        return panel;
    }
    
    @Override
    public Object getCellEditorValue() { return ""; }
    
    // --- SMART VIEW LOGIC ---
    private void viewRecord(int row) {
        String id = table.getValueAt(row, 1).toString(); // Col 1 is ID
        
        Window parentWindow = SwingUtilities.getWindowAncestor(table);
        Frame frame = (parentWindow instanceof Frame) ? (Frame) parentWindow : null;
        
        // Check if ID exists in Student Database
        if (StudentManager.getStudent(id) != null) {
            ViewStudent viewDialog = new ViewStudent(frame, true);
            viewDialog.loadStudentDetails(id);
            viewDialog.setVisible(true);
        } 
        // Check if ID exists in Faculty Database
        else if (FacultyManager.getFaculty(id) != null) {
            ViewFaculty viewDialog = new ViewFaculty(frame, true);
            viewDialog.loadFacultyDetails(id);
            viewDialog.setVisible(true);
        } 
        else {
            JOptionPane.showMessageDialog(null, "Record details not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // --- SMART CREATE LOGIC ---
    private void createAccount(int row) {
        String id = table.getValueAt(row, 1).toString();
        
        String role = "";
        String defaultPass = "";
        
        // 1. Determine Role & Password Source
        String[] studentData = StudentManager.getStudent(id);
        String[] facultyData = FacultyManager.getFaculty(id);
        
        if (studentData != null) {
            role = "STUDENT";
            // Student Name is usually Index 1
            defaultPass = extractSurname(studentData[1]); 
        } 
        else if (facultyData != null) {
            role = "TEACHER";
            // Faculty Name is usually Index 1
            defaultPass = extractSurname(facultyData[1]); 
        } 
        else {
            JOptionPane.showMessageDialog(null, "Cannot identify user role for ID: " + id);
            return;
        }

        // 2. Confirmation Dialog
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Create " + role + " account for ID: " + id + "?\nDefault Password: " + defaultPass, 
            "Confirm Create", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // 3. Create Account
            boolean success = AccountManager.createAccount(id, id, defaultPass, role);
            
            if (success) {
                JOptionPane.showMessageDialog(null, "Account Created Successfully!");
                parentPanel.refreshActiveTable(); // Refresh the UI
            } else {
                JOptionPane.showMessageDialog(null, "Error creating account. ID might already exist.");
            }
        }
    }
    
    // --- HELPER: Extract Surname for Password ---
    private String extractSurname(String fullName) {
        if (fullName == null) return "123456"; // Fallback
        
        // Logic: "DELA CRUZ, Juan" -> "DELACRUZ"
        if (fullName.contains(",")) {
            return fullName.split(",")[0].trim().replace(" ", "");
        } else {
            // Fallback if no comma format
            return fullName.trim().replace(" ", "");
        }
    }
}