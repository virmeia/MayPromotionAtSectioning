package com.udj.gui;

public class FAddSaveConfirm extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FAddSaveConfirm.class.getName());
    private boolean confirmed = false;
    
    public FAddSaveConfirm(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);
    }

    public boolean isConfirmed() {
        return confirmed;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Yes = new javax.swing.JButton();
        No = new javax.swing.JButton();
        AddSaveBG = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Yes.setBorder(null);
        Yes.setBorderPainted(false);
        Yes.setContentAreaFilled(false);
        Yes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Yes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                YesMouseClicked(evt);
            }
        });
        getContentPane().add(Yes, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, 45, 15));

        No.setBorder(null);
        No.setBorderPainted(false);
        No.setContentAreaFilled(false);
        No.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        No.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NoMouseClicked(evt);
            }
        });
        getContentPane().add(No, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, 46, 15));

        AddSaveBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/FAddandSave.png"))); // NOI18N
        getContentPane().add(AddSaveBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 255, 150));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void YesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_YesMouseClicked
        confirmed = true;  // user confirmed
        setVisible(false);
    }//GEN-LAST:event_YesMouseClicked

    private void NoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NoMouseClicked
        confirmed = false;  // user confirmed
        setVisible(false);
    }//GEN-LAST:event_NoMouseClicked
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddSaveBG;
    private javax.swing.JButton No;
    private javax.swing.JButton Yes;
    // End of variables declaration//GEN-END:variables
}
