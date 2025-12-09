package com.udj.gui;

import com.udj.logic.AdminManager;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ViewAdminProfile extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewAdminProfile.class.getName());
    private String currentAdminID;
    
    public ViewAdminProfile(java.awt.Frame parent, boolean modal, String adminID) {
        super(parent, modal);
        this.currentAdminID = adminID;
        
        initComponents();
        disableEditing(); 
        loadProfileData(); 
    }
   
    public ViewAdminProfile(java.awt.Frame parent, boolean modal) {
        this(parent, modal, "UNKNOWN");
    }
    
    private void loadProfileData() {
        String[] data = AdminManager.getAdmin(currentAdminID);
        
        if (data != null) {
            AdminID.setText(data[0]);
            Name.setText(data[1]);
            Email.setText(data[2]);
            ContactNo.setText(data[3]);
        } else {
            JOptionPane.showMessageDialog(this, "Admin profile not found.");
        }
    }
    
    private void enableEditing() {
        JTextField[] fields = { Name, Email, ContactNo }; // AdminID is skipped (Primary Key)
        for (JTextField f : fields) {
            f.setEditable(true);
            f.setFocusable(true);
            f.setRequestFocusEnabled(true);
            f.setOpaque(true);
            f.setBackground(new Color(0xdebfee));
            f.setBorder(javax.swing.BorderFactory.createLineBorder(Color.GRAY));
            f.setForeground(Color.BLACK);
        }
        SaveProfile.setVisible(true); 
        EditProfile.setVisible(false); 
    }
    
    private void disableEditing() {
        JTextField[] fields = { Name, AdminID, Email, ContactNo };
        for (JTextField f : fields) {
            f.setEditable(false);
            f.setOpaque(false);
            f.setBorder(null);
            f.setFont(new Font("Arial", Font.BOLD, 12));
            f.setForeground(new Color(0x2E1448));
        }
        SaveProfile.setVisible(false); 
        EditProfile.setVisible(true);  
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BGPanel = new javax.swing.JPanel();
        Back = new javax.swing.JLabel();
        Name = new javax.swing.JTextField();
        AdminID = new javax.swing.JTextField();
        Email = new javax.swing.JTextField();
        ContactNo = new javax.swing.JTextField();
        LogOut = new javax.swing.JLabel();
        EditProfile = new javax.swing.JLabel();
        SaveProfile = new javax.swing.JLabel();
        ViewAdminP = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BGPanel.setMaximumSize(new java.awt.Dimension(600, 210));
        BGPanel.setPreferredSize(new java.awt.Dimension(600, 210));
        BGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BackMouseClicked(evt);
            }
        });
        BGPanel.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(572, 8, 20, 20));

        Name.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        Name.setAutoscrolls(false);
        Name.setBorder(null);
        Name.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Name.setFocusable(false);
        BGPanel.add(Name, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 69, 220, 15));
        Name.setOpaque(false);

        AdminID.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        AdminID.setAutoscrolls(false);
        AdminID.setBorder(null);
        AdminID.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        AdminID.setFocusable(false);
        BGPanel.add(AdminID, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, 220, 15));
        Name.setOpaque(false);

        Email.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        Email.setAutoscrolls(false);
        Email.setBorder(null);
        Email.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Email.setFocusable(false);
        BGPanel.add(Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 113, 220, 15));
        Name.setOpaque(false);

        ContactNo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        ContactNo.setAutoscrolls(false);
        ContactNo.setBorder(null);
        ContactNo.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        ContactNo.setFocusable(false);
        BGPanel.add(ContactNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 136, 220, 15));
        Name.setOpaque(false);

        LogOut.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LogOut.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOutMouseClicked(evt);
            }
        });
        BGPanel.add(LogOut, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 177, 75, 17));

        EditProfile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        EditProfile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EditProfileMouseClicked(evt);
            }
        });
        BGPanel.add(EditProfile, new org.netbeans.lib.awtextra.AbsoluteConstraints(415, 177, 70, 17));

        SaveProfile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SaveProfile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveProfileMouseClicked(evt);
            }
        });
        BGPanel.add(SaveProfile, new org.netbeans.lib.awtextra.AbsoluteConstraints(493, 177, 70, 17));

        ViewAdminP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AdminProfile.png"))); // NOI18N
        BGPanel.add(ViewAdminP, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 600, 210));

        getContentPane().add(BGPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BackMouseClicked
        this.dispose();
    }//GEN-LAST:event_BackMouseClicked

    private void EditProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EditProfileMouseClicked
        enableEditing();
    }//GEN-LAST:event_EditProfileMouseClicked

    private void SaveProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveProfileMouseClicked
        String newName = Name.getText().trim();
        String newEmail = Email.getText().trim();
        String newContact = ContactNo.getText().trim();

        if (newName.isEmpty() || newEmail.isEmpty() || newContact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Save changes?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        
        boolean success = AdminManager.updateAdmin(currentAdminID, newName, newEmail, newContact);
        
        if (success) {
            JOptionPane.showMessageDialog(this, "Profile Updated Successfully!");
            disableEditing(); 
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update profile.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_SaveProfileMouseClicked

    private void LogOutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutMouseClicked
        java.awt.Frame parentFrame = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
        Logout logoutDialog = new Logout(parentFrame);
        logoutDialog.setLocationRelativeTo(this); 
        logoutDialog.setVisible(true);
    }//GEN-LAST:event_LogOutMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AdminID;
    private javax.swing.JPanel BGPanel;
    private javax.swing.JLabel Back;
    private javax.swing.JTextField ContactNo;
    private javax.swing.JLabel EditProfile;
    private javax.swing.JTextField Email;
    private javax.swing.JLabel LogOut;
    private javax.swing.JTextField Name;
    private javax.swing.JLabel SaveProfile;
    private javax.swing.JLabel ViewAdminP;
    // End of variables declaration//GEN-END:variables
}
