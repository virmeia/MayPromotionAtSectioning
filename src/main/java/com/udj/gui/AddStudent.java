package com.udj.gui;

import com.udj.logic.StudentManager;

public class AddStudent extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddStudent.class.getName());
    private StudentManagement parentPanel;
    
   public AddStudent(java.awt.Frame parent, boolean modal, StudentManagement studentPanel) {
        super(parent, modal);
        this.parentPanel = studentPanel;
        initComponents();
        CustomComboBox.applyStyle(Program); CustomComboBox.applyStyle(Department); CustomComboBox.applyStyle(College); CustomComboBox.applyStyle(YearLevel); CustomComboBox.applyStyle(Status);
        CustomComboBox.applyScrollbar(Program);
        StudentID.setEditable(false); 
        BackB.setVisible(false);
    }
    
    public AddStudent(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BGPanel = new com.udj.gui.components.Background();
        Back = new javax.swing.JLabel();
        BackB = new com.udj.gui.components.ButtonLabelBG();
        ClearC = new javax.swing.JLabel();
        SaveC = new javax.swing.JLabel();
        NameFormat = new javax.swing.JLabel();
        Name = new javax.swing.JTextField();
        StudentID = new javax.swing.JTextField();
        Program = new javax.swing.JComboBox<>();
        Department = new javax.swing.JComboBox<>();
        College = new javax.swing.JComboBox<>();
        YearLevel = new javax.swing.JComboBox<>();
        Status = new javax.swing.JComboBox<>();
        Email = new javax.swing.JTextField();
        City = new javax.swing.JTextField();
        NewStudentLabel = new javax.swing.JLabel();
        AddStudent = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        BGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        BGPanel.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, 20, 20));

        BackB.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BackIconSmall.png"))); // NOI18N
        BGPanel.add(BackB, new org.netbeans.lib.awtextra.AbsoluteConstraints(509, 12, -1, -1));

        ClearC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ClearC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ClearCMouseClicked(evt);
            }
        });
        BGPanel.add(ClearC, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 357, 85, 25));

        SaveC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SaveC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveCMouseClicked(evt);
            }
        });
        BGPanel.add(SaveC, new org.netbeans.lib.awtextra.AbsoluteConstraints(428, 357, 85, 25));

        NameFormat.setFont(new java.awt.Font("Arial", 0, 8)); // NOI18N
        NameFormat.setText("Format: SURNAME, Given Name Middle Name");
        BGPanel.add(NameFormat, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 250, -1));

        Name.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        Name.setAutoscrolls(false);
        Name.setBorder(null);
        Name.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        BGPanel.add(Name, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 82, 300, 20));
        Name.setOpaque(false);

        StudentID.setEditable(false);
        StudentID.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        StudentID.setForeground(new java.awt.Color(102, 102, 102));
        StudentID.setAutoscrolls(false);
        StudentID.setBorder(null);
        StudentID.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        StudentID.setRequestFocusEnabled(false);
        BGPanel.add(StudentID, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, 300, 20));
        StudentID.setOpaque(false);

        Program.setBackground(new java.awt.Color(242, 216, 255));
        Program.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Select Program -", "Bachelor of Science in Information Technology", "Bachelor of Science in Computer Science", "Bachelor of Science in Information System", "Bachelor of Science in Environmental Science", "Bachelor of Applied Science in Laboratory Technology", "Bachelor of Science in Civil Engineering", "Bachelor of Science in Electrical Engineering", "Bachelor of Science in Electronics Engineering", "Bachelor of Science in Mechanical Engineering", "Bachelor of Science in Entrepreneurship Management", "Bachelor of Science in Hospitality Management" }));
        Program.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProgramActionPerformed(evt);
            }
        });
        BGPanel.add(Program, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 138, 313, 18));

        Department.setBackground(new java.awt.Color(242, 216, 255));
        Department.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Select Department -", "Computer Studies Department", "Chemistry Department", "Engineering Department", "Management Department" }));
        BGPanel.add(Department, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 165, 313, 18));

        College.setBackground(new java.awt.Color(242, 216, 255));
        College.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Select College -", "College of Science", "College of Engineering", "College of Liberal Arts" }));
        BGPanel.add(College, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 193, 313, 18));

        YearLevel.setBackground(new java.awt.Color(242, 216, 255));
        YearLevel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Select Year Level -", "First Year", "Second Year", "Third Year", "Fourth Year" }));
        YearLevel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                YearLevelActionPerformed(evt);
            }
        });
        BGPanel.add(YearLevel, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 220, 313, 18));

        Status.setBackground(new java.awt.Color(242, 216, 255));
        Status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Select Status -", "Regular", "Irregular" }));
        BGPanel.add(Status, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 247, 313, 18));

        Email.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        Email.setAutoscrolls(false);
        Email.setBorder(null);
        Email.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        BGPanel.add(Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 274, 300, 20));
        Email.setOpaque(false);

        City.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        City.setAutoscrolls(false);
        City.setBorder(null);
        City.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        BGPanel.add(City, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 301, 300, 20));
        City.setOpaque(false);

        NewStudentLabel.setFont(new java.awt.Font("Product Sans", 1, 18)); // NOI18N
        NewStudentLabel.setForeground(new java.awt.Color(255, 255, 255));
        NewStudentLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NewStudentLabel.setText("NEW STUDENT");
        BGPanel.add(NewStudentLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 540, 40));

        AddStudent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AddStudentBG.png"))); // NOI18N
        BGPanel.add(AddStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 540, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BGPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BGPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SaveCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveCMouseClicked
      String id = StudentID.getText().trim();
        if (id.isEmpty()) {
            StudentID.setText(id);
        }
        
        String name = Name.getText().trim();
        String email = Email.getText().trim();
        String city = City.getText().trim();
        String program = Program.getSelectedItem().toString();
        String department = Department.getSelectedItem().toString();
        String college = College.getSelectedItem().toString();
        String rawYear = YearLevel.getSelectedItem().toString();
        String status = Status.getSelectedItem().toString();
        
        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        String programCode = com.udj.logic.StudentManager.getProgramCode(program);
        String block = com.udj.logic.BlockManager.getOrGenerateAvailableBlock(programCode, rawYear, currentSem);

        if (block.equals("FULL")) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Enrollment Closed for " + programCode + " " + rawYear + ".\n" +
                "Sections A, B, and C are all full!", 
                "Enrollment Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return; 
        }
        
        if (name.isEmpty() || email.isEmpty() || city.isEmpty() ||
            program.equals("- Select Program -") || department.equals("- Select Department -") ||
            college.equals("- Select College -") || rawYear.equals("- Select Year Level -") ||
            status.equals("- Select Status -"))
        {
            javax.swing.JOptionPane.showMessageDialog(this,"Please complete all fields before saving.","Incomplete Information", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (id.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,"Error generating student ID.","ID Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (StudentManager.studentIDExists(id)) {
            javax.swing.JOptionPane.showMessageDialog(this,"Error: Generated ID already exists. Try again.","Duplicate Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        AddSaveConfirm dialog = new AddSaveConfirm((java.awt.Frame)null, true);
        dialog.setVisible(true);
        if (!dialog.isConfirmed()) return;

        boolean success = StudentManager.saveStudent(id, name, program, department,
                                      college, rawYear, status, email, city, block);
        
        if (success) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Student saved successfully!\nID: " + id + "\nAssigned Block: " + block,
                "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
            if (parentPanel != null) {
                parentPanel.refreshTable();
            }            
            
            Name.setText("");
            Email.setText("");
            City.setText("");
            Program.setSelectedIndex(0);
            Department.setSelectedIndex(0);
            College.setSelectedIndex(0);
            YearLevel.setSelectedIndex(0);
            Status.setSelectedIndex(0);            
            this.dispose();
        }
        else {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Failed to save student information.",
                "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_SaveCMouseClicked
   
    private void ClearCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ClearCMouseClicked
        Name.setText("");
        Email.setText("");
        City.setText("");
        Program.setSelectedIndex(0);
        Department.setSelectedIndex(0);
        College.setSelectedIndex(0);
        YearLevel.setSelectedIndex(0);
        Status.setSelectedIndex(0);
    }//GEN-LAST:event_ClearCMouseClicked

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

    private void YearLevelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_YearLevelActionPerformed
        String selectedYear = (String) YearLevel.getSelectedItem();

        if (selectedYear != null && !selectedYear.equals("- Select Year Level -")) {

            String newID = com.udj.logic.StudentManager.generateStudentID(selectedYear);

            StudentID.setText(newID);
        } else {
            StudentID.setText("");
        }
    }//GEN-LAST:event_YearLevelActionPerformed

    private void ProgramActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProgramActionPerformed
        String selectedProgram = (String) Program.getSelectedItem();
        String[] info = com.udj.logic.StudentManager.getDeptAndCollegeInfo(selectedProgram);
        Department.setSelectedItem(info[0]);
        College.setSelectedItem(info[1]);
    }//GEN-LAST:event_ProgramActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddStudent;
    private javax.swing.JPanel BGPanel;
    private javax.swing.JLabel Back;
    private javax.swing.JLabel BackB;
    private javax.swing.JTextField City;
    private javax.swing.JLabel ClearC;
    private javax.swing.JComboBox<String> College;
    private javax.swing.JComboBox<String> Department;
    private javax.swing.JTextField Email;
    private javax.swing.JTextField Name;
    private javax.swing.JLabel NameFormat;
    private javax.swing.JLabel NewStudentLabel;
    private javax.swing.JComboBox<String> Program;
    private javax.swing.JLabel SaveC;
    private javax.swing.JComboBox<String> Status;
    private javax.swing.JTextField StudentID;
    private javax.swing.JComboBox<String> YearLevel;
    // End of variables declaration//GEN-END:variables
}
