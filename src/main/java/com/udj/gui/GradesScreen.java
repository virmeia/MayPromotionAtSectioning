package com.udj.gui;

import com.udj.logic.FacultyManager;
import com.udj.logic.StudentManager;
import com.udj.logic.ScheduleManager;
import com.udj.logic.ScheduleUtils;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JScrollBar;
import javax.swing.table.DefaultTableModel;

public class GradesScreen extends javax.swing.JPanel {

  private final StudentProfileMain parentFrame;
    
    public GradesScreen(StudentProfileMain parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        
        styleTable();
        styleScrollBar();
        GradesScrollPane.setBorder(null);
        GradesScrollPane.getViewport().setOpaque(true);
        GradesScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        GradesScrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        LogoutC1.setVisible(false);
        
        SchedC.addActionListener(evt -> parentFrame.showPanel("SCHEDULE"));
        EvalC.addActionListener(evt -> parentFrame.showPanel("EVALUATION"));
        BackC.addActionListener(evt -> parentFrame.showMainProfile());
        
        loadStudentGrades();
    }
    
    private void loadStudentGrades() {
        DefaultTableModel model = (DefaultTableModel) GradesTable.getModel();
        model.setRowCount(0); 
        
        String studentID = parentFrame.getLoggedInStudentId();
        if (studentID == null) return;

        String[] studentData = StudentManager.getStudent(studentID);
        String targetBlock = (studentData != null && studentData.length > 9) ? studentData[9].trim() : "N/A";
        
        Set<String> addedCourses = new HashSet<>();

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("src/main/resources/data/GradesData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); 
                if (data.length >= 7 && data[0].equals(studentID)) {
                    String code = data[1];
                    String finalGrade = data[5];
                    String status = data[6]; 
                    
                    if (finalGrade.isEmpty()) finalGrade = status; 
                    
                    String courseName = ScheduleUtils.getCourseDescription(code);
                    String teacherID = (data.length > 7) ? data[7] : "N/A";
                    String instructorName = getTeacherName(teacherID);
                    
                    model.insertRow(0, new Object[]{code, courseName, instructorName, finalGrade, status});
                    addedCourses.add(code);
                }
            }
        } catch (Exception e) {}

        List<String[]> allSchedules = ScheduleManager.getAllSchedules();
        
        for (String[] row : allSchedules) {
            String schedBlock = row[1];
            String code = row[2];
            
            if (schedBlock.equalsIgnoreCase(targetBlock)) {
                if (!addedCourses.contains(code)) {
                    String instructorID = row[6];
                    String instructorName = getTeacherName(instructorID);
                    String courseName = ScheduleUtils.getCourseDescription(code);

                    model.insertRow(0, new Object[]{code, courseName, instructorName, "N/A", "Enrolled"});
                }
            }
        }
    }
    
    private String getTeacherName(String teacherID) {
        if (teacherID == null || teacherID.equals("N/A") || teacherID.isEmpty()) return "TBA";
        String[] faculty = FacultyManager.getFaculty(teacherID);
        if (faculty != null && faculty.length > 1) {
            return faculty[1]; 
        }
        return teacherID; 
    }
    
    private void styleScrollBar() {
        JScrollBar verticalBar = GradesScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));
        JScrollBar horizontalBar = GradesScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }

    private void styleTable() {
        GradesTable.getTableHeader().setOpaque(false);
        GradesTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        GradesTable.getTableHeader().setForeground(Color.WHITE);
        GradesTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 14));
        
        Dimension d = GradesTable.getTableHeader().getPreferredSize();
        d.height = 30;
        GradesTable.getTableHeader().setPreferredSize(d);
        
        GradesTable.setBackground(Color.decode("#F4E8FA"));
        GradesTable.setForeground(Color.decode("#2E1448"));
        GradesTable.setFont(new java.awt.Font("Arial", Font.BOLD, 13));
        GradesTable.setSelectionBackground(Color.decode("#C8A8D8"));
        GradesTable.setSelectionForeground(Color.decode("#2E1448"));
        GradesTable.setShowGrid(true);
        GradesTable.setGridColor(new Color(140, 104, 160, 25)); 
        GradesTable.setIntercellSpacing(new java.awt.Dimension(5, 1));
        GradesTable.setFillsViewportHeight(true);
        
        javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        GradesTable.setDefaultRenderer(Object.class, center);        
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SchedC = new javax.swing.JButton();
        EvalC = new javax.swing.JButton();
        LogoutC = new javax.swing.JButton();
        LogoutC1 = new javax.swing.JButton();
        BackC = new javax.swing.JButton();
        GradesScrollPane = new javax.swing.JScrollPane();
        GradesTable = new javax.swing.JTable();
        BGPanel = new com.udj.gui.components.ButtonLabelBG();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SchedC.setBorderPainted(false);
        SchedC.setContentAreaFilled(false);
        SchedC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SchedC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SchedCMouseClicked(evt);
            }
        });
        add(SchedC, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 540, 150, 50));

        EvalC.setBorderPainted(false);
        EvalC.setContentAreaFilled(false);
        EvalC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        EvalC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EvalCMouseClicked(evt);
            }
        });
        add(EvalC, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, 150, 50));

        LogoutC.setBorderPainted(false);
        LogoutC.setContentAreaFilled(false);
        LogoutC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LogoutC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoutCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LogoutCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LogoutCMouseExited(evt);
            }
        });
        add(LogoutC, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 20, 110, 30));

        LogoutC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LogoutC1.png"))); // NOI18N
        LogoutC1.setBorderPainted(false);
        LogoutC1.setContentAreaFilled(false);
        LogoutC1.setMaximumSize(new java.awt.Dimension(438, 202));
        LogoutC1.setMinimumSize(new java.awt.Dimension(438, 202));
        add(LogoutC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 10, 120, 40));

        BackC.setBorderPainted(false);
        BackC.setContentAreaFilled(false);
        BackC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add(BackC, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 540, 150, 50));

        GradesScrollPane.setBackground(new java.awt.Color(238, 221, 242));
        GradesScrollPane.setBorder(null);
        GradesScrollPane.setColumnHeaderView(null);

        GradesTable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        GradesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Course Code", "Course Name", "Instructor", "Grades", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        GradesTable.setGridColor(new java.awt.Color(143, 109, 160));
        GradesTable.setOpaque(false);
        GradesTable.setRowHeight(30);
        GradesTable.setShowGrid(false);
        GradesTable.getTableHeader().setReorderingAllowed(false);
        GradesScrollPane.setViewportView(GradesTable);
        if (GradesTable.getColumnModel().getColumnCount() > 0) {
            GradesTable.getColumnModel().getColumn(0).setMinWidth(120);
            GradesTable.getColumnModel().getColumn(0).setPreferredWidth(120);
            GradesTable.getColumnModel().getColumn(0).setMaxWidth(120);
            GradesTable.getColumnModel().getColumn(1).setResizable(false);
            GradesTable.getColumnModel().getColumn(2).setResizable(false);
            GradesTable.getColumnModel().getColumn(3).setMinWidth(120);
            GradesTable.getColumnModel().getColumn(3).setPreferredWidth(120);
            GradesTable.getColumnModel().getColumn(3).setMaxWidth(120);
            GradesTable.getColumnModel().getColumn(4).setMinWidth(120);
            GradesTable.getColumnModel().getColumn(4).setPreferredWidth(120);
            GradesTable.getColumnModel().getColumn(4).setMaxWidth(120);
        }

        add(GradesScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(65, 110, 870, 380));

        BGPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/GradesMain.png"))); // NOI18N
        add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void LogoutCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseClicked
        new Logout((javax.swing.JFrame) parentFrame).setVisible(true);
    }//GEN-LAST:event_LogoutCMouseClicked

    private void LogoutCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseEntered
        LogoutC1.setVisible(true);
    }//GEN-LAST:event_LogoutCMouseEntered

    private void LogoutCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseExited
        LogoutC1.setVisible(false);
    }//GEN-LAST:event_LogoutCMouseExited

    private void SchedCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseClicked
        parentFrame.showPanel("SCHEDULE");
    }//GEN-LAST:event_SchedCMouseClicked

    private void EvalCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EvalCMouseClicked
        parentFrame.showPanel("EVALUATION");
    }//GEN-LAST:event_EvalCMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGPanel;
    private javax.swing.JButton BackC;
    private javax.swing.JButton EvalC;
    private javax.swing.JScrollPane GradesScrollPane;
    private javax.swing.JTable GradesTable;
    private javax.swing.JButton LogoutC;
    private javax.swing.JButton LogoutC1;
    private javax.swing.JButton SchedC;
    // End of variables declaration//GEN-END:variables
}
