package com.udj.gui;

import com.udj.logic.ScheduleManager;
import com.udj.logic.StudentManager;
import com.udj.logic.GradeManager; 
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class StudentsGradesPanel extends javax.swing.JPanel { 

    private final TeacherDB parentFrame;
    private String currentCourseCode = ""; 

    public StudentsGradesPanel(TeacherDB parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();

        styleTable();
        styleScrollBar();
        StudGradesScrollPane.setBorder(null);
        StudGradesScrollPane.getViewport().setOpaque(true);
        StudGradesScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        StudGradesScrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        CustomComboBox.applyStyle(CB);
        CB.setBorder(new LineBorder(new Color(0x8750A6), 1, true));

        SchedC.addActionListener(evt -> parentFrame.showPanel("SCHEDULE"));
        EvalC.addActionListener(evt -> parentFrame.showPanel("STATUS"));
        ViewC.addActionListener(evt -> parentFrame.showPanel("VIEW"));
        
        SchedC1.setVisible(false);
        EvalC1.setVisible(false);
        ViewC1.setVisible(false);
        DefaultTableModel model = (DefaultTableModel) StudGradesTable.getModel();
        model.setRowCount(0);
        loadTeacherSubjects();
    }
    
    private void loadTeacherSubjects() {
        String teacherName = parentFrame.getCurrentTeacherName();
        CB.removeAllItems();
        CB.addItem("Select Subject");
        
        Set<String> subjects = new HashSet<>();
        List<String[]> schedules = ScheduleManager.getAllSchedules();
        
        for (String[] sched : schedules) {
            if (sched.length > 6 && sched[6].equalsIgnoreCase(teacherName)) {
                subjects.add(sched[2]); 
            }
        }
        
        for (String subj : subjects) {
            CB.addItem(subj);
        }
    }
    
   private void loadStudentsForSubject(String courseCode) {
        DefaultTableModel model = (DefaultTableModel) StudGradesTable.getModel();
        model.setRowCount(0);
        
        String teacherName = parentFrame.getCurrentTeacherName();
        // Keep track of added IDs to prevent duplicates
        Set<String> addedIDs = new HashSet<>(); 
 
        // 1. Identify which sections (blocks) this teacher handles for this subject
        Set<String> targetBlocks = new HashSet<>();
        List<String[]> schedules = ScheduleManager.getAllSchedules();
        
        for (String[] sched : schedules) {
            if (sched[6].equalsIgnoreCase(teacherName) && sched[2].equalsIgnoreCase(courseCode)) {
                targetBlocks.add(sched[1].trim()); 
            }
        }
        
        List<String[]> allStudents = StudentManager.getAllStudents();
        
        // 2. Load REGULAR Students (Main Block matches Teacher's Section)
        for (String[] student : allStudents) {
            if (student.length > 9) {
                String block = student[9].trim();
                
                if (targetBlocks.contains(block)) {
                    String studentID = student[0];
                    if (!addedIDs.contains(studentID)) {
                        String name = student[1];
                        String[] grades = GradeManager.getStudentGrade(studentID, courseCode);
                        model.addRow(new Object[]{
                            studentID, name, grades[0], grades[1], grades[2], grades[3], grades[4]
                        });
                        addedIDs.add(studentID);
                    }
                }
            }
        }
        
        // 3. Load IRREGULAR Students (Seat-ins from StudentLoads.txt) [NEW LOGIC]
        // Iterate through each block the teacher handles to see if anyone is seating in.
        for (String block : targetBlocks) {
            // Retrieve list of IDs seating in this block for this subject
            List<String> irregularIDs = com.udj.logic.StudentLoadManager.getIrregularsInSection(block, courseCode);
            
            for (String irregID : irregularIDs) {
                if (addedIDs.contains(irregID)) continue; // Skip if already added

                // Find student details (Name) from main student list
                for (String[] student : allStudents) {
                    if (student[0].equals(irregID)) {
                        String name = student[1];
                        String[] grades = GradeManager.getStudentGrade(irregID, courseCode); // Grades are fetched by ID, so this works fine
                        
                        // Add to table with a tag so the teacher knows
                        model.addRow(new Object[]{
                            irregID, name + " (Seat-In)", grades[0], grades[1], grades[2], grades[3], grades[4]
                        });
                        addedIDs.add(irregID);
                        break; 
                    }
                }
            }
        }
    }
    
    private void styleScrollBar() {
        JScrollBar verticalBar = StudGradesScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = StudGradesScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
      
    private void styleTable() {
        StudGradesTable.getTableHeader().setOpaque(false);
        StudGradesTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        StudGradesTable.getTableHeader().setForeground(Color.WHITE);
        StudGradesTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        StudGradesTable.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 30));
        StudGradesTable.getTableHeader().setReorderingAllowed(false);
        StudGradesTable.setBackground(Color.decode("#F4E8FA"));
        StudGradesTable.setForeground(Color.decode("#2E1448"));
        StudGradesTable.setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        StudGradesTable.setSelectionBackground(Color.decode("#C8A8D8"));
        StudGradesTable.setSelectionForeground(Color.decode("#2E1448"));
        StudGradesTable.setShowGrid(true);
        StudGradesTable.setGridColor(new Color(140, 104, 160, 25)); 
        StudGradesTable.setIntercellSpacing(new java.awt.Dimension(4, 1));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        StudGradesScrollPane = new javax.swing.JScrollPane();
        StudGradesTable = new javax.swing.JTable();
        SaveButtonC = new javax.swing.JButton();
        CB = new javax.swing.JComboBox<>();
        SchedC = new javax.swing.JButton();
        EvalC = new javax.swing.JButton();
        ViewC = new javax.swing.JButton();
        EvalC1 = new com.udj.gui.components.ButtonBG();
        ViewC1 = new com.udj.gui.components.ButtonBG();
        SchedC1 = new com.udj.gui.components.ButtonBG();
        BGPanel = new com.udj.gui.components.ButtonLabelBG();

        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(1000, 600));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        StudGradesScrollPane.setBorder(null);
        StudGradesScrollPane.setOpaque(false);

        StudGradesTable.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        StudGradesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "Name", "Prelims", "Midterms", "Finals", "Final Grade", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true, true, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        StudGradesTable.setRowHeight(25);
        StudGradesScrollPane.setViewportView(StudGradesTable);
        if (StudGradesTable.getColumnModel().getColumnCount() > 0) {
            StudGradesTable.getColumnModel().getColumn(0).setMinWidth(130);
            StudGradesTable.getColumnModel().getColumn(0).setPreferredWidth(130);
            StudGradesTable.getColumnModel().getColumn(0).setMaxWidth(130);
            StudGradesTable.getColumnModel().getColumn(1).setResizable(false);
            StudGradesTable.getColumnModel().getColumn(2).setMinWidth(90);
            StudGradesTable.getColumnModel().getColumn(2).setPreferredWidth(90);
            StudGradesTable.getColumnModel().getColumn(2).setMaxWidth(90);
            StudGradesTable.getColumnModel().getColumn(3).setMinWidth(90);
            StudGradesTable.getColumnModel().getColumn(3).setPreferredWidth(90);
            StudGradesTable.getColumnModel().getColumn(3).setMaxWidth(90);
            StudGradesTable.getColumnModel().getColumn(4).setMinWidth(90);
            StudGradesTable.getColumnModel().getColumn(4).setPreferredWidth(90);
            StudGradesTable.getColumnModel().getColumn(4).setMaxWidth(90);
            StudGradesTable.getColumnModel().getColumn(5).setMinWidth(90);
            StudGradesTable.getColumnModel().getColumn(5).setPreferredWidth(90);
            StudGradesTable.getColumnModel().getColumn(5).setMaxWidth(90);
            StudGradesTable.getColumnModel().getColumn(6).setMinWidth(130);
            StudGradesTable.getColumnModel().getColumn(6).setPreferredWidth(130);
            StudGradesTable.getColumnModel().getColumn(6).setMaxWidth(130);
        }

        add(StudGradesScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, 861, 328));

        SaveButtonC.setBorderPainted(false);
        SaveButtonC.setContentAreaFilled(false);
        SaveButtonC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SaveButtonC.setFocusPainted(false);
        SaveButtonC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveButtonCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SaveButtonCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                SaveButtonCMouseExited(evt);
            }
        });
        SaveButtonC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveButtonCActionPerformed(evt);
            }
        });
        add(SaveButtonC, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 80, 70, 20));

        CB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Subject" }));
        CB.setToolTipText("");
        CB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBActionPerformed(evt);
            }
        });
        add(CB, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 82, 140, 20));

        SchedC.setBorderPainted(false);
        SchedC.setContentAreaFilled(false);
        SchedC.setRequestFocusEnabled(false);
        SchedC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SchedCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SchedCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                SchedCMouseExited(evt);
            }
        });
        SchedC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SchedCActionPerformed(evt);
            }
        });
        add(SchedC, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, 180, 90));

        EvalC.setBorderPainted(false);
        EvalC.setContentAreaFilled(false);
        EvalC.setRequestFocusEnabled(false);
        EvalC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EvalCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                EvalCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                EvalCMouseExited(evt);
            }
        });
        EvalC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EvalCActionPerformed(evt);
            }
        });
        add(EvalC, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, 180, 90));

        ViewC.setBorderPainted(false);
        ViewC.setContentAreaFilled(false);
        ViewC.setRequestFocusEnabled(false);
        ViewC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ViewCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ViewCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ViewCMouseExited(evt);
            }
        });
        ViewC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewCActionPerformed(evt);
            }
        });
        add(ViewC, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 450, 180, 90));

        EvalC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StatButt.png"))); // NOI18N
        EvalC1.setBorderPainted(false);
        EvalC1.setContentAreaFilled(false);
        EvalC1.setRequestFocusEnabled(false);
        add(EvalC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 450, 180, 90));

        ViewC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ViewButt.png"))); // NOI18N
        ViewC1.setBorderPainted(false);
        ViewC1.setContentAreaFilled(false);
        add(ViewC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 450, 180, 90));

        SchedC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SchedButt.png"))); // NOI18N
        SchedC1.setBorderPainted(false);
        SchedC1.setContentAreaFilled(false);
        add(SchedC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, 180, 90));

        BGPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SGBG.png"))); // NOI18N
        add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void ViewCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewCActionPerformed
       
    }//GEN-LAST:event_ViewCActionPerformed

    private void ViewCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseClicked
        parentFrame.showPanel("VIEW");    
        ViewC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_ViewCMouseClicked

    private void ViewCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseEntered
        ViewC1.setVisible(true);
        ViewC1.repaint();
        BGPanel.repaint();
    }//GEN-LAST:event_ViewCMouseEntered

    private void ViewCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseExited
        ViewC1.setVisible(false);
    }//GEN-LAST:event_ViewCMouseExited

    private void EvalCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseClicked
        parentFrame.showPanel("STATUS");
        EvalC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_EvalCMouseClicked

    private void EvalCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseEntered
        EvalC1.setVisible(true);
        EvalC1.repaint();
        BGPanel.repaint();
    }//GEN-LAST:event_EvalCMouseEntered

    private void EvalCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseExited
        EvalC1.setVisible(false);
    }//GEN-LAST:event_EvalCMouseExited

    private void EvalCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EvalCActionPerformed
      
    }//GEN-LAST:event_EvalCActionPerformed

    private void SchedCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseClicked
        parentFrame.showPanel("SCHEDULE");      
        SchedC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_SchedCMouseClicked

    private void SchedCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseEntered
        SchedC1.setVisible(true);
        SchedC1.repaint();
        BGPanel.repaint();
    }//GEN-LAST:event_SchedCMouseEntered

    private void SchedCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseExited
       SchedC1.setVisible(false);
    }//GEN-LAST:event_SchedCMouseExited

    private void SchedCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SchedCActionPerformed
     
    }//GEN-LAST:event_SchedCActionPerformed

    private void SaveButtonCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveButtonCActionPerformed

    }//GEN-LAST:event_SaveButtonCActionPerformed

    private void SaveButtonCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveButtonCMouseExited
       
    }//GEN-LAST:event_SaveButtonCMouseExited

    private void SaveButtonCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveButtonCMouseEntered
       
    }//GEN-LAST:event_SaveButtonCMouseEntered

    private void SaveButtonCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveButtonCMouseClicked
        if (currentCourseCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a subject first.");
            return;
        }
        
        DefaultTableModel model = (DefaultTableModel) StudGradesTable.getModel();
        int rows = model.getRowCount();
        int savedCount = 0;
        
        for (int i = 0; i < rows; i++) {
            String id = model.getValueAt(i, 0).toString();
            String prelim = (model.getValueAt(i, 2) != null) ? model.getValueAt(i, 2).toString() : "";
            String midterm = (model.getValueAt(i, 3) != null) ? model.getValueAt(i, 3).toString() : "";
            String finals = (model.getValueAt(i, 4) != null) ? model.getValueAt(i, 4).toString() : "";
            
            if (GradeManager.saveGrade(id, currentCourseCode, prelim, midterm, finals, parentFrame.getCurrentTeacherID())) {
                savedCount++;
            }
        }
        
        if (savedCount > 0) {
            JOptionPane.showMessageDialog(this, "Grades Saved Successfully!");
            loadStudentsForSubject(currentCourseCode); 
        }
    }//GEN-LAST:event_SaveButtonCMouseClicked

    private void CBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBActionPerformed
        String selected = (String) CB.getSelectedItem();
            if (selected == null || selected.equals("Select Subject")) {
               ((DefaultTableModel) StudGradesTable.getModel()).setRowCount(0);
               currentCourseCode = ""; 
            } else {
                currentCourseCode = selected;
                loadStudentsForSubject(currentCourseCode);
            }
    }//GEN-LAST:event_CBActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGPanel;
    private javax.swing.JComboBox<String> CB;
    private javax.swing.JButton EvalC;
    private javax.swing.JButton EvalC1;
    private javax.swing.JButton SaveButtonC;
    private javax.swing.JButton SchedC;
    private javax.swing.JButton SchedC1;
    private javax.swing.JScrollPane StudGradesScrollPane;
    private javax.swing.JTable StudGradesTable;
    private javax.swing.JButton ViewC;
    private javax.swing.JButton ViewC1;
    // End of variables declaration//GEN-END:variables
}