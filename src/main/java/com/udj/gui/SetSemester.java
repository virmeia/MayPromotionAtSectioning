package com.udj.gui;

import com.udj.logic.SystemConfigManager;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;

public class SetSemester extends JDialog {

    private JComboBox<String> SemCB;
    private JButton btnSave;
    private JLabel jLabel1;
    private JPanel jPanel1;

    public SetSemester(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);
        
        String current = SystemConfigManager.getSemester();
        SemCB.setSelectedItem(current);
        CustomComboBox.applyStyle(SemCB);
        SemCB.setBorder(new LineBorder(new Color(0x8750A6), 1, true)); 
    }

    private void initComponents() {
        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        SemCB = new JComboBox<>();
        btnSave = new JButton();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("System Configuration");
        setResizable(false);

        jPanel1.setBackground(Color.decode("#f4e8fa"));
        jPanel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        jPanel1.setLayout(new GridLayout(3, 1, 10, 15)); 

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jLabel1.setForeground(new Color(46, 20, 72)); 
        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
        jLabel1.setText("Set Active Semester");
        jPanel1.add(jLabel1);

        SemCB.setModel(new DefaultComboBoxModel<>(new String[] { "1st Semester", "2nd Semester" }));
        SemCB.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jPanel1.add(SemCB);

        btnSave.setText("SAVE CONFIGURATION");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSave.setBackground(new Color(135, 80, 166)); 
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        
        btnSave.addActionListener((java.awt.event.ActionEvent evt) -> {
            btnSaveActionPerformed(evt);
        });
        jPanel1.add(btnSave);

        getContentPane().add(jPanel1);
        pack(); 
        
        setSize(300, 200);
    }

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String selectedSem = SemCB.getSelectedItem().toString();
        String currentSem = SystemConfigManager.getSemester();

        if (selectedSem.equals(currentSem)) {
            this.dispose();
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "WARNING: Changing the semester to [" + selectedSem + "] will RESET the system.\n\n" +
            "• ALL CURRENT SCHEDULES will be DELETED.\n" +
            "• You will need to create new schedules for " + selectedSem + ".\n\n" +
            "Are you sure you want to proceed?", 
            "Confirm Semester Change", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            
            SystemConfigManager.setSemester(selectedSem);
            
            boolean cleared = com.udj.logic.ScheduleManager.clearAllSchedules();
            
            if (cleared) {
                JOptionPane.showMessageDialog(this, 
                    "System updated to: " + selectedSem + "\n" +
                    "Previous schedules have been cleared.", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                 JOptionPane.showMessageDialog(this, 
                    "System updated, but failed to clear schedules file.\n" +
                    "Please check file permissions.", 
                    "Warning", JOptionPane.WARNING_MESSAGE);
            }
            
            this.dispose();
        }
    }                                    
}