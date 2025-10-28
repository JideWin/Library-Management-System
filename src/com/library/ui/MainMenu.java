package com.library.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class MainMenu extends javax.swing.JFrame {

 
    private JPanel mainPanel;

    public MainMenu() {
        initComponents();
        setTitle("Library Management System");
        setLocationRelativeTo(null);
        setResizable(false);
        
      
        mainPanel = new GradientPanel(); 
        getContentPane().setBackground(new Color(240, 245, 255));
    }


    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(70, 130, 180),
                getWidth(), getHeight(), new Color(135, 206, 250)
            );
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        manageBooksButton = new javax.swing.JButton();
        manageBorrowersButton = new javax.swing.JButton();
        issueReturnButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Futura Bk BT", 1, 20)); // NOI18N
        jLabel1.setText("LIBRARY MANAGEMENT SYSTEM");

        manageBooksButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        manageBooksButton.setText("Manage Books");
        manageBooksButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageBooksButtonActionPerformed(evt);
            }
        });

        manageBorrowersButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        manageBorrowersButton.setText("Manage Borrowers");
        manageBorrowersButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageBorrowersButtonActionPerformed(evt);
            }
        });

        issueReturnButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        issueReturnButton.setText("Issue / Return Books");
        issueReturnButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                issueReturnButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(manageBorrowersButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(manageBooksButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(issueReturnButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(manageBooksButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(manageBorrowersButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(issueReturnButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void manageBooksButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageBooksButtonActionPerformed
        new ManageBooks().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_manageBooksButtonActionPerformed

    private void manageBorrowersButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageBorrowersButtonActionPerformed
        new ManageBorrowers().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_manageBorrowersButtonActionPerformed

    private void issueReturnButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_issueReturnButtonActionPerformed
        new IssueReturn().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_issueReturnButtonActionPerformed

   public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainMenu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton issueReturnButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton manageBooksButton;
    private javax.swing.JButton manageBorrowersButton;
    // End of variables declaration//GEN-END:variables
}
