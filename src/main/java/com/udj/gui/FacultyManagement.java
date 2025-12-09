package com.udj.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JScrollBar;
import javax.swing.border.LineBorder;
import com.udj.logic.FacultyManager;
import javax.swing.table.DefaultTableModel;

public class FacultyManagement extends javax.swing.JPanel {

    private static final String PLACEHOLDER_TEXT = "Search Name or ID";
    private final AdminDB parentFrame;
    
    public FacultyManagement(AdminDB parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        updateAdminInfo();
        styleTable();
        styleScrollBar();
        DashboardC1.setVisible(false);
        StudentC1.setVisible(false);
        FacultyC1.setVisible(true);
        CoursesnCurriC1.setVisible(false);
        SystemC1.setVisible(false);  
        FacultyScrollPane.setBorder(null);
        FacultyScrollPane.getViewport().setOpaque(true);
        FacultyScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        FacultyScrollPane.setBorder(BorderFactory.createEmptyBorder());
        CustomComboBox.applyStyle(DepartmentCB);
        DepartmentCB.setBorder(new LineBorder(new Color(0x8750A6), 1, true));
        loadFacultyData();
        setupActionColumn();    
        Search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadFacultyData(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadFacultyData(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadFacultyData(); }
        });
    }
    
    private void updateAdminInfo() {
        String name = parentFrame.getCurrentAdminName();
        String id = parentFrame.getCurrentAdminID();
        if (AdminName != null) {
            AdminName.setText(name); 
        }
        if (AdminID != null) {
            AdminID.setText(id);     
        }
    }
    
    private void setupActionColumn() {
        FacultyTable.getColumnModel().getColumn(4).setCellRenderer(new StudentActionCellRenderer());
        FacultyTable.getColumnModel().getColumn(4).setCellEditor(new FacultyActionCellEditor(FacultyTable, this));
        FacultyTable.getTableHeader().setReorderingAllowed(false);
        FacultyTable.setRowHeight(30);
    }
    
    private void loadFacultyData() {
        DefaultTableModel model = (DefaultTableModel) FacultyTable.getModel();
        model.setRowCount(0); 
        
        String selectedFilter = (String) DepartmentCB.getSelectedItem();
        String targetDepartment = "";
        if (selectedFilter != null) {
            targetDepartment = switch (selectedFilter) {
                case "General Education" -> "General Education Department";
                case "Computer Studies" -> "Computer Studies Department";
                case "Chemistry" -> "Chemistry Department";
                case "Engineering" -> "Engineering Department";   
                case "Management" -> "Management Department";
                default -> "ALL";
            };
        }
        
        String searchText = Search.getText().trim();
        if (searchText.equals(PLACEHOLDER_TEXT)) {
            searchText = "";
        }
        searchText = searchText.toLowerCase();
        
        java.util.List<String[]> faculty = FacultyManager.getAllFaculty();
        
        for (String[] fac : faculty) {
            String id = fac[0];
            String name = fac[1];
            String facultyDept = fac[2]; 

            boolean matchesDept = "ALL".equals(targetDepartment) || facultyDept.equals(targetDepartment);
            boolean matchesSearch = searchText.isEmpty() || 
                                    id.toLowerCase().contains(searchText) || 
                                    name.toLowerCase().contains(searchText);

            if (matchesDept && matchesSearch) {
                Object[] row = {
                    fac[0],  
                    fac[1],  
                    fac[2],  
                    fac[3],  
                    "⋮"     
                };
                model.addRow(row);
            }
        }   
    }
    
    public void refreshTable() {
        loadFacultyData();
        FacultyTable.revalidate();
        FacultyTable.repaint();
    }
    
    private void styleScrollBar() {
        JScrollBar verticalBar = FacultyScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = FacultyScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
    
    private void styleTable() {
        FacultyTable.getTableHeader().setOpaque(false);
        FacultyTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        FacultyTable.getTableHeader().setForeground(Color.WHITE);
        FacultyTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        FacultyTable.setBackground(Color.decode("#F4E8FA"));
        FacultyTable.setForeground(Color.decode("#2E1448"));
        FacultyTable.setFont(new java.awt.Font("Arial", Font.PLAIN, 12));
        FacultyTable.setSelectionBackground(Color.decode("#C8A8D8"));
        FacultyTable.setSelectionForeground(Color.decode("#2E1448"));
        FacultyTable.setShowGrid(true);
        FacultyTable.setGridColor(new Color(140, 104, 160, 25)); 
        FacultyTable.setIntercellSpacing(new java.awt.Dimension(4, 1));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        AddFacultytC = new javax.swing.JLabel();
        FacultyScrollPane = new javax.swing.JScrollPane();
        FacultyTable = new javax.swing.JTable();
        Search = new javax.swing.JTextField();
        CoursesnCurriC = new javax.swing.JButton();
        SystemC = new javax.swing.JButton();
        DashboardC = new javax.swing.JButton();
        StudentC = new javax.swing.JButton();
        DashboardC1 = new com.udj.gui.components.ButtonBG();
        StudentC1 = new com.udj.gui.components.ButtonBG();
        FacultyC1 = new com.udj.gui.components.ButtonBG();
        CoursesnCurriC1 = new com.udj.gui.components.ButtonBG();
        SystemC1 = new com.udj.gui.components.ButtonBG();
        AdminName = new javax.swing.JLabel();
        AdminID = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        DepartmentCB = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        FacultyBG = new com.udj.gui.components.ButtonLabelBG();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        AddFacultytC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AddFacultytC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AddFacultytCMouseClicked(evt);
            }
        });
        add(AddFacultytC, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 170, 70, 22));

        FacultyTable.setAutoCreateRowSorter(true);
        FacultyTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Faculty ID", "Name", "Department", "Employment Type", "Actions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        FacultyScrollPane.setViewportView(FacultyTable);
        if (FacultyTable.getColumnModel().getColumnCount() > 0) {
            FacultyTable.getColumnModel().getColumn(0).setMinWidth(100);
            FacultyTable.getColumnModel().getColumn(0).setPreferredWidth(100);
            FacultyTable.getColumnModel().getColumn(0).setMaxWidth(100);
            FacultyTable.getColumnModel().getColumn(1).setResizable(false);
            FacultyTable.getColumnModel().getColumn(2).setResizable(false);
            FacultyTable.getColumnModel().getColumn(3).setMinWidth(120);
            FacultyTable.getColumnModel().getColumn(3).setPreferredWidth(120);
            FacultyTable.getColumnModel().getColumn(3).setMaxWidth(120);
            FacultyTable.getColumnModel().getColumn(4).setMinWidth(120);
            FacultyTable.getColumnModel().getColumn(4).setPreferredWidth(120);
            FacultyTable.getColumnModel().getColumn(4).setMaxWidth(120);
        }

        add(FacultyScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(272, 216, 696, 344));

        Search.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        Search.setForeground(new java.awt.Color(102, 102, 102));
        Search.setText("Search Name or ID");
        Search.setBorder(null);
        Search.setCaretColor(new java.awt.Color(51, 0, 51));
        Search.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        Search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SearchFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SearchFocusLost(evt);
            }
        });
        Search.addActionListener(this::SearchActionPerformed);
        add(Search, new org.netbeans.lib.awtextra.AbsoluteConstraints(793, 103, 130, 17));

        CoursesnCurriC.setBorderPainted(false);
        CoursesnCurriC.setContentAreaFilled(false);
        CoursesnCurriC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CoursesnCurriC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CoursesnCurriCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                CoursesnCurriCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                CoursesnCurriCMouseExited(evt);
            }
        });
        add(CoursesnCurriC, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, 160, 35));

        SystemC.setBorderPainted(false);
        SystemC.setContentAreaFilled(false);
        SystemC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SystemC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SystemCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SystemCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                SystemCMouseExited(evt);
            }
        });
        add(SystemC, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 470, 160, 35));

        DashboardC.setBorderPainted(false);
        DashboardC.setContentAreaFilled(false);
        DashboardC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DashboardC.setFocusPainted(false);
        DashboardC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DashboardCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DashboardCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DashboardCMouseExited(evt);
            }
        });
        add(DashboardC, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 160, 35));

        StudentC.setBorderPainted(false);
        StudentC.setContentAreaFilled(false);
        StudentC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        StudentC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                StudentCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                StudentCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                StudentCMouseExited(evt);
            }
        });
        add(StudentC, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 160, 35));

        DashboardC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/DashboardAdminC1.png"))); // NOI18N
        DashboardC1.setBorderPainted(false);
        DashboardC1.setContentAreaFilled(false);
        add(DashboardC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(69, 229, 162, 37));

        StudentC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/StudentAdminC1.png"))); // NOI18N
        StudentC1.setBorderPainted(false);
        StudentC1.setContentAreaFilled(false);
        add(StudentC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(66, 290, 162, 37));

        FacultyC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/FacultyAdminC1.png"))); // NOI18N
        FacultyC1.setBorderPainted(false);
        FacultyC1.setContentAreaFilled(false);
        add(FacultyC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(68, 351, 160, 40));

        CoursesnCurriC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/CourseAdminC1.png"))); // NOI18N
        CoursesnCurriC1.setBorderPainted(false);
        CoursesnCurriC1.setContentAreaFilled(false);
        add(CoursesnCurriC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(68, 409, 160, 40));

        SystemC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SystemAdminC1.png"))); // NOI18N
        SystemC1.setBorderPainted(false);
        SystemC1.setContentAreaFilled(false);
        add(SystemC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 472, 160, 38));

        AdminName.setFont(new java.awt.Font("Product Sans", 1, 10)); // NOI18N
        AdminName.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        add(AdminName, new org.netbeans.lib.awtextra.AbsoluteConstraints(755, 13, 200, 30));

        AdminID.setFont(new java.awt.Font("Arial", 0, 8)); // NOI18N
        AdminID.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        AdminID.setToolTipText("");
        add(AdminID, new org.netbeans.lib.awtextra.AbsoluteConstraints(815, 13, 140, 50));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel1.setText("by Departments:");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 165, -1, -1));

        DepartmentCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "General Education", "Computer Studies", "Chemistry", "Engineering", "Management" }));
        DepartmentCB.addActionListener(this::DepartmentCBActionPerformed);
        add(DepartmentCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, 145, 20));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Filter");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, -1, -1));

        FacultyBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/FMBG.png"))); // NOI18N
        add(FacultyBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
    }// </editor-fold>//GEN-END:initComponents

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
        loadFacultyData();  
    }//GEN-LAST:event_SearchActionPerformed

    private void CoursesnCurriCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CoursesnCurriCMouseClicked
        parentFrame.showPanel("COURSES_AND_CURRICULUM");
    }//GEN-LAST:event_CoursesnCurriCMouseClicked

    private void CoursesnCurriCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CoursesnCurriCMouseEntered
        CoursesnCurriC1.setVisible(true);
        CoursesnCurriC1.repaint();
    }//GEN-LAST:event_CoursesnCurriCMouseEntered

    private void CoursesnCurriCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CoursesnCurriCMouseExited
        CoursesnCurriC1.setVisible(false);
    }//GEN-LAST:event_CoursesnCurriCMouseExited

    private void SystemCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SystemCMouseClicked
        parentFrame.showPanel("SYSTEM_AND_ACCOUNT");
    }//GEN-LAST:event_SystemCMouseClicked

    private void SystemCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SystemCMouseEntered
        SystemC1.setVisible(true);
        SystemC1.repaint();
    }//GEN-LAST:event_SystemCMouseEntered

    private void SystemCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SystemCMouseExited
        SystemC1.setVisible(false);
    }//GEN-LAST:event_SystemCMouseExited

    private void DashboardCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseClicked
        parentFrame.showDashboard();
    }//GEN-LAST:event_DashboardCMouseClicked

    private void DashboardCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseEntered
        DashboardC1.setVisible(true);
        DashboardC1.repaint();
    }//GEN-LAST:event_DashboardCMouseEntered

    private void DashboardCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseExited
        DashboardC1.setVisible(false);
    }//GEN-LAST:event_DashboardCMouseExited

    private void StudentCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StudentCMouseClicked
        parentFrame.showPanel("STUDENT_MANAGEMENT");
    }//GEN-LAST:event_StudentCMouseClicked

    private void StudentCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StudentCMouseEntered
        StudentC1.setVisible(true);
        StudentC1.repaint();
    }//GEN-LAST:event_StudentCMouseEntered

    private void StudentCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StudentCMouseExited
         StudentC1.setVisible(false);
    }//GEN-LAST:event_StudentCMouseExited

    private void AddFacultytCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AddFacultytCMouseClicked
        java.awt.EventQueue.invokeLater(() -> {
            AddFaculty dialog = new AddFaculty(parentFrame, true, this);
            dialog.setLocationRelativeTo(parentFrame);
            dialog.setVisible(true);
        });
    }//GEN-LAST:event_AddFacultytCMouseClicked

    private void DepartmentCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DepartmentCBActionPerformed
        refreshTable();
    }//GEN-LAST:event_DepartmentCBActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddFacultytC;
    private javax.swing.JLabel AdminID;
    private javax.swing.JLabel AdminName;
    private javax.swing.JButton CoursesnCurriC;
    private javax.swing.JButton CoursesnCurriC1;
    private javax.swing.JButton DashboardC;
    private javax.swing.JButton DashboardC1;
    private javax.swing.JComboBox<String> DepartmentCB;
    private javax.swing.JLabel FacultyBG;
    private javax.swing.JButton FacultyC1;
    private javax.swing.JScrollPane FacultyScrollPane;
    private javax.swing.JTable FacultyTable;
    private javax.swing.JTextField Search;
    private javax.swing.JButton StudentC;
    private javax.swing.JButton StudentC1;
    private javax.swing.JButton SystemC;
    private javax.swing.JButton SystemC1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
