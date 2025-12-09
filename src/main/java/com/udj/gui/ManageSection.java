package com.udj.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.table.DefaultTableModel;

public class ManageSection extends javax.swing.JDialog {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageSection.class.getName());
    private String currentBlock;
    private String currentProgram;
    private String currentYear;

    public ManageSection(java.awt.Frame parent, boolean modal, String blockName, String program, String year) {
        super(parent, modal);
        this.currentBlock = blockName;
        this.currentProgram = program;
        this.currentYear = year;

        initComponents();

        SectionName.setText(blockName);

        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        if (currentSem.startsWith("1st")) {
            PromoteBlock.setText("PROCEED TO 2ND SEM"); 
            PromoteBlock.setToolTipText("Move eligible students to 2nd Semester (Same Block).");
        } else {
            PromoteBlock.setText("PROMOTE BLOCK");
            PromoteBlock.setToolTipText("Promote eligible students to the next Year Level.");
        }

        loadStudents();
        
        styleTable();
        styleScrollBar();
        
        StudentsScrollPane.setBorder(null);
        StudentsScrollPane.getViewport().setOpaque(true);
        StudentsScrollPane.getViewport().setBackground(Color.decode("#F4E8FA")); 
        StudentsScrollPane.setBorder(BorderFactory.createEmptyBorder());
        BackB.setVisible(false);
    }
    
    private void loadStudents() {
        DefaultTableModel model = (DefaultTableModel) StudentTable.getModel();
        model.setRowCount(0);

        java.util.List<String[]> students = com.udj.logic.StudentManager.getAllStudents();

        for (String[] s : students) {
            if (s.length > 9) {
                String block = s[9].trim();
                if (block.equalsIgnoreCase(this.currentBlock)) {
                    model.addRow(new Object[]{ s[0], s[1], s[6] });
                }
            }
        }
    }
    
    private void styleTable() {
        StudentTable.getTableHeader().setOpaque(false);
        StudentTable.getTableHeader().setBackground(Color.decode("#8f6da0")); 
        StudentTable.getTableHeader().setForeground(Color.WHITE);
        StudentTable.getTableHeader().setFont(new java.awt.Font("Arial", Font.BOLD, 14));
        Dimension d = StudentTable.getTableHeader().getPreferredSize();
        d.height = 30;
        StudentTable.getTableHeader().setPreferredSize(d); 
        StudentTable.setBackground(Color.decode("#F4E8FA"));
        StudentTable.setForeground(Color.decode("#2E1448"));
        StudentTable.setFont(new java.awt.Font("Arial", Font.BOLD, 13));
        StudentTable.setSelectionBackground(Color.decode("#C8A8D8"));
        StudentTable.setSelectionForeground(Color.decode("#2E1448"));
        StudentTable.setShowGrid(true);
        StudentTable.setGridColor(new Color(140, 104, 160, 25)); 
        StudentTable.setIntercellSpacing(new java.awt.Dimension(5, 1));
        StudentTable.setFillsViewportHeight(true); 
        
        javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
        center.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        StudentTable.setDefaultRenderer(Object.class, center);
    }
    
    private void styleScrollBar() {
        JScrollBar verticalBar = StudentsScrollPane.getVerticalScrollBar();
        verticalBar.setUI(new CustomScrollBarUI());
        verticalBar.setPreferredSize(new Dimension(5, Integer.MAX_VALUE));

        JScrollBar horizontalBar = StudentsScrollPane.getHorizontalScrollBar();
        horizontalBar.setUI(new CustomScrollBarUI());
        horizontalBar.setPreferredSize(new Dimension(Integer.MAX_VALUE, 10));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BGPanel = new javax.swing.JPanel();
        StudentsScrollPane = new javax.swing.JScrollPane();
        StudentTable = new javax.swing.JTable();
        SectionName = new javax.swing.JTextField();
        PromoteBlock = new javax.swing.JLabel();
        DissolveBlock = new javax.swing.JLabel();
        AddStudent = new javax.swing.JLabel();
        TransferStudent = new javax.swing.JLabel();
        RemoveStudent = new javax.swing.JLabel();
        Back = new javax.swing.JLabel();
        BackB = new com.udj.gui.components.ButtonLabelBG();
        ViewStudent = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        StudentsScrollPane.setBackground(new java.awt.Color(238, 221, 242));
        StudentsScrollPane.setBorder(null);
        StudentsScrollPane.setColumnHeaderView(null);

        StudentTable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        StudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "Full Name", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        StudentTable.setGridColor(new java.awt.Color(143, 109, 160));
        StudentTable.setOpaque(false);
        StudentTable.setRowHeight(30);
        StudentTable.setShowGrid(false);
        StudentTable.getTableHeader().setReorderingAllowed(false);
        StudentsScrollPane.setViewportView(StudentTable);
        if (StudentTable.getColumnModel().getColumnCount() > 0) {
            StudentTable.getColumnModel().getColumn(0).setMinWidth(200);
            StudentTable.getColumnModel().getColumn(0).setPreferredWidth(200);
            StudentTable.getColumnModel().getColumn(0).setMaxWidth(200);
            StudentTable.getColumnModel().getColumn(2).setMinWidth(150);
            StudentTable.getColumnModel().getColumn(2).setPreferredWidth(150);
            StudentTable.getColumnModel().getColumn(2).setMaxWidth(150);
        }

        BGPanel.add(StudentsScrollPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(49, 102, 903, 415));

        SectionName.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        SectionName.setForeground(new java.awt.Color(61, 31, 92));
        SectionName.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        SectionName.setAutoscrolls(false);
        SectionName.setBorder(null);
        SectionName.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        SectionName.setFocusable(false);
        SectionName.setOpaque(true);
        BGPanel.add(SectionName, new org.netbeans.lib.awtextra.AbsoluteConstraints(249, 15, 110, 30));
        SectionName.setOpaque(false);

        PromoteBlock.setFont(new java.awt.Font("Product Sans", 1, 12)); // NOI18N
        PromoteBlock.setForeground(new java.awt.Color(46, 20, 72));
        PromoteBlock.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PromoteBlock.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PromoteBlock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PromoteBlockMouseClicked(evt);
            }
        });
        BGPanel.add(PromoteBlock, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 544, 150, 25));

        DissolveBlock.setFont(new java.awt.Font("Product Sans", 1, 12)); // NOI18N
        DissolveBlock.setForeground(new java.awt.Color(242, 216, 255));
        DissolveBlock.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        DissolveBlock.setText("DISSOLVE BLOCK");
        DissolveBlock.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DissolveBlock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DissolveBlockMouseClicked(evt);
            }
        });
        BGPanel.add(DissolveBlock, new org.netbeans.lib.awtextra.AbsoluteConstraints(634, 544, 150, 25));

        AddStudent.setFont(new java.awt.Font("Product Sans", 1, 10)); // NOI18N
        AddStudent.setForeground(new java.awt.Color(46, 20, 72));
        AddStudent.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        AddStudent.setText("ADD STUDENT");
        AddStudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AddStudent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AddStudentMouseClicked(evt);
            }
        });
        BGPanel.add(AddStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 544, 110, 25));

        TransferStudent.setFont(new java.awt.Font("Product Sans", 1, 10)); // NOI18N
        TransferStudent.setForeground(new java.awt.Color(46, 20, 72));
        TransferStudent.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TransferStudent.setText("TRANSFER STUDENT");
        TransferStudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        TransferStudent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransferStudentMouseClicked(evt);
            }
        });
        BGPanel.add(TransferStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(295, 544, 110, 25));

        RemoveStudent.setFont(new java.awt.Font("Product Sans", 1, 10)); // NOI18N
        RemoveStudent.setForeground(new java.awt.Color(242, 216, 255));
        RemoveStudent.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        RemoveStudent.setText("REMOVE STUDENT");
        RemoveStudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RemoveStudent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RemoveStudentMouseClicked(evt);
            }
        });
        BGPanel.add(RemoveStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(54, 544, 100, 25));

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

        ViewStudent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/MSBG.png"))); // NOI18N
        BGPanel.add(ViewStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, -1));

        getContentPane().add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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

    private void RemoveStudentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RemoveStudentMouseClicked
        int row = StudentTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a student to remove.");
            return;
        }

        String id = StudentTable.getValueAt(row, 0).toString();
        String name = StudentTable.getValueAt(row, 1).toString();

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Remove " + name + " from " + currentBlock + "?\nStatus will become 'Irregular'.", 
            "Confirm", javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            com.udj.logic.StudentManager.updateStudentBlock(id, "N/A");
            loadStudents(); 
        }
    }//GEN-LAST:event_RemoveStudentMouseClicked

    private void TransferStudentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransferStudentMouseClicked
        int row = StudentTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a student.");
            return;
        }

        String id = StudentTable.getValueAt(row, 0).toString();

        java.util.List<String[]> blocks = com.udj.logic.BlockManager.getAllBlocks();
        javax.swing.JComboBox<String> targetCB = new javax.swing.JComboBox<>();

        for (String[] b : blocks) {
            if (b[1].equalsIgnoreCase(currentProgram) && 
                b[2].equalsIgnoreCase(currentYear) && 
                !b[0].equalsIgnoreCase(currentBlock)) {
                targetCB.addItem(b[0]);
            }
        }

        if (targetCB.getItemCount() == 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "No other sections available.");
            return;
        }

        int opt = javax.swing.JOptionPane.showConfirmDialog(this, targetCB, "Transfer To:", javax.swing.JOptionPane.OK_CANCEL_OPTION);
        if (opt == javax.swing.JOptionPane.OK_OPTION) {
            String newBlock = targetCB.getSelectedItem().toString();
            com.udj.logic.StudentManager.updateStudentBlock(id, newBlock);
            loadStudents();
            javax.swing.JOptionPane.showMessageDialog(this, "Transferred to " + newBlock);
        }
    }//GEN-LAST:event_TransferStudentMouseClicked

    private void DissolveBlockMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DissolveBlockMouseClicked
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Warning: Dissolving this section will mark ALL students as IRREGULAR.\n" +
            "Are you sure you want to delete " + currentBlock + "?", 
            "Force Dissolve", javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.WARNING_MESSAGE);
            
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            java.util.List<String[]> students = com.udj.logic.StudentManager.getAllStudents();
            for (String[] s : students) {
                if (s.length > 9 && s[9].trim().equalsIgnoreCase(currentBlock)) {
                     com.udj.logic.StudentManager.updateStudentBlock(s[0], "N/A");
                }
            }
            
            if (com.udj.logic.BlockManager.deleteBlock(currentBlock)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Section Dissolved.");
                this.dispose(); 
            }
        }
    }//GEN-LAST:event_DissolveBlockMouseClicked

    private void PromoteBlockMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PromoteBlockMouseClicked
        if (StudentTable.getRowCount() == 0) {
           javax.swing.JOptionPane.showMessageDialog(this, "Block is empty. Nothing to process.");
           return;
        }

        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        boolean isFirstSem = currentSem.startsWith("1st");

        boolean hasCurrentSched = com.udj.logic.ScheduleManager.hasSchedulesForSem(currentSem);

        if (!hasCurrentSched) {
           javax.swing.JOptionPane.showMessageDialog(this, 
               "CANNOT PROCEED WITH PROMOTION.\n\n" +
               "Reason: No schedules found in the system.\n" +
               "Please encode the schedule for [" + currentSem + "] first.", 
               "Promotion Blocked", 
               javax.swing.JOptionPane.ERROR_MESSAGE);
           return; 
        }

        String nextBlock = "";
        String nextYear = "";
        String targetSemester = isFirstSem ? "2nd Semester" : "1st Semester";
        String actionName = "";

        if (isFirstSem) {
           nextBlock = currentBlock;  
           nextYear = currentYear;    
           actionName = "Proceed to 2nd Semester";
        } else {
           if (currentYear.equalsIgnoreCase("First Year")) nextYear = "Second Year";
           else if (currentYear.equalsIgnoreCase("Second Year")) nextYear = "Third Year";
           else if (currentYear.equalsIgnoreCase("Third Year")) nextYear = "Fourth Year";
           else {
               javax.swing.JOptionPane.showMessageDialog(this, "Cannot promote graduating block.");
               return;
           }

           if (currentBlock.contains("1")) nextBlock = currentBlock.replace("1", "2");
           else if (currentBlock.contains("2")) nextBlock = currentBlock.replace("2", "3");
           else if (currentBlock.contains("3")) nextBlock = currentBlock.replace("3", "4");
           else nextBlock = currentBlock;

           actionName = "Promote to Next Year";
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
           actionName + "?\n" +
           "Target: " + nextBlock + " (" + targetSemester + ")\n\n" +
           "All students in this block will be moved.\n", 
           "Confirm Action", javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
           String sectionChar = currentBlock.substring(currentBlock.length() - 1);
           com.udj.logic.BlockManager.addBlock(currentProgram, nextYear, sectionChar, targetSemester);
           String result = com.udj.logic.BlockManager.promoteBlock(currentBlock, nextBlock, nextYear);
           javax.swing.JOptionPane.showMessageDialog(this, result);
           loadStudents(); 
        }
    }//GEN-LAST:event_PromoteBlockMouseClicked

    private void AddStudentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AddStudentMouseClicked
        String inputID = javax.swing.JOptionPane.showInputDialog(this, 
                "Enter Student ID to add to " + currentBlock + ":", 
                "Add Student", 
                javax.swing.JOptionPane.QUESTION_MESSAGE);

        if (inputID == null || inputID.trim().isEmpty()) {
            return;
        }

        java.util.List<String[]> allStudents = com.udj.logic.StudentManager.getAllStudents();
        String[] targetStudent = null;

        for (String[] s : allStudents) {
            if (s[0].equalsIgnoreCase(inputID)) {
                targetStudent = s;
                break;
            }
        }

        if (targetStudent == null) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                    "Student ID not found!", 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        String fullProgramName = targetStudent[2]; 
        String acronym = "UNKNOWN";
        switch (fullProgramName) {
            case "Bachelor of Science in Information Technology" -> acronym = "BSIT";
            case "Bachelor of Science in Computer Science" -> acronym = "BSCS";
            case "Bachelor of Science in Information System" -> acronym = "BSIS";
            case "Bachelor of Science in Environmental Science" -> acronym = "BSES";
            case "Bachelor of Applied Science in Laboratory Technology" -> acronym = "BASLT";
            case "Bachelor of Science in Civil Engineering" -> acronym = "BSCE";
            case "Bachelor of Science in Electrical Engineering" -> acronym = "BSEE";
            case "Bachelor of Science in Electronics Engineering" -> acronym = "BSECE";
            case "Bachelor of Science in Mechanical Engineering" -> acronym = "BSME";
            case "Bachelor of Science in Entrepreneurship Management" -> acronym = "BSEntrep";
            case "Bachelor of Science in Hospitality Management" -> acronym = "BSHM";
        }

        if (!this.currentBlock.startsWith(acronym)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                    "RESTRICTED:\n" +
                    "Student is enrolled in " + acronym + ".\n" +
                    "Cannot add to " + this.currentBlock + " section.", 
                    "Program Mismatch", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return; 
        }
        String studentName = targetStudent[1]; 
        String existingBlock = (targetStudent.length > 9) ? targetStudent[9].trim() : "N/A";

        if (existingBlock.equalsIgnoreCase(this.currentBlock)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                    "Student " + studentName + " is already in " + this.currentBlock + ".");
            return;
        }

        String msg = "Add " + studentName + " (" + acronym + ") to " + this.currentBlock + "?";

        if (!existingBlock.equalsIgnoreCase("N/A") && !existingBlock.isEmpty()) {
            msg += "\n\nWarning: Student is currently in [" + existingBlock + "].\n" +
                   "This will TRANSFER them to [" + this.currentBlock + "].";
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
                msg, 
                "Confirm Add Student", 
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            com.udj.logic.StudentManager.updateStudentBlock(inputID, this.currentBlock);
            loadStudents(); 
            javax.swing.JOptionPane.showMessageDialog(this, "Successfully added!");
        }
    }//GEN-LAST:event_AddStudentMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddStudent;
    private javax.swing.JPanel BGPanel;
    private javax.swing.JLabel Back;
    private javax.swing.JLabel BackB;
    private javax.swing.JLabel DissolveBlock;
    private javax.swing.JLabel PromoteBlock;
    private javax.swing.JLabel RemoveStudent;
    private javax.swing.JTextField SectionName;
    private javax.swing.JTable StudentTable;
    private javax.swing.JScrollPane StudentsScrollPane;
    private javax.swing.JLabel TransferStudent;
    private javax.swing.JLabel ViewStudent;
    // End of variables declaration//GEN-END:variables
}
