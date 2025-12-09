package com.udj.gui;

import com.udj.logic.FacultyManager;
import com.udj.logic.ScheduleManager; 
import com.udj.logic.ScheduleUtils;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ViewFaculty extends javax.swing.JDialog {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewFaculty.class.getName());

    public ViewFaculty(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        DefaultTableModel model = (DefaultTableModel) ViewFacultyTable.getModel();
        model.setRowCount(0);
        styleTable();
        styleScrollBar();
        disableEditing();
        ViewFacultyScrollPane.setBorder(null);
        ViewFacultyScrollPane.getViewport().setOpaque(true);
        ViewFacultyScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        ViewFacultyScrollPane.setBorder(BorderFactory.createEmptyBorder());
        BackB.setVisible(false);
    }
    
    private void disableEditing() {
     JTextField[] fields = {
            Name, FacultyID, Department, EmploymentType, College, Email, City
        };
        for (JTextField field : fields) {
            field.setEditable(false);                  
            field.setOpaque(false);                    
            field.setBorder(null);                     
            field.setFont(new Font("Arial", Font.BOLD, 12)); 
            field.setForeground(new Color(0x2E1448));   
            field.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR)); 
        }
    }
    
   public void loadFacultyDetails(String id) {
        String[] data = FacultyManager.getFaculty(id);
        
        if (data != null) { 
            FacultyID.setText(data[0]);
            String facultyName = data[1]; 
            Name.setText(facultyName);
            Department.setText(data[2]);
            EmploymentType.setText(data[3]);
            College.setText(data[4]);
            Email.setText(data[5]);
            City.setText(data[6]);              
            
            loadFacultySchedule(facultyName);
            
        } else {
            JOptionPane.showMessageDialog(this, "Faculty not found.");
            this.dispose();
        }
    }
   
    private void loadFacultySchedule(String teacherName) {
        DefaultTableModel model = (DefaultTableModel) ViewFacultyTable.getModel();
        model.setRowCount(0); 
      
        List<String[]> allSchedules = ScheduleManager.getAllSchedules();
        
        for (String[] row : allSchedules) {
            String instructor = row[6];

            if (instructor.equalsIgnoreCase(teacherName)) {
                
                String block = row[1];
                String code = row[2];
                String day = row[3];
                String time = row[4] + " - " + row[5]; 
      
                String courseName = ScheduleUtils.getCourseDescription(code);
               
                model.addRow(new Object[]{block, code, courseName, day, time});
            }
        }
    }
    
    private void styleScrollBar() {
        JScrollBar verticalBar = ViewFacultyScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = ViewFacultyScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
    
    private void styleTable() {
        ViewFacultyTable.getTableHeader().setOpaque(false);
        ViewFacultyTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        ViewFacultyTable.getTableHeader().setForeground(Color.WHITE);
        ViewFacultyTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 14));
        ViewFacultyTable.getTableHeader().setReorderingAllowed(false);
        ViewFacultyTable.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 30));
        ViewFacultyTable.setBackground(Color.decode("#F4E8FA"));
        ViewFacultyTable.setForeground(Color.decode("#2E1448"));
        ViewFacultyTable.setFont(new java.awt.Font("Arial", Font.BOLD, 13));
        ViewFacultyTable.setSelectionBackground(Color.decode("#C8A8D8"));
        ViewFacultyTable.setSelectionForeground(Color.decode("#2E1448"));
        ViewFacultyTable.setShowGrid(true);
        ViewFacultyTable.setGridColor(new Color(140, 104, 160, 25)); 
        ViewFacultyTable.setIntercellSpacing(new java.awt.Dimension(5, 1));
        javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        ViewFacultyTable.setDefaultRenderer(Object.class, center);       
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ViewFacultyScrollPane = new javax.swing.JScrollPane();
        ViewFacultyTable = new javax.swing.JTable();
        BGPanel = new javax.swing.JPanel();
        Name = new javax.swing.JTextField();
        FacultyID = new javax.swing.JTextField();
        Department = new javax.swing.JTextField();
        EmploymentType = new javax.swing.JTextField();
        College = new javax.swing.JTextField();
        Email = new javax.swing.JTextField();
        City = new javax.swing.JTextField();
        FInfoL = new javax.swing.JLabel();
        FInfoL1 = new javax.swing.JLabel();
        Back = new javax.swing.JLabel();
        BackB = new com.udj.gui.components.ButtonLabelBG();
        ViewStudentL = new javax.swing.JLabel();
        ViewFacultyBG = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ViewFacultyTable.setModel(new javax.swing.table.DefaultTableModel(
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
        ViewFacultyTable.setGridColor(new java.awt.Color(143, 109, 160));
        ViewFacultyTable.setOpaque(false);
        ViewFacultyTable.setRowHeight(30);
        ViewFacultyScrollPane.setViewportView(ViewFacultyTable);
        if (ViewFacultyTable.getColumnModel().getColumnCount() > 0) {
            ViewFacultyTable.getColumnModel().getColumn(0).setMinWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(0).setPreferredWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(0).setMaxWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(1).setMinWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(1).setPreferredWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(1).setMaxWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(2).setResizable(false);
            ViewFacultyTable.getColumnModel().getColumn(3).setMinWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(3).setPreferredWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(3).setMaxWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(4).setMinWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(4).setPreferredWidth(150);
            ViewFacultyTable.getColumnModel().getColumn(4).setMaxWidth(150);
        }

        getContentPane().add(ViewFacultyScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 313, 900, 250));

        BGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Name.setBorder(null);
        Name.setFocusable(false);
        Name.setRequestFocusEnabled(false);
        BGPanel.add(Name, new org.netbeans.lib.awtextra.AbsoluteConstraints(187, 138, 284, 17));

        FacultyID.setBorder(null);
        FacultyID.setFocusable(false);
        FacultyID.setRequestFocusEnabled(false);
        BGPanel.add(FacultyID, new org.netbeans.lib.awtextra.AbsoluteConstraints(187, 163, 284, 17));

        Department.setBorder(null);
        Department.setFocusable(false);
        Department.setRequestFocusEnabled(false);
        BGPanel.add(Department, new org.netbeans.lib.awtextra.AbsoluteConstraints(188, 189, 284, 17));

        EmploymentType.setBorder(null);
        EmploymentType.setFocusable(false);
        EmploymentType.setRequestFocusEnabled(false);
        BGPanel.add(EmploymentType, new org.netbeans.lib.awtextra.AbsoluteConstraints(638, 189, 284, 17));

        College.setBorder(null);
        College.setFocusable(false);
        College.setRequestFocusEnabled(false);
        BGPanel.add(College, new org.netbeans.lib.awtextra.AbsoluteConstraints(188, 215, 284, 17));

        Email.setBorder(null);
        Email.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        Email.setFocusable(false);
        Email.setRequestFocusEnabled(false);
        BGPanel.add(Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(638, 137, 284, 18));

        City.setBorder(null);
        City.setFocusable(false);
        City.setRequestFocusEnabled(false);
        BGPanel.add(City, new org.netbeans.lib.awtextra.AbsoluteConstraints(638, 163, 284, 17));

        FInfoL.setFont(new java.awt.Font("Product Sans", 1, 18)); // NOI18N
        FInfoL.setForeground(new java.awt.Color(61, 31, 92));
        FInfoL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        FInfoL.setText("Faculty Information                       ");
        BGPanel.add(FInfoL, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 360, 100));

        FInfoL1.setFont(new java.awt.Font("Product Sans", 1, 18)); // NOI18N
        FInfoL1.setForeground(new java.awt.Color(61, 31, 92));
        FInfoL1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        FInfoL1.setText("Faculty Assigned Classes           ");
        BGPanel.add(FInfoL1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 235, 360, 90));

        Back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BackMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BackMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BackMouseExited(evt);
            }
        });
        BGPanel.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(957, 16, 28, 28));

        BackB.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackIcon.png"))); // NOI18N
        BGPanel.add(BackB, new org.netbeans.lib.awtextra.AbsoluteConstraints(956, 10, 30, 40));

        ViewStudentL.setFont(new java.awt.Font("Product Sans", 1, 20)); // NOI18N
        ViewStudentL.setForeground(new java.awt.Color(255, 255, 255));
        ViewStudentL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ViewStudentL.setText("VIEWING FACULTY RECORD");
        BGPanel.add(ViewStudentL, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 60));

        ViewFacultyBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ViewFaculty.png"))); // NOI18N
        BGPanel.add(ViewFacultyBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BackMouseClicked
        BackB.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BackMouseClicked

    private void BackMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BackMouseEntered
        BackB.setVisible(true);
    }//GEN-LAST:event_BackMouseEntered

    private void BackMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BackMouseExited
        BackB.setVisible(false);
    }//GEN-LAST:event_BackMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel BGPanel;
    private javax.swing.JLabel Back;
    private javax.swing.JLabel BackB;
    private javax.swing.JTextField City;
    private javax.swing.JTextField College;
    private javax.swing.JTextField Department;
    private javax.swing.JTextField Email;
    private javax.swing.JTextField EmploymentType;
    private javax.swing.JLabel FInfoL;
    private javax.swing.JLabel FInfoL1;
    private javax.swing.JTextField FacultyID;
    private javax.swing.JTextField Name;
    private javax.swing.JLabel ViewFacultyBG;
    private javax.swing.JScrollPane ViewFacultyScrollPane;
    private javax.swing.JTable ViewFacultyTable;
    private javax.swing.JLabel ViewStudentL;
    // End of variables declaration//GEN-END:variables
}
