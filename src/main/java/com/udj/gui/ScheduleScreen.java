package com.udj.gui;
import com.udj.logic.StudentManager;
import com.udj.logic.ScheduleManager;
import com.udj.logic.ScheduleUtils;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JScrollBar;
import javax.swing.table.DefaultTableModel;

public class ScheduleScreen extends javax.swing.JPanel {

    private StudentProfileMain parentFrame;
    
    public ScheduleScreen(StudentProfileMain parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        
        // Setup UI
        styleTable();
        styleScrollBar();
        ViewSchedule.setBorder(null);
        ViewSchedule.getViewport().setOpaque(true);
        ViewSchedule.getViewport().setBackground(Color.decode("#F4E8FA")); 
        ViewSchedule.setBorder(BorderFactory.createEmptyBorder());
        
        LogoutC1.setVisible(false);
        
        // Navigation Listeners
        GradesC.addActionListener(evt -> parentFrame.showPanel("GRADES"));
        EvalC.addActionListener(evt -> parentFrame.showPanel("EVALUATION"));
        BackC.addActionListener(evt -> parentFrame.showMainProfile());
        
        // LOAD DATA
        loadStudentSchedule();
    }

    // --- CORE LOGIC: LOAD SCHEDULE ---
    private void loadStudentSchedule() {
        DefaultTableModel model = (DefaultTableModel) ScheduleTable.getModel();
        model.setRowCount(0); // Clear table
        
        // 1. Get Student ID
        String studentID = parentFrame.getLoggedInStudentId();
        if (studentID == null) return;

        // 2. Get Student Block
        String[] studentData = StudentManager.getStudent(studentID);
        if (studentData == null || studentData.length <= 9) return;
        
        // Assuming Block is index 9 (Adjust if your file format is different)
        String targetBlock = studentData[9].trim(); 

        // 3. Filter Schedules by Block
        List<String[]> allSchedules = ScheduleManager.getAllSchedules();
        
        for (String[] row : allSchedules) {
            // Schedule: [0]ID, [1]Block, [2]Code, [3]Day, [4]Start, [5]End, [6]Instructor
            String schedBlock = row[1];
            
            if (schedBlock.equalsIgnoreCase(targetBlock)) {
                String code = row[2];
                String day = row[3];
                String time = row[4] + " - " + row[5];
                String instructor = row[6];
                
                String courseName = ScheduleUtils.getCourseDescription(code);
                
                // Add Row: Code, Name, Day, Time, Instructor
                model.addRow(new Object[]{code, courseName, day, time, instructor});
            }
        }
    }
    
    // --- STYLING ---
    private void styleScrollBar() {
        JScrollBar verticalBar = ViewSchedule.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));
        JScrollBar horizontalBar = ViewSchedule.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }

    private void styleTable() {
        ScheduleTable.getTableHeader().setOpaque(false);
        ScheduleTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        ScheduleTable.getTableHeader().setForeground(Color.WHITE);
        ScheduleTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 14));
        
        Dimension d = ScheduleTable.getTableHeader().getPreferredSize();
        d.height = 30;
        ScheduleTable.getTableHeader().setPreferredSize(d);
        ScheduleTable.getTableHeader().setReorderingAllowed(false);
        ScheduleTable.setBackground(Color.decode("#F4E8FA"));
        ScheduleTable.setForeground(Color.decode("#2E1448"));
        ScheduleTable.setFont(new java.awt.Font("Arial", Font.BOLD, 13));
        ScheduleTable.setSelectionBackground(Color.decode("#C8A8D8"));
        ScheduleTable.setSelectionForeground(Color.decode("#2E1448"));
        ScheduleTable.setShowGrid(true);
        ScheduleTable.setGridColor(new Color(140, 104, 160, 25)); 
        ScheduleTable.setIntercellSpacing(new java.awt.Dimension(5, 1));
        ScheduleTable.setFillsViewportHeight(true);
        
        javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        ScheduleTable.setDefaultRenderer(Object.class, center);        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LogoutC = new javax.swing.JButton();
        BackC = new javax.swing.JButton();
        EvalC = new javax.swing.JButton();
        GradesC = new javax.swing.JButton();
        LogoutC1 = new com.udj.gui.components.ButtonBG();
        ViewSchedule = new javax.swing.JScrollPane();
        ScheduleTable = new javax.swing.JTable();
        BGPanel = new com.udj.gui.components.ButtonLabelBG();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        BackC.setBorderPainted(false);
        BackC.setContentAreaFilled(false);
        BackC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add(BackC, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 540, 150, 50));

        EvalC.setBorderPainted(false);
        EvalC.setContentAreaFilled(false);
        EvalC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add(EvalC, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, 150, 50));

        GradesC.setBorderPainted(false);
        GradesC.setContentAreaFilled(false);
        GradesC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        GradesC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                GradesCMouseClicked(evt);
            }
        });
        add(GradesC, new org.netbeans.lib.awtextra.AbsoluteConstraints(339, 537, 150, 50));

        LogoutC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LogoutC1.png"))); // NOI18N
        LogoutC1.setBorderPainted(false);
        LogoutC1.setContentAreaFilled(false);
        LogoutC1.setMaximumSize(new java.awt.Dimension(438, 202));
        LogoutC1.setMinimumSize(new java.awt.Dimension(438, 202));
        add(LogoutC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 10, 120, 40));

        ScheduleTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Course Code", "Course Name", "Day", "Time", "Instructor"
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
            ScheduleTable.getColumnModel().getColumn(0).setMinWidth(120);
            ScheduleTable.getColumnModel().getColumn(0).setPreferredWidth(120);
            ScheduleTable.getColumnModel().getColumn(0).setMaxWidth(120);
            ScheduleTable.getColumnModel().getColumn(1).setResizable(false);
            ScheduleTable.getColumnModel().getColumn(2).setMinWidth(120);
            ScheduleTable.getColumnModel().getColumn(2).setPreferredWidth(120);
            ScheduleTable.getColumnModel().getColumn(2).setMaxWidth(120);
            ScheduleTable.getColumnModel().getColumn(3).setMinWidth(120);
            ScheduleTable.getColumnModel().getColumn(3).setPreferredWidth(120);
            ScheduleTable.getColumnModel().getColumn(3).setMaxWidth(120);
            ScheduleTable.getColumnModel().getColumn(4).setResizable(false);
        }

        add(ViewSchedule, new org.netbeans.lib.awtextra.AbsoluteConstraints(65, 110, 870, 380));

        BGPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ScheduleMain.png"))); // NOI18N
        add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
    }// </editor-fold>//GEN-END:initComponents

    private void LogoutCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseClicked
        java.awt.Frame parentFrame = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
        new Logout((javax.swing.JFrame) parentFrame).setVisible(true);
    }//GEN-LAST:event_LogoutCMouseClicked

    private void LogoutCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseEntered
        LogoutC1.setVisible(true);
    }//GEN-LAST:event_LogoutCMouseEntered

    private void LogoutCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutCMouseExited
        LogoutC1.setVisible(false);
    }//GEN-LAST:event_LogoutCMouseExited

    private void GradesCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_GradesCMouseClicked
        parentFrame.showPanel("GRADES");
    }//GEN-LAST:event_GradesCMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGPanel;
    private javax.swing.JButton BackC;
    private javax.swing.JButton EvalC;
    private javax.swing.JButton GradesC;
    private javax.swing.JButton LogoutC;
    private javax.swing.JButton LogoutC1;
    private javax.swing.JTable ScheduleTable;
    private javax.swing.JScrollPane ViewSchedule;
    // End of variables declaration//GEN-END:variables
}
