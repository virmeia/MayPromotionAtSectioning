package com.udj.gui;

public class Logout extends javax.swing.JDialog { 
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Logout.class.getName());
    
    // CHANGE: Type can be just java.awt.Frame or Window
    private java.awt.Frame parentFrame; 
    private boolean confirmedYes = false;
    
    // CHANGE: Constructor parameter
    public Logout(java.awt.Frame parent) { 
        super(parent, true); // TRUE means MODAL (Blocks windows behind it)
        this.parentFrame = parent;
        
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        
        // REMOVED: setAlwaysOnTop(true); (Not needed for modal dialogs)
        
        YesC1.setVisible(false);
        NoC1.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BGPanel = new javax.swing.JPanel();
        YesC = new javax.swing.JButton();
        NoC = new javax.swing.JButton();
        NoC1 = new com.udj.gui.components.ButtonBG();
        YesC1 = new com.udj.gui.components.ButtonBG();
        BGLabel = new com.udj.gui.components.ButtonLabelBG();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        BGPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        YesC.setBorderPainted(false);
        YesC.setContentAreaFilled(false);
        YesC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        YesC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                YesCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                YesCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                YesCMouseExited(evt);
            }
        });
        BGPanel.add(YesC, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 135, 60, 20));

        NoC.setBorderPainted(false);
        NoC.setContentAreaFilled(false);
        NoC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        NoC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NoCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                NoCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                NoCMouseExited(evt);
            }
        });
        BGPanel.add(NoC, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 135, 60, 20));

        NoC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/NoC1.png"))); // NOI18N
        NoC1.setBorderPainted(false);
        NoC1.setContentAreaFilled(false);
        BGPanel.add(NoC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 124, 80, 40));

        YesC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/YesC1.png"))); // NOI18N
        YesC1.setBorderPainted(false);
        YesC1.setContentAreaFilled(false);
        BGPanel.add(YesC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(162, 124, 70, 40));

        BGLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LogoutMain.png"))); // NOI18N
        BGPanel.add(BGLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 340, -1));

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

    private void NoCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NoCMouseClicked
        if (parentFrame != null) {
            parentFrame.setEnabled(true); 
        }
        this.dispose();
    }//GEN-LAST:event_NoCMouseClicked

    private void NoCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NoCMouseEntered
        NoC1.setVisible(true);
    }//GEN-LAST:event_NoCMouseEntered

    private void NoCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NoCMouseExited
        NoC1.setVisible(false);
    }//GEN-LAST:event_NoCMouseExited

    private void YesCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_YesCMouseClicked
     
            parentFrame.dispose(); 
        
        this.dispose(); 
        new com.udj.gui.MainScreen().setVisible(true);
    }//GEN-LAST:event_YesCMouseClicked
  
    private void YesCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_YesCMouseEntered
        YesC1.setVisible(true);
    }//GEN-LAST:event_YesCMouseEntered

    private void YesCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_YesCMouseExited
        YesC1.setVisible(false);
    }//GEN-LAST:event_YesCMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGLabel;
    private javax.swing.JPanel BGPanel;
    private javax.swing.JButton NoC;
    private javax.swing.JButton NoC1;
    private javax.swing.JButton YesC;
    private javax.swing.JButton YesC1;
    // End of variables declaration//GEN-END:variables
}
