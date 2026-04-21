package ferrorat_interiors;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Milestones_page extends javax.swing.JFrame {

    public Milestones_page() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        loadmilestone = new javax.swing.JButton();
        selectproject = new javax.swing.JComboBox<>();
        close = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        back = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MILESTONES  PAGE");
        setMaximumSize(new java.awt.Dimension(746, 667));
        setMinimumSize(new java.awt.Dimension(746, 667));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel1.setText("   MILESTONES  PAGE");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 450, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel2.setText("SELECT PROJECT");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 140, 220, -1));

        loadmilestone.setBackground(new java.awt.Color(204, 204, 204));
        loadmilestone.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        loadmilestone.setText("LOAD MILESTONES");
        loadmilestone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loadmilestoneActionPerformed(evt);
            }
        });
        getContentPane().add(loadmilestone, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 530, -1, -1));

        selectproject.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        selectproject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Design", "Kitchen Renovation", "Living Room Interior", "Office Setup" }));
        selectproject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectprojectActionPerformed(evt);
            }
        });
        getContentPane().add(selectproject, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 140, -1, -1));

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeActionPerformed(evt);
            }
        });
        getContentPane().add(close, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 0, 20, 20));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "project_name", "milestone_name", "start_date", "end_date", "status", "comments"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setRowHeight(50);
        jScrollPane2.setViewportView(jTable1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 1150, 240));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/int_design (1).jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1232, 10, 240, 50));

        back.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 530, -1, -1));

        jLabel4.setText("jLabel4");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -40, 1210, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/int_design (1).jpg"))); // NOI18N
        jLabel5.setText("jLabel5");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1210, 620));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void selectprojectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectprojectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_selectprojectActionPerformed

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeActionPerformed
    private javax.swing.JTable ProjectMilestones;


    private void loadmilestoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loadmilestoneActionPerformed

        String selectedProject = (String) selectproject.getSelectedItem();

        if (selectedProject == null || selectedProject.equals("Select Project")) {
            JOptionPane.showMessageDialog(this, "Please select a project.");
            return;
        }
        DefaultTableModel m = (DefaultTableModel) jTable1.getModel();
        m.setRowCount(0);

       
        if (selectedProject.equals("Kitchen Renovation")) {
            m.addRow(new Object[]{"Kitchen Renovation", "Final Inspection", "2025-05-20", "2025-05-21", "Not Started", "Final walkthrough"});
            m.addRow(new Object[]{"Kitchen Renovation", "Initial Design", "2025-05-01", "2025-05-07", "In Progress", "Approved by client"});
            m.addRow(new Object[]{"Kitchen Renovation","Materials Procurement", "2025-05-08", "2025-05-14", "Pending", "Awaiting vendor"});
           
        } else if (selectedProject.equals("Office Setup")) {
            m.addRow(new Object[]{"Office Design", "Initial Design", "2025-04-20", "2025-04-25", "Completed", "Client approved final design"});
            m.addRow(new Object[]{"Office Design", "Vendor Finalization", "2025-04-26", "2025-04-28", "Completed",  "All vendors finalized"});
            m.addRow(new Object[]{"Office Design", "Execution", "2025-04-29", "2025-05-10", "In Progress", "Work started at client site"});
        } else if (selectedProject.equals("Living Room Interior")) {
            m.addRow(new Object[]{"Living Room Interior", "Concept Discussion", "2025-05-01", "2025-05-02", "Completed", "Client shared preferences and inspirations"});
            m.addRow(new Object[]{"Living Room Interior", "Design Finalization", "2025-05-03", "2025-05-06", "Completed", "Final layout and material selected"});
            m.addRow(new Object[]{"Living Room Interior", "Execution Phase 1", "2025-05-07", "2025-05-15", "In Progress", "Painting and furniture placement ongoing"});
       
        }
    }//GEN-LAST:event_loadmilestoneActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        new DashBoard().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_backActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Milestones_page().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton close;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton loadmilestone;
    private javax.swing.JComboBox<String> selectproject;
    // End of variables declaration//GEN-END:variables

   

}
