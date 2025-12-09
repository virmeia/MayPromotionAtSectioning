package com.udj.gui;

import com.udj.logic.ScheduleManager;
import com.udj.logic.StudentManager;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JScrollBar;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class ViewStudentsPanel extends javax.swing.JPanel {
    private static final String PLACEHOLDER_TEXT = "Search Name or ID";
    private TeacherDB parentFrame;
    private TableRowSorter<DefaultTableModel> rowSorter;

    public ViewStudentsPanel(TeacherDB parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();

        DefaultTableModel model = (DefaultTableModel) ClassList.getModel();
        model.setRowCount(0); 
        rowSorter = new TableRowSorter<>(model);
        ClassList.setRowSorter(rowSorter);
        loadStudentsForTeacher();
        styleTable();
        styleScrollBar();
        
        ClassListScrollPane.setBorder(null);
        ClassListScrollPane.getViewport().setOpaque(true);
        ClassListScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        ClassListScrollPane.setBorder(BorderFactory.createEmptyBorder());
        SchedC.addActionListener(evt -> parentFrame.showPanel("SCHEDULE"));
        EvalC.addActionListener(evt -> parentFrame.showPanel("STATUS"));
        GradeC.addActionListener(evt -> parentFrame.showPanel("GRADES"));        
        SchedC1.setVisible(false);
        EvalC1.setVisible(false);
        GradeC1.setVisible(false);
        
        Search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
        public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
        public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
        public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }

        private void filter() {
                String text = Search.getText().trim();
                if (text.equals(PLACEHOLDER_TEXT) || text.isEmpty()) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
                }
            }
        });
    }
    
    private void loadStudentsForTeacher() {
        String teacherName = parentFrame.getCurrentTeacherName();
        if (teacherName == null) return;

        DefaultTableModel model = (DefaultTableModel) ClassList.getModel();
        model.setRowCount(0);

        Set<String> teacherBlocks = new HashSet<>();
        List<String[]> schedules = ScheduleManager.getAllSchedules();
        
        for (String[] sched : schedules) {
            if (sched.length > 6 && sched[6].equalsIgnoreCase(teacherName)) {
                teacherBlocks.add(sched[1].trim());
            }
        }
        
        List<String[]> allStudents = StudentManager.getAllStudents();
        
        for (String[] student : allStudents) {
            if (student.length > 9) {
                String studentBlock = student[9].trim();
                
                if (teacherBlocks.contains(studentBlock)) {
                    model.addRow(new Object[]{
                        student[0], 
                        student[1], 
                        student[2], 
                        student[5], 
                        student[3], 
                        student[6]  
                    });
                }
            }
        }
    }

     private void styleScrollBar() {
        JScrollBar verticalBar = ClassListScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = ClassListScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
    
    private void styleTable() {
        ClassList.getTableHeader().setOpaque(false);
        ClassList.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        ClassList.getTableHeader().setForeground(Color.WHITE);
        ClassList.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        ClassList.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 30));
        ClassList.getTableHeader().setReorderingAllowed(false);
        ClassList.setBackground(Color.decode("#F4E8FA"));
        ClassList.setForeground(Color.decode("#2E1448"));
        ClassList.setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        ClassList.setSelectionBackground(Color.decode("#C8A8D8"));
        ClassList.setSelectionForeground(Color.decode("#2E1448"));
        ClassList.setShowGrid(true);
        ClassList.setGridColor(new Color(140, 104, 160, 25)); 
        ClassList.setIntercellSpacing(new java.awt.Dimension(4, 1));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ClassListScrollPane = new javax.swing.JScrollPane();
        ClassList = new javax.swing.JTable();
        EvalC = new javax.swing.JButton();
        GradeC = new javax.swing.JButton();
        SchedC = new javax.swing.JButton();
        EvalC1 = new com.udj.gui.components.ButtonBG();
        SchedC1 = new com.udj.gui.components.ButtonBG();
        GradeC1 = new com.udj.gui.components.ButtonBG();
        Search = new javax.swing.JTextField();
        BGPanel = new com.udj.gui.components.ButtonLabelBG();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ClassList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Student Name", "Program", "Year Level", "Department", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ClassList.setRowHeight(25);
        ClassListScrollPane.setViewportView(ClassList);
        if (ClassList.getColumnModel().getColumnCount() > 0) {
            ClassList.getColumnModel().getColumn(0).setMinWidth(90);
            ClassList.getColumnModel().getColumn(0).setPreferredWidth(90);
            ClassList.getColumnModel().getColumn(0).setMaxWidth(90);
            ClassList.getColumnModel().getColumn(1).setMinWidth(150);
            ClassList.getColumnModel().getColumn(1).setPreferredWidth(150);
            ClassList.getColumnModel().getColumn(1).setMaxWidth(150);
            ClassList.getColumnModel().getColumn(2).setResizable(false);
            ClassList.getColumnModel().getColumn(3).setMinWidth(100);
            ClassList.getColumnModel().getColumn(3).setPreferredWidth(100);
            ClassList.getColumnModel().getColumn(3).setMaxWidth(100);
            ClassList.getColumnModel().getColumn(4).setMinWidth(150);
            ClassList.getColumnModel().getColumn(4).setPreferredWidth(150);
            ClassList.getColumnModel().getColumn(4).setMaxWidth(150);
            ClassList.getColumnModel().getColumn(5).setMinWidth(90);
            ClassList.getColumnModel().getColumn(5).setPreferredWidth(90);
            ClassList.getColumnModel().getColumn(5).setMaxWidth(90);
        }

        add(ClassListScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 107, 860, 330));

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
        add(EvalC, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, 180, 90));

        GradeC.setBorderPainted(false);
        GradeC.setContentAreaFilled(false);
        GradeC.setRequestFocusEnabled(false);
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
        add(GradeC, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 453, 180, 90));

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
        add(SchedC, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, 180, 90));

        EvalC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StatButt.png"))); // NOI18N
        EvalC1.setBorderPainted(false);
        EvalC1.setContentAreaFilled(false);
        EvalC1.setRequestFocusEnabled(false);
        add(EvalC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, 180, 90));

        SchedC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SchedButt.png"))); // NOI18N
        SchedC1.setBorderPainted(false);
        SchedC1.setContentAreaFilled(false);
        SchedC1.setRequestFocusEnabled(false);
        add(SchedC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, 180, 90));

        GradeC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StudButt.png"))); // NOI18N
        GradeC1.setBorderPainted(false);
        GradeC1.setContentAreaFilled(false);
        GradeC1.setRequestFocusEnabled(false);
        add(GradeC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 453, 180, 90));

        Search.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        Search.setForeground(new java.awt.Color(102, 102, 102));
        Search.setText("Search Name or ID"); // NOI18N
        Search.setBorder(null);
        Search.setPreferredSize(new java.awt.Dimension(180, 25));
        Search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SearchFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SearchFocusLost(evt);
            }
        });
        Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchActionPerformed(evt);
            }
        });
        add(Search, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 78, 170, 20));
        Search.setOpaque(false);

        BGPanel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/VSBG.png"))); // NOI18N
        add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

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

    private void SchedCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseClicked
        parentFrame.showPanel("SCHEDULE");       
        SchedC1.setVisible(true);
        BGPanel.repaint();
    }//GEN-LAST:event_SchedCMouseClicked

    private void SchedCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseEntered
        SchedC1.setVisible(true);
    }//GEN-LAST:event_SchedCMouseEntered

    private void SchedCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SchedCMouseExited
        SchedC1.setVisible(false);
    }//GEN-LAST:event_SchedCMouseExited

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

    private void SearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SearchFocusGained
        if (Search.getText().equals(PLACEHOLDER_TEXT)) {
            Search.setText("");
            Search.setForeground(java.awt.Color.BLACK);
        }
    }//GEN-LAST:event_SearchFocusGained

    private void SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SearchFocusLost
        if (Search.getText().trim().isEmpty()) {
            Search.setText(PLACEHOLDER_TEXT);
            Search.setForeground(java.awt.Color.GRAY);
        }
    }//GEN-LAST:event_SearchFocusLost

    private void SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchActionPerformed
        String text = Search.getText().trim();
        if (text.trim().length() == 0 || text.equals(PLACEHOLDER_TEXT)) {
            rowSorter.setRowFilter(null);
        } else {
            rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
        }
    }//GEN-LAST:event_SearchActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGPanel;
    private javax.swing.JTable ClassList;
    private javax.swing.JScrollPane ClassListScrollPane;
    private javax.swing.JButton EvalC;
    private javax.swing.JButton EvalC1;
    private javax.swing.JButton GradeC;
    private javax.swing.JButton GradeC1;
    private javax.swing.JButton SchedC;
    private javax.swing.JButton SchedC1;
    private javax.swing.JTextField Search;
    // End of variables declaration//GEN-END:variables
}
