package com.udj.gui;

import com.udj.logic.StudentManager;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class StudentManagement extends javax.swing.JPanel {
    
    private static final String PLACEHOLDER_TEXT = "Search Name or ID";
    private final AdminDB parentFrame;

    public StudentManagement(AdminDB parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        
        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        CurrentSem.setText(currentSem); 
        setComponentZOrder(CurrentSem, 0);
        updateAdminInfo();
        
        styleTable();
        styleScrollBar();
        styleTabbedPane();
        
        DashboardC1.setVisible(false);
        StudentC1.setVisible(true);
        FacultyC1.setVisible(false);
        CoursesnCurriC1.setVisible(false);
        SystemC1.setVisible(false);       
        
        CustomComboBox.applyStyle(CollegeCB);
        CustomComboBox.applyStyle(YearLevelCB);
        CustomComboBox.applyStyle(StatusCB);
        CollegeCB.setBorder(new LineBorder(new Color(0x8750A6), 1, true)); 
        YearLevelCB.setBorder(new LineBorder(new Color(0x8750A6), 1, true)); 
        StatusCB.setBorder(new LineBorder(new Color(0x8750A6), 1, true)); 
        
        Search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadStudentData(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadStudentData(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadStudentData(); }
        });
        
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshTable();
            }
        });
        
        refreshTable();
    }
    
    public void refreshTable() {
        int selectedIndex = MainTabbedPane.getSelectedIndex();
        
        if (selectedIndex == 0) {
            StatusCB.setEnabled(true);
            loadStudentData();
        } else {
            StatusCB.setEnabled(false); 
            StatusCB.setSelectedItem("ALL");
            loadSectionData();
        }
        
        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        if (CurrentSem != null) CurrentSem.setText(currentSem);
        
        StudentTable.revalidate();
        StudentTable.repaint();
        SectionTable.revalidate();
        SectionTable.repaint();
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
    
    private void loadStudentData() {
        DefaultTableModel model = (DefaultTableModel) StudentTable.getModel();
        model.setRowCount(0); 
        
        String collegeFilter = (String) CollegeCB.getSelectedItem();
        String yearFilter = (String) YearLevelCB.getSelectedItem();
        String statusFilter = (String) StatusCB.getSelectedItem();
        
        String searchText = Search.getText().trim();
        if (searchText.equals(PLACEHOLDER_TEXT)) searchText = "";
        searchText = searchText.toLowerCase();
        
        List<String[]> students = StudentManager.getAllStudents();
        
        for (String[] student : students) {       
            String id = student[0];
            String name = student[1];
            String studentCollege = student[4];
            String studentYear = student[5];
            String studentStatus = student[6];

            boolean matchesCollege = isCollegeMatch(collegeFilter, studentCollege);
            boolean matchesYear = isYearMatch(yearFilter, studentYear);
            boolean matchesStatus = statusFilter == null || statusFilter.equals("ALL") || studentStatus.equalsIgnoreCase(statusFilter);
            
            boolean matchesSearch = searchText.isEmpty() || 
                                    id.toLowerCase().contains(searchText) || 
                                    name.toLowerCase().contains(searchText);

            if (matchesCollege && matchesYear && matchesStatus && matchesSearch) {
                model.addRow(new Object[]{
                    student[0], student[1], student[2], student[5], student[3], student[6], "⋮"
                });
            }
        }   
    }
    
    private void loadSectionData() {
        DefaultTableModel model = (DefaultTableModel) SectionTable.getModel();
        model.setRowCount(0); 
        
        String currentSystemSem = com.udj.logic.SystemConfigManager.getSemester();
        
        String collegeFilter = (String) CollegeCB.getSelectedItem();
        String yearFilter = (String) YearLevelCB.getSelectedItem();
        
        List<String[]> blocks = com.udj.logic.BlockManager.getAllBlocks();
        
        for (String[] blockData : blocks) {
            if (blockData.length < 4) continue; 

            String blockName = blockData[0];
            String program = blockData[1];
            String year = blockData[2];
            String semester = blockData[3]; 
            
            if (!semester.equalsIgnoreCase(currentSystemSem)) continue; 
            
            boolean matchesCollege = isProgramUnderCollege(collegeFilter, program);
            
            boolean matchesYear = isYearNumberMatch(yearFilter, year);
            
            if (matchesCollege && matchesYear) {
                int currentCount = getStudentCountInBlock(blockName);
                int maxCapacity = 30; 
                String capacityDisplay = currentCount + " / " + maxCapacity;
                String status = (currentCount >= maxCapacity) ? "FULL" : "OPEN";
                
                model.addRow(new Object[]{
                    blockName, 
                    program, 
                    year, 
                    capacityDisplay, 
                    status, 
                    "Manage"
                });
            }
        }
    }
    
    private int getStudentCountInBlock(String blockName) {
        int count = 0;
        List<String[]> students = StudentManager.getAllStudents();
        for (String[] s : students) {
            if (s.length > 9 && s[9].trim().equalsIgnoreCase(blockName)) {
                count++;
            }
        }
        return count;
    }
    
    private boolean isCollegeMatch(String filter, String data) {
        if (filter == null || filter.equals("ALL")) return true;

        String deptOrCollege = data.trim();
        if (filter.equals("COS")) {
            return deptOrCollege.contains("Computer Studies") || 
                   deptOrCollege.contains("Chemistry") || 
                   deptOrCollege.contains("College of Science");
        }
        if (filter.equals("COE")) {
            return deptOrCollege.contains("Engineering") || 
                   deptOrCollege.contains("College of Engineering");
        }
        if (filter.equals("CLA")) {
            return deptOrCollege.contains("Management") || 
                   deptOrCollege.contains("College of Liberal Arts");
        }
        return deptOrCollege.equalsIgnoreCase(filter);
    }

    private boolean isProgramUnderCollege(String collegeCode, String programCode) {
        if (collegeCode == null || collegeCode.equals("ALL")) return true;
        
        if (collegeCode.equals("COS")) {
            return programCode.startsWith("BSCS") || programCode.startsWith("BSIT") || programCode.startsWith("BSIS") || programCode.startsWith("BSES") || programCode.startsWith("BASLT");
        }
        if (collegeCode.equals("COE")) {
            return programCode.startsWith("BSECE") || programCode.startsWith("BSEE") || programCode.startsWith("BSCE") || programCode.startsWith("BSME");
        }
        if (collegeCode.equals("CLA")) {
            return programCode.startsWith("BSHM") || programCode.startsWith("BSEntrep");
        }
        return false;
    }
    
    private boolean isYearMatch(String filter, String data) {
        if (filter == null || filter.equals("ALL")) return true;
        return data.equalsIgnoreCase(filter);
    }
    
    private boolean isYearNumberMatch(String filterText, String dataNumber) {
        if (filterText == null || filterText.equals("ALL")) return true;
        
        String numericFilter = switch (filterText) {
            case "First Year" -> "1";
            case "Second Year" -> "2";
            case "Third Year" -> "3";
            case "Fourth Year" -> "4";
            default -> "0";
        };
        
        return dataNumber.equals(numericFilter) || dataNumber.equalsIgnoreCase(filterText);
    }
     
    private void styleScrollBar() {
        JScrollBar verticalBar = StudentScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = StudentScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
    
    private void styleTable() {
        StudentTable.getTableHeader().setOpaque(false);
        StudentTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        StudentTable.getTableHeader().setForeground(Color.WHITE);
        StudentTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        StudentTable.setBackground(Color.decode("#F4E8FA"));
        StudentTable.setForeground(Color.decode("#2E1448"));
        StudentTable.setFont(new java.awt.Font("Arial", Font.PLAIN, 12));
        StudentTable.setSelectionBackground(Color.decode("#C8A8D8"));
        StudentTable.setSelectionForeground(Color.decode("#2E1448"));
        StudentTable.setShowGrid(true);
        StudentTable.setGridColor(new Color(140, 104, 160, 25)); 
        StudentTable.setIntercellSpacing(new java.awt.Dimension(4, 1));
        StudentTable.getColumnModel().getColumn(6).setCellRenderer(new StudentActionCellRenderer());
        StudentTable.getColumnModel().getColumn(6).setCellEditor(new StudentActionCellEditor(StudentTable, this));
        StudentTable.setRowHeight(30);
        StudentTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        SectionTable.getTableHeader().setOpaque(false);
        SectionTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        SectionTable.getTableHeader().setForeground(Color.WHITE);
        SectionTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 12));
        SectionTable.setBackground(Color.decode("#F4E8FA"));
        SectionTable.setForeground(Color.decode("#2E1448"));
        SectionTable.setFont(new java.awt.Font("Arial", Font.PLAIN, 12));
        SectionTable.setSelectionBackground(Color.decode("#C8A8D8"));
        SectionTable.setSelectionForeground(Color.decode("#2E1448"));
        SectionTable.setShowGrid(true);
        SectionTable.setGridColor(new Color(140, 104, 160, 25)); 
        SectionTable.setIntercellSpacing(new java.awt.Dimension(4, 1));
        SectionTable.getColumnModel().getColumn(5).setCellRenderer(new SectionActionCellRenderer());
        SectionTable.getColumnModel().getColumn(5).setCellEditor(new SectionActionCellEditor(SectionTable,(javax.swing.JFrame) javax.swing.SwingUtilities.getWindowAncestor(this),this)); 
        SectionTable.setRowHeight(30);
    }
    
    private void styleTabbedPane() {
        MainTabbedPane.setUI(new CustomTabUI());
        MainTabbedPane.setForeground(Color.decode("#2E1448")); 
        MainTabbedPane.setFont(new Font("Arial", Font.BOLD, 13));
        StudentScrollPane.setBorder(null);
        StudentScrollPane.getViewport().setOpaque(true);
        StudentScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        StudentScrollPane.setBorder(BorderFactory.createEmptyBorder());
        SectionScrollPane.setBorder(null);
        SectionScrollPane.getViewport().setOpaque(true);
        SectionScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        SectionScrollPane.setBorder(BorderFactory.createEmptyBorder());
    }
      
    class CustomTabUI extends javax.swing.plaf.basic.BasicTabbedPaneUI {
        private final Color selectedColor = Color.decode("#c8a8d8"); 
        private final Color unselectedColor = Color.decode("#F4E8FA"); 
        private final Color selectedTextColor = Color.decode("#2E1448");
        private final Color unselectedTextColor = Color.decode("#8f6da0");

        @Override
        protected void installDefaults() {
            super.installDefaults();
            contentBorderInsets = new java.awt.Insets(0, 0, 0, 0);
            tabAreaInsets = new java.awt.Insets(0, 0, 0, 0);
        }
        @Override
        protected void paintTabBackground(java.awt.Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
            
            if (isSelected) {
                g2.setColor(selectedColor);
                tabPane.setForegroundAt(tabIndex, selectedTextColor);
            } else {
                g2.setColor(unselectedColor);
                tabPane.setForegroundAt(tabIndex, unselectedTextColor);
            }
            g2.fillRect(x, y, w, h);
        }
        @Override
        protected void paintContentBorder(java.awt.Graphics g, int tabPlacement, int selectedIndex) {
        }
        @Override
        protected void paintFocusIndicator(java.awt.Graphics g, int tabPlacement, java.awt.Rectangle[] rects, int tabIndex, java.awt.Rectangle iconRect, java.awt.Rectangle textRect, boolean isSelected) {
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainTabbedPane = new javax.swing.JTabbedPane();
        StudentScrollPane = new javax.swing.JScrollPane();
        StudentTable = new javax.swing.JTable();
        SectionScrollPane = new javax.swing.JScrollPane();
        SectionTable = new javax.swing.JTable();
        CollegeCB = new javax.swing.JComboBox<>();
        YearLevelCB = new javax.swing.JComboBox<>();
        StatusCB = new javax.swing.JComboBox<>();
        Search = new javax.swing.JTextField();
        AutoPromoteBlocksC = new javax.swing.JLabel();
        AddStudentC = new javax.swing.JLabel();
        CoursesnCurriC = new javax.swing.JButton();
        SystemC = new javax.swing.JButton();
        DashboardC = new javax.swing.JButton();
        FacultyC = new javax.swing.JButton();
        DashboardC1 = new com.udj.gui.components.ButtonBG();
        StudentC1 = new com.udj.gui.components.ButtonBG();
        FacultyC1 = new com.udj.gui.components.ButtonBG();
        CoursesnCurriC1 = new com.udj.gui.components.ButtonBG();
        SystemC1 = new com.udj.gui.components.ButtonBG();
        AdminName = new javax.swing.JLabel();
        AdminID = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        CurrentSem = new javax.swing.JLabel();
        StudentMBG = new com.udj.gui.components.ButtonLabelBG();

        setOpaque(false);
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        MainTabbedPane.setBackground(new java.awt.Color(244, 232, 250));
        MainTabbedPane.setTabLayoutPolicy(javax.swing.JTabbedPane.SCROLL_TAB_LAYOUT);
        MainTabbedPane.setFont(new java.awt.Font("Product Sans", 1, 12)); // NOI18N
        MainTabbedPane.setOpaque(true);
        MainTabbedPane.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MainTabbedPaneMouseClicked(evt);
            }
        });

        StudentScrollPane.setBackground(new java.awt.Color(238, 221, 242));
        StudentScrollPane.setBorder(null);
        StudentScrollPane.setColumnHeaderView(null);

        StudentTable.setAutoCreateRowSorter(true);
        StudentTable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        StudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Program", "Year Level", "Department", "Status", "Actions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        StudentTable.setGridColor(new java.awt.Color(143, 109, 160));
        StudentTable.setOpaque(false);
        StudentTable.setShowGrid(false);
        StudentTable.getTableHeader().setResizingAllowed(false);
        StudentTable.getTableHeader().setReorderingAllowed(false);
        StudentScrollPane.setViewportView(StudentTable);
        if (StudentTable.getColumnModel().getColumnCount() > 0) {
            StudentTable.getColumnModel().getColumn(0).setResizable(false);
            StudentTable.getColumnModel().getColumn(0).setPreferredWidth(95);
            StudentTable.getColumnModel().getColumn(1).setResizable(false);
            StudentTable.getColumnModel().getColumn(1).setPreferredWidth(200);
            StudentTable.getColumnModel().getColumn(2).setResizable(false);
            StudentTable.getColumnModel().getColumn(2).setPreferredWidth(300);
            StudentTable.getColumnModel().getColumn(3).setResizable(false);
            StudentTable.getColumnModel().getColumn(3).setPreferredWidth(100);
            StudentTable.getColumnModel().getColumn(4).setResizable(false);
            StudentTable.getColumnModel().getColumn(4).setPreferredWidth(200);
            StudentTable.getColumnModel().getColumn(5).setResizable(false);
            StudentTable.getColumnModel().getColumn(5).setPreferredWidth(90);
            StudentTable.getColumnModel().getColumn(6).setResizable(false);
            StudentTable.getColumnModel().getColumn(6).setPreferredWidth(90);
        }

        MainTabbedPane.addTab("  Student List  ", StudentScrollPane);

        SectionScrollPane.setBackground(new java.awt.Color(238, 221, 242));
        SectionScrollPane.setBorder(null);
        SectionScrollPane.setColumnHeaderView(null);

        SectionTable.setAutoCreateRowSorter(true);
        SectionTable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        SectionTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Section", "Program", "Year Level", "Capacity", "Status", "Action"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        SectionTable.setGridColor(new java.awt.Color(143, 109, 160));
        SectionTable.setOpaque(false);
        SectionTable.setShowGrid(false);
        SectionTable.getTableHeader().setResizingAllowed(false);
        SectionTable.getTableHeader().setReorderingAllowed(false);
        SectionScrollPane.setViewportView(SectionTable);
        if (SectionTable.getColumnModel().getColumnCount() > 0) {
            SectionTable.getColumnModel().getColumn(0).setResizable(false);
            SectionTable.getColumnModel().getColumn(0).setPreferredWidth(100);
            SectionTable.getColumnModel().getColumn(1).setResizable(false);
            SectionTable.getColumnModel().getColumn(1).setPreferredWidth(100);
            SectionTable.getColumnModel().getColumn(2).setResizable(false);
            SectionTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            SectionTable.getColumnModel().getColumn(3).setResizable(false);
            SectionTable.getColumnModel().getColumn(3).setPreferredWidth(70);
            SectionTable.getColumnModel().getColumn(4).setResizable(false);
            SectionTable.getColumnModel().getColumn(4).setPreferredWidth(70);
            SectionTable.getColumnModel().getColumn(5).setResizable(false);
            SectionTable.getColumnModel().getColumn(5).setPreferredWidth(70);
        }

        MainTabbedPane.addTab("  Section Management  ", SectionScrollPane);

        add(MainTabbedPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(272, 216, 697, 344));

        CollegeCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "COS", "COE", "CLA" }));
        CollegeCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CollegeCBActionPerformed(evt);
            }
        });
        add(CollegeCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, 66, 20));

        YearLevelCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "First Year", "Second Year", "Third Year", "Fourth Year" }));
        YearLevelCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                YearLevelCBActionPerformed(evt);
            }
        });
        add(YearLevelCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 110, 20));

        StatusCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALL", "Regular", "Irregular" }));
        StatusCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StatusCBActionPerformed(evt);
            }
        });
        add(StatusCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(454, 180, 90, 20));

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
        add(Search, new org.netbeans.lib.awtextra.AbsoluteConstraints(793, 103, 130, 17));
        Search.setOpaque(false);

        AutoPromoteBlocksC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AutoPromoteBlocksC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AutoPromoteBlocksCMouseClicked(evt);
            }
        });
        add(AutoPromoteBlocksC, new org.netbeans.lib.awtextra.AbsoluteConstraints(775, 170, 85, 22));

        AddStudentC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AddStudentC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AddStudentCMouseClicked(evt);
            }
        });
        add(AddStudentC, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 170, 70, 22));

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

        FacultyC.setBorderPainted(false);
        FacultyC.setContentAreaFilled(false);
        FacultyC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        FacultyC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FacultyCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                FacultyCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                FacultyCMouseExited(evt);
            }
        });
        add(FacultyC, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 350, 160, 35));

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
        jLabel1.setText("by College:");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 165, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Filter");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel3.setText("by Year Level:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 165, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel4.setText("by Status:");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(455, 165, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel5.setText("Current Sem:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 165, -1, -1));

        CurrentSem.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        add(CurrentSem, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 170, 220, 40));

        StudentMBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SMBG.png"))); // NOI18N
        add(StudentMBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 600));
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
        loadStudentData();
    }//GEN-LAST:event_SearchActionPerformed

    private void CollegeCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CollegeCBActionPerformed
        refreshTable();
    }//GEN-LAST:event_CollegeCBActionPerformed

    private void AddStudentCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AddStudentCMouseClicked
        java.awt.EventQueue.invokeLater(() -> {
            AddStudent dialog = new AddStudent(parentFrame, true, this);
            dialog.setLocationRelativeTo(parentFrame);
            dialog.setVisible(true);
        });
    }//GEN-LAST:event_AddStudentCMouseClicked

    private void DashboardCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseClicked
        parentFrame.showDashboard();
        refreshTable();
    }//GEN-LAST:event_DashboardCMouseClicked

    private void DashboardCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseEntered
        DashboardC1.setVisible(true);
        DashboardC1.repaint();
    }//GEN-LAST:event_DashboardCMouseEntered

    private void DashboardCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DashboardCMouseExited
        DashboardC1.setVisible(false);
    }//GEN-LAST:event_DashboardCMouseExited

    private void FacultyCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FacultyCMouseClicked
        parentFrame.showPanel("FACULTY_MANAGEMENT");
        refreshTable();
    }//GEN-LAST:event_FacultyCMouseClicked

    private void FacultyCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FacultyCMouseEntered
        FacultyC1.setVisible(true);
        FacultyC1.repaint();
    }//GEN-LAST:event_FacultyCMouseEntered

    private void FacultyCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FacultyCMouseExited
        FacultyC1.setVisible(false);
    }//GEN-LAST:event_FacultyCMouseExited

    private void CoursesnCurriCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CoursesnCurriCMouseClicked
        parentFrame.showPanel("COURSES_AND_CURRICULUM");
        refreshTable();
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
        refreshTable();
    }//GEN-LAST:event_SystemCMouseClicked

    private void SystemCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SystemCMouseEntered
        SystemC1.setVisible(true);
        SystemC1.repaint();
    }//GEN-LAST:event_SystemCMouseEntered

    private void SystemCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SystemCMouseExited
        SystemC1.setVisible(false);
    }//GEN-LAST:event_SystemCMouseExited

    private void MainTabbedPaneMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MainTabbedPaneMouseClicked
        refreshTable();
    }//GEN-LAST:event_MainTabbedPaneMouseClicked

    private void YearLevelCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_YearLevelCBActionPerformed
        refreshTable();
    }//GEN-LAST:event_YearLevelCBActionPerformed

    private void StatusCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatusCBActionPerformed
        refreshTable();
    }//GEN-LAST:event_StatusCBActionPerformed

    private void AutoPromoteBlocksCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AutoPromoteBlocksCMouseClicked
        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        boolean isFirstSem = currentSem.startsWith("1st");
        String targetSem = isFirstSem ? "2nd Semester" : "1st Semester";
        boolean hasCurrentSched = com.udj.logic.ScheduleManager.hasSchedulesForSem(currentSem);

        if (!hasCurrentSched) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "CANNOT PROCEED WITH BATCH PROMOTION.\n\n" +
                "Reason: No schedules found in the system.\n" +
                "Please encode the schedule for [" + currentSem + "] first.", 
                "Batch Promotion Blocked", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return; 
        }

        String actionType = isFirstSem ? "PROCEED TO 2ND SEMESTER" : "PROMOTE TO NEXT YEAR LEVEL";

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
            "SYSTEM CHECK PASSED. Ready to Promote.\n\n" +
            "Current: " + currentSem + "\n" +
            "Target:  " + targetSem + "\n" +
            "Action:  " + actionType + "\n\n" +
            "All active students will be moved automatically.\n",
            "Confirm Batch Promotion", javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.WARNING_MESSAGE);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            String result = com.udj.logic.BlockManager.promoteAllBlocks();   
            javax.swing.JOptionPane.showMessageDialog(this, result);
            refreshTable(); 
        }
    }//GEN-LAST:event_AutoPromoteBlocksCMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddStudentC;
    private javax.swing.JLabel AdminID;
    private javax.swing.JLabel AdminName;
    private javax.swing.JLabel AutoPromoteBlocksC;
    private javax.swing.JComboBox<String> CollegeCB;
    private javax.swing.JButton CoursesnCurriC;
    private javax.swing.JButton CoursesnCurriC1;
    private javax.swing.JLabel CurrentSem;
    private javax.swing.JButton DashboardC;
    private javax.swing.JButton DashboardC1;
    private javax.swing.JButton FacultyC;
    private javax.swing.JButton FacultyC1;
    private javax.swing.JTabbedPane MainTabbedPane;
    private javax.swing.JTextField Search;
    private javax.swing.JScrollPane SectionScrollPane;
    private javax.swing.JTable SectionTable;
    private javax.swing.JComboBox<String> StatusCB;
    private javax.swing.JButton StudentC1;
    private javax.swing.JLabel StudentMBG;
    private javax.swing.JScrollPane StudentScrollPane;
    private javax.swing.JTable StudentTable;
    private javax.swing.JButton SystemC;
    private javax.swing.JButton SystemC1;
    private javax.swing.JComboBox<String> YearLevelCB;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    // End of variables declaration//GEN-END:variables
}
