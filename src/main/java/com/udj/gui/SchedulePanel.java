package com.udj.gui;

import com.udj.logic.ScheduleManager;
import com.udj.logic.ScheduleUtils;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;

public class SchedulePanel extends javax.swing.JPanel {

private TeacherDB parentFrame;
   
    public SchedulePanel(TeacherDB parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();     
        
        styleTable();
        ViewC.addActionListener(evt -> parentFrame.showPanel("VIEW"));
        EvalC.addActionListener(evt -> parentFrame.showPanel("STATUS"));
        GradeC.addActionListener(evt -> parentFrame.showPanel("GRADES"));
        ViewC1.setVisible(false);
        EvalC1.setVisible(false);
        GradeC1.setVisible(false);
        String teacherName = parentFrame.getCurrentTeacherName(); 
        loadFacultySchedule(teacherName);
    }
    
    private void loadFacultySchedule(String teacherName) {
        DefaultTableModel model = (DefaultTableModel) ScheduleTable.getModel();
        model.setRowCount(0);

        if (teacherName == null || teacherName.isEmpty()) return;

        List<String[]> allSchedules = ScheduleManager.getAllSchedules();
       
        for (String[] row : allSchedules) {

            if (row.length < 7) continue;

            String instructor = row[6]; 

            if (instructor.equalsIgnoreCase(teacherName) || instructor.contains(teacherName)) {
               
                String block = row[1];
                String code = row[2];
                String day = row[3];
                String time = row[4] + " - " + row[5]; 
                String courseName = ScheduleUtils.getCourseDescription(code);
                model.addRow(new Object[]{block, code, courseName, day, time});
            }
        }
    }
    
    private void styleTable() {
        ViewSchedule.setBorder(null);
        ViewSchedule.getViewport().setOpaque(true);
        ViewSchedule.getViewport().setBackground(Color.decode("#F4E8FA")); 
        ViewSchedule.setBorder(BorderFactory.createEmptyBorder());
        ScheduleTable.getTableHeader().setOpaque(false);
        ScheduleTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        ScheduleTable.getTableHeader().setForeground(Color.WHITE);
        ScheduleTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 14));
        ScheduleTable.getTableHeader().setReorderingAllowed(false);
        ScheduleTable.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 30));
        ScheduleTable.setBackground(Color.decode("#F4E8FA"));
        ScheduleTable.setForeground(Color.decode("#2E1448"));
        ScheduleTable.setFont(new java.awt.Font("Arial", Font.BOLD, 13));
        ScheduleTable.setSelectionBackground(Color.decode("#C8A8D8"));
        ScheduleTable.setSelectionForeground(Color.decode("#2E1448"));
        ScheduleTable.setShowGrid(true);
        ScheduleTable.setGridColor(new Color(140, 104, 160, 25)); 
        ScheduleTable.setIntercellSpacing(new java.awt.Dimension(5, 1));
        javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        ScheduleTable.setDefaultRenderer(Object.class, center);       
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ViewSchedule = new javax.swing.JScrollPane();
        ScheduleTable = new javax.swing.JTable();
        ViewC = new javax.swing.JButton();
        EvalC = new javax.swing.JButton();
        GradeC = new javax.swing.JButton();
        GradeC1 = new com.udj.gui.components.ButtonBG();
        EvalC1 = new com.udj.gui.components.ButtonBG();
        ViewC1 = new com.udj.gui.components.ButtonBG();
        BGPanel = new com.udj.gui.components.ButtonLabelBG();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ScheduleTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Block", "Course Code", "Course Name", "Day", "Time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScheduleTable.setGridColor(new java.awt.Color(143, 109, 160));
        ScheduleTable.setOpaque(false);
        ScheduleTable.setRowHeight(30);
        ViewSchedule.setViewportView(ScheduleTable);
        if (ScheduleTable.getColumnModel().getColumnCount() > 0) {
            ScheduleTable.getColumnModel().getColumn(0).setResizable(false);
            ScheduleTable.getColumnModel().getColumn(1).setResizable(false);
            ScheduleTable.getColumnModel().getColumn(2).setMinWidth(250);
            ScheduleTable.getColumnModel().getColumn(2).setPreferredWidth(250);
            ScheduleTable.getColumnModel().getColumn(2).setMaxWidth(250);
            ScheduleTable.getColumnModel().getColumn(3).setResizable(false);
            ScheduleTable.getColumnModel().getColumn(4).setResizable(false);
        }

        add(ViewSchedule, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 860, 367));

        ViewC.setBorderPainted(false);
        ViewC.setContentAreaFilled(false);
        ViewC.setFocusPainted(false);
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

        EvalC.setBorderPainted(false);
        EvalC.setContentAreaFilled(false);
        EvalC.setFocusPainted(false);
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

        GradeC.setBorderPainted(false);
        GradeC.setContentAreaFilled(false);
        GradeC.setFocusPainted(false);
        GradeC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GradeCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                GradeCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                GradeCMouseExited(evt);
            }
        });
        GradeC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GradeCActionPerformed(evt);
            }
        });
        add(GradeC, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 453, 180, 90));

        GradeC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StudButt.png"))); // NOI18N
        GradeC1.setBorderPainted(false);
        GradeC1.setContentAreaFilled(false);
        GradeC1.setFocusPainted(false);
        add(GradeC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 453, 180, 90));

        EvalC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StatButt.png"))); // NOI18N
        EvalC1.setBorderPainted(false);
        EvalC1.setContentAreaFilled(false);
        EvalC1.setFocusPainted(false);
        add(EvalC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, 180, 90));

        ViewC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ViewButt.png"))); // NOI18N
        ViewC1.setBorderPainted(false);
        ViewC1.setContentAreaFilled(false);
        ViewC1.setFocusPainted(false);
        add(ViewC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 450, 180, 90));

        BGPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SBG.png"))); // NOI18N
        add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void GradeCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GradeCActionPerformed
        
    }//GEN-LAST:event_GradeCActionPerformed

    private void GradeCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GradeCMouseClicked
        parentFrame.showPanel("GRADES");
        
        GradeC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_GradeCMouseClicked

    private void GradeCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GradeCMouseEntered
        GradeC1.setVisible(true);
    }//GEN-LAST:event_GradeCMouseEntered

    private void GradeCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GradeCMouseExited
        GradeC1.setVisible(false);
    }//GEN-LAST:event_GradeCMouseExited

    private void EvalCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseClicked
        parentFrame.showPanel("STATUS");
        
        EvalC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_EvalCMouseClicked

    private void EvalCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseEntered
       EvalC1.setVisible(true);
    }//GEN-LAST:event_EvalCMouseEntered

    private void EvalCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseExited
        EvalC1.setVisible(false);
    }//GEN-LAST:event_EvalCMouseExited

    private void EvalCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EvalCActionPerformed
        
    }//GEN-LAST:event_EvalCActionPerformed

    private void ViewCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseClicked
        parentFrame.showPanel("VIEW");
        
        ViewC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_ViewCMouseClicked

    private void ViewCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseEntered
        ViewC1.setVisible(true);
    }//GEN-LAST:event_ViewCMouseEntered

    private void ViewCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewCMouseExited
        ViewC1.setVisible(false);
    }//GEN-LAST:event_ViewCMouseExited

    private void ViewCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewCActionPerformed
        
    }//GEN-LAST:event_ViewCActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGPanel;
    private javax.swing.JButton EvalC;
    private javax.swing.JButton EvalC1;
    private javax.swing.JButton GradeC;
    private javax.swing.JButton GradeC1;
    private javax.swing.JTable ScheduleTable;
    private javax.swing.JButton ViewC;
    private javax.swing.JButton ViewC1;
    private javax.swing.JScrollPane ViewSchedule;
    // End of variables declaration//GEN-END:variables
}