package com.udj.gui;

import com.udj.logic.GradeManager;
import com.udj.logic.ScheduleManager;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class IrregularScheduleDialog extends javax.swing.JDialog {

    private final String studentID;
    private final String currentBlock;
    
    private final List<String[]> currentScheduleData = new ArrayList<>();

    public IrregularScheduleDialog(java.awt.Frame parent, boolean modal, String studentID, String studentName, String currentBlock) {
        super(parent, modal);
        this.studentID = studentID;
        this.currentBlock = currentBlock;
        
        initComponents();
        this.setLocationRelativeTo(null);
        
        styleComponents();
        
        lblStudentName.setText(studentName);
        lblBlock.setText("Main Block: " + currentBlock);

        loadCurrentSchedule(); 
        loadDeficiencies();
    }

    private void styleComponents() {
        this.getContentPane().setBackground(new Color(0xF4E8FA)); 
        
        styleTable(tblDeficiencies);
        styleTable(tblAvailableSections);
        styleTable(tblCurrentSchedule);
        
        btnClose.setBackground(new Color(0xC8A8D8)); 
        btnClose.setForeground(new Color(0x2E1448));
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);
        
        btnAddSeatIn.setBackground(new Color(0x8F6DA0)); 
        btnAddSeatIn.setForeground(Color.WHITE);
        btnAddSeatIn.setFocusPainted(false);
        btnAddSeatIn.setBorderPainted(false);
    }

    private void styleTable(javax.swing.JTable table) {
        table.getTableHeader().setOpaque(false);
        table.getTableHeader().setBackground(Color.decode("#8f6da0"));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setBackground(Color.white);
        table.setSelectionBackground(Color.decode("#C8A8D8"));
        table.setSelectionForeground(Color.decode("#2E1448"));
        table.setRowHeight(25);
        table.setShowGrid(true);
        table.setGridColor(new Color(140, 104, 160, 50));
    }

    private void loadDeficiencies() {
        DefaultTableModel model = (DefaultTableModel) tblDeficiencies.getModel();
        model.setRowCount(0);
        
        List<String[]> allGrades = GradeManager.getAllGrades(); //
        
        for (String[] g : allGrades) {
            if (g.length >= 7 && g[0].equalsIgnoreCase(studentID)) {
                String code = g[1];
                String status = g[6];
                
                if (status.equalsIgnoreCase("Failed") || 
                    status.equalsIgnoreCase("Dropped") || 
                    status.equalsIgnoreCase("N/A")) {
                    
                    model.addRow(new Object[]{code, "Subject " + code, status});
                }
            }
        }
    }
    
    private void loadCurrentSchedule() {
        DefaultTableModel model = (DefaultTableModel) tblCurrentSchedule.getModel();
        model.setRowCount(0);
        currentScheduleData.clear(); 
        
        List<String[]> allScheds = ScheduleManager.getAllSchedules();
        for (String[] s : allScheds) {
            if (s.length >= 6 && s[1].equalsIgnoreCase(currentBlock)) {
                model.addRow(new Object[]{s[3], s[4], s[5], s[2], s[1] + " (Main)"});
                currentScheduleData.add(s); 
            }
        }
        
        List<String[]> seatIns = com.udj.logic.StudentLoadManager.getStudentLoad(studentID);
        for (String[] s : seatIns) {
            String code = s[1];
            String section = s[2];
            String day = s[3];
            String start = s[4];
            String end = s[5];
            
            model.addRow(new Object[]{day, start, end, code, section + " (Irreg)"});
            
            currentScheduleData.add(new String[]{"IRREG", section, code, day, start, end});
        }
    }

    private void loadAvailableSectionsFor(String deficiencyCode) {
        DefaultTableModel model = (DefaultTableModel) tblAvailableSections.getModel();
        model.setRowCount(0);
        
        List<String[]> allScheds = ScheduleManager.getAllSchedules();
        
        for (String[] s : allScheds) {
            if (s.length >= 6 && s[2].equalsIgnoreCase(deficiencyCode)) {
                
                String targetBlock = s[1];
                
                if (targetBlock.equalsIgnoreCase(currentBlock)) continue; 
                
                String day = s[3];
                String start = s[4];
                String end = s[5];
                
                boolean isConflict = checkConflict(day, start, end);
                String status = isConflict ? "CONFLICT" : "OPEN";
                
                model.addRow(new Object[]{targetBlock, day, start + " - " + end, status});
            }
        }
    }
    
    private boolean checkConflict(String day, String start, String end) {
        for (String[] main : currentScheduleData) {
            String mainDay = main[3];
            
            if (mainDay.equalsIgnoreCase(day)) {
                String mainStart = main[4];
                String mainEnd = main[5];
                
                if (start.compareTo(mainEnd) < 0 && end.compareTo(mainStart) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblStudentName = new javax.swing.JLabel();
        lblBlock = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDeficiencies = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAvailableSections = new javax.swing.JTable();
        btnAddSeatIn = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCurrentSchedule = new javax.swing.JTable();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manage Irregular Schedule");
        setResizable(false);

        // =================================================================
        // LEFT PANEL (Deficiencies & Available Sections)
        // =================================================================
        jPanel1.setBackground(new java.awt.Color(244, 232, 250));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(143, 109, 160)));
        // REDUCED HEIGHT: 500px
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 430)); 

        lblStudentName.setFont(new java.awt.Font("Product Sans", 1, 20)); 
        lblStudentName.setForeground(new java.awt.Color(46, 20, 72));
        lblStudentName.setText("Student Name");

        lblBlock.setFont(new java.awt.Font("Arial", 0, 14)); 
        lblBlock.setForeground(new java.awt.Color(102, 102, 102));
        lblBlock.setText("Main Block: BSCS-2A");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        jLabel3.setForeground(new java.awt.Color(143, 109, 160));
        jLabel3.setText("1. Select Deficiency");

        tblDeficiencies.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Code", "Description", "Status" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        tblDeficiencies.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDeficienciesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDeficiencies);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); 
        jLabel4.setForeground(new java.awt.Color(143, 109, 160));
        jLabel4.setText("2. Available Sections (Click to assign)");

        tblAvailableSections.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Section", "Day", "Time", "Status" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        jScrollPane2.setViewportView(tblAvailableSections);

        btnAddSeatIn.setText("Add Selected Subject");
        btnAddSeatIn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddSeatIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddSeatInActionPerformed(evt);
            }
        });

        // Left Panel Layout - COMPACT HEIGHTS
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAddSeatIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(lblBlock)
                            .addComponent(lblStudentName))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(25, 25, 25))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblStudentName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblBlock)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // Height Reduced: 90px
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // Height Reduced: 110px
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAddSeatIn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        // =================================================================
        // RIGHT PANEL (Current Schedule)
        // =================================================================
        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        // REDUCED HEIGHT: 500px
        jPanel2.setPreferredSize(new java.awt.Dimension(500, 430)); 

        jLabel5.setFont(new java.awt.Font("Product Sans", 1, 16)); 
        jLabel5.setForeground(new java.awt.Color(46, 20, 72));
        jLabel5.setText("Projected Schedule (Preview)");

        tblCurrentSchedule.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Day", "Start", "End", "Subject", "Block" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        jScrollPane3.setViewportView(tblCurrentSchedule);

        btnClose.setText("Close Manager");
        btnClose.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dispose();
            }
        });

        // Right Panel Layout - COMPACT HEIGHTS
        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel5)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)))
                .addGap(25, 25, 25))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                // Height Reduced: 300px (Matches visual weight of left side)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack(); // Compress layout
        setLocationRelativeTo(null); // CENTERING COMMAND (Must be after pack)
    }// </editor-fold>
    
    private void tblDeficienciesMouseClicked(java.awt.event.MouseEvent evt) {                                             
        int row = tblDeficiencies.getSelectedRow();
        if (row != -1) {
            String subjectCode = tblDeficiencies.getValueAt(row, 0).toString();
            loadAvailableSectionsFor(subjectCode);
        }
    }                                            

  private void btnAddSeatInActionPerformed(java.awt.event.ActionEvent evt) {                                             
        int row = tblAvailableSections.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an available section first.");
            return;
        }
        
        String status = tblAvailableSections.getValueAt(row, 3).toString();
        
        if (status.equals("CONFLICT")) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "You cannot add this subject due to a schedule conflict.", 
                "Conflict Detected", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String section = tblAvailableSections.getValueAt(row, 0).toString();
        String day = tblAvailableSections.getValueAt(row, 1).toString();
        String timeStr = tblAvailableSections.getValueAt(row, 2).toString(); 
        
        int defRow = tblDeficiencies.getSelectedRow();
        if (defRow == -1) return; 
        String subjectCode = tblDeficiencies.getValueAt(defRow, 0).toString();

        String[] parts = timeStr.split(" - ");
        String start = parts[0].trim();
        String end = parts[1].trim();

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Enroll " + subjectCode + " in " + section + "?\n" + day + " " + timeStr,
            "Confirm Enrollment", javax.swing.JOptionPane.YES_NO_OPTION);
            
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            boolean success = com.udj.logic.StudentLoadManager.addStudentLoad(studentID, subjectCode, section, day, start, end);
            
            if (success) {
                javax.swing.JOptionPane.showMessageDialog(this, "Subject Added Successfully!");
                loadCurrentSchedule(); 
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error saving data.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }                        

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnAddSeatIn;
    private javax.swing.JButton btnClose;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblBlock;
    private javax.swing.JLabel lblStudentName;
    private javax.swing.JTable tblAvailableSections;
    private javax.swing.JTable tblCurrentSchedule;
    private javax.swing.JTable tblDeficiencies;
    // End of variables declaration                   
}