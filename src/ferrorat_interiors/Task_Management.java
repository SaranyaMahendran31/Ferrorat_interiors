package ferrorat_interiors;

import ferrorat_interiors.project_support.JDBC;
import javax.swing.JOptionPane;
import java.sql.*;
import java.text.SimpleDateFormat;

public class Task_Management extends javax.swing.JFrame {

    private Object status;

    public Task_Management() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dateChooserPanel1 = new com.toedter.calendar.demo.DateChooserPanel();
        dateChooserPanel2 = new com.toedter.calendar.demo.DateChooserPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        taskname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        assignedstaff = new javax.swing.JComboBox<>();
        Status = new javax.swing.JComboBox<>();
        save = new javax.swing.JButton();
        update = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        close = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        startdate = new com.toedter.calendar.JDateChooser();
        enddate = new com.toedter.calendar.JDateChooser();
        back = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TASK MANAGEMENT");
        setMaximumSize(new java.awt.Dimension(500, 500));
        setMinimumSize(new java.awt.Dimension(500, 500));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel1.setText("    TASK MANAGEMENT");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, -1, -1));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 151, 113, -1));

        taskname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tasknameActionPerformed(evt);
            }
        });
        getContentPane().add(taskname, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 120, 150, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setText("ASSIGNED STAFF");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 180, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setText("START DATE");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 240, 140, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setText("END DATE");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 310, 108, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setText("STATUS");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 390, 81, -1));

        assignedstaff.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        assignedstaff.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Anitha", "Divya", "Meena" }));
        assignedstaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignedstaffActionPerformed(evt);
            }
        });
        getContentPane().add(assignedstaff, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 180, 150, 25));

        Status.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        Status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Progress", "Pending", "Completed" }));
        Status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StatusActionPerformed(evt);
            }
        });
        getContentPane().add(Status, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 380, -1, -1));

        save.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        save.setText("SAVE");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });
        getContentPane().add(save, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 470, -1, -1));

        update.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        update.setText("UPDATE");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        getContentPane().add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 470, -1, -1));

        delete.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        delete.setText("DELETE");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        getContentPane().add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 470, -1, -1));

        clear.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 470, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel7.setText("TASK NAME");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 120, 150, -1));

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeActionPerformed(evt);
            }
        });
        getContentPane().add(close, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 10, 20, 20));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/tasks (1).jpg"))); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-100, 0, 80, 10));
        getContentPane().add(startdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 250, 150, -1));
        getContentPane().add(enddate, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 310, 150, -1));

        back.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 470, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/tasks (1).jpg"))); // NOI18N
        jLabel9.setText("jLabel9");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 560));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void assignedstaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignedstaffActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_assignedstaffActionPerformed

    private void StatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StatusActionPerformed

    private void tasknameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tasknameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tasknameActionPerformed

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        String TASKNAME = taskname.getText().trim();
        String ASSIGNEDSTAFF = (String) assignedstaff.getSelectedItem();
        java.util.Date utilStartDate = startdate.getDate();
        java.util.Date utilEndDate = enddate.getDate();

        String STATUS = (String) Status.getSelectedItem();

if (TASKNAME.isEmpty() || ASSIGNEDSTAFF == null || utilStartDate == null || utilEndDate == null || STATUS == null) {
    JOptionPane.showMessageDialog(this, "Please fill all fields", "Input Error", JOptionPane.ERROR_MESSAGE);
    return;
}

// Convert dates to String
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
String STARTDATE = sdf.format(utilStartDate);
String ENDDATE = sdf.format(utilEndDate);

// Validate: end date should not be before start date
if (utilEndDate.before(utilStartDate)) {
    JOptionPane.showMessageDialog(this, "End date cannot be before start date", "Date Error", JOptionPane.ERROR_MESSAGE);
    return;
}

try {
    Connection con = JDBC.get_connection();
    String sql = "{call Tasks_insert(?, ?, ?, ?, ?)}";
    PreparedStatement pst = con.prepareStatement(sql);
    pst.setString(1, TASKNAME);
    pst.setString(2, ASSIGNEDSTAFF);
    pst.setString(3, STARTDATE);
    pst.setString(4, ENDDATE);
    pst.setString(5, STATUS);

    int result = pst.executeUpdate();

    if (result > 0) {
        JOptionPane.showMessageDialog(this, "Saved to database!");
       
    } else {
        JOptionPane.showMessageDialog(this, "Save failed!", "Error", JOptionPane.ERROR_MESSAGE);
    }
} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}

    }//GEN-LAST:event_saveActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
        String TASKNAME = taskname.getText();
        String ASSIGNEDSTAFF = (String) assignedstaff.getSelectedItem();
        java.util.Date utilStartDate = startdate.getDate();
        java.util.Date utilEndDate = enddate.getDate();

        String STATUS = (String) Status.getSelectedItem();

      if (TASKNAME.isEmpty() || ASSIGNEDSTAFF == null || utilStartDate == null || utilEndDate == null || STATUS == null) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else {  SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String STARTDATE = sdf.format(utilStartDate);
    String ENDDATE = sdf.format(utilEndDate);

   
    if (utilEndDate.before(utilStartDate)) {
        JOptionPane.showMessageDialog(this, "End date cannot be before Start date", "Date Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

            try {
                Connection con = JDBC.get_connection();
                String sql = "{call Tasks_update(?, ?, ?, ?, ?)}";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, TASKNAME);
                pst.setString(2, ASSIGNEDSTAFF);
                pst.setString(3, STARTDATE);
                pst.setString(4, ENDDATE);
                pst.setString(5, STATUS);
                int result = pst.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Record updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Update failed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_updateActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
     String TASKNAME = taskname.getText().trim();

if (TASKNAME.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please fill all fields", "Input Error", JOptionPane.ERROR_MESSAGE);
} else {
    try {
        Connection con = JDBC.get_connection();
        String sql = "{call Tasks_delete(?)}";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, TASKNAME);

        int result = pst.executeUpdate();
        if (result > 0) {
            JOptionPane.showMessageDialog(this, "Record deleted successfully!");
        taskname.setText("");
        startdate.setDate(null);   
        enddate.setDate(null); 
        assignedstaff.setSelectedIndex(0);
        Status.setSelectedIndex(0);
        } else {
            JOptionPane.showMessageDialog(this, "Delete failed! Task not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}



    }//GEN-LAST:event_deleteActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        taskname.setText("");
        startdate.setDate(null);   
        enddate.setDate(null); 
        assignedstaff.setSelectedIndex(0);
        Status.setSelectedIndex(0);
    }//GEN-LAST:event_clearActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
         new DashBoard().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_backActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Task_Management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Task_Management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Task_Management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Task_Management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Task_Management().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Status;
    private javax.swing.JComboBox<String> assignedstaff;
    private javax.swing.JButton back;
    private javax.swing.JButton clear;
    private javax.swing.JButton close;
    private com.toedter.calendar.demo.DateChooserPanel dateChooserPanel1;
    private com.toedter.calendar.demo.DateChooserPanel dateChooserPanel2;
    private javax.swing.JButton delete;
    private com.toedter.calendar.JDateChooser enddate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JButton save;
    private com.toedter.calendar.JDateChooser startdate;
    private javax.swing.JTextField taskname;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables

}
