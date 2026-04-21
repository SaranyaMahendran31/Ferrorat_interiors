
package ferrorat_interiors;

public class DashBoard extends javax.swing.JFrame {

    public DashBoard() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton5 = new javax.swing.JButton();
        title = new javax.swing.JLabel();
        close3 = new javax.swing.JButton();
        designproposal = new javax.swing.JButton();
        projecttracking = new javax.swing.JButton();
        materialplanning = new javax.swing.JButton();
        taskmanagement = new javax.swing.JButton();
        deadlinemanagement = new javax.swing.JButton();
        milestonespage = new javax.swing.JButton();
        dailyprogress = new javax.swing.JButton();
        staffmanagement = new javax.swing.JButton();
        vendormanagement = new javax.swing.JButton();
        billinginvoicing = new javax.swing.JButton();
        reportspage = new javax.swing.JButton();
        back = new javax.swing.JButton();
        logout = new javax.swing.JButton();
        clientinformation = new javax.swing.JButton();

        jButton5.setText("jButton5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        title.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        title.setText("Welcome To   Ferroart Interiors!");

        close3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                close3ActionPerformed(evt);
            }
        });

        designproposal.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        designproposal.setText("Design Proposal");
        designproposal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                designproposalActionPerformed(evt);
            }
        });

        projecttracking.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        projecttracking.setText("Project Tracking");
        projecttracking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                projecttrackingActionPerformed(evt);
            }
        });

        materialplanning.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        materialplanning.setText("MaterialPlanning");
        materialplanning.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                materialplanningActionPerformed(evt);
            }
        });

        taskmanagement.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        taskmanagement.setText("TaskManagement");
        taskmanagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                taskmanagementActionPerformed(evt);
            }
        });

        deadlinemanagement.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        deadlinemanagement.setText("DeadlineManagement");
        deadlinemanagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deadlinemanagementActionPerformed(evt);
            }
        });

        milestonespage.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        milestonespage.setText("MilestonesPage");
        milestonespage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                milestonespageActionPerformed(evt);
            }
        });

        dailyprogress.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        dailyprogress.setText("DailyProgress");
        dailyprogress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dailyprogressActionPerformed(evt);
            }
        });

        staffmanagement.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        staffmanagement.setText("StaffManagement");
        staffmanagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staffmanagementActionPerformed(evt);
            }
        });

        vendormanagement.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        vendormanagement.setText("VendorManagement");
        vendormanagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vendormanagementActionPerformed(evt);
            }
        });

        billinginvoicing.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        billinginvoicing.setText("BillingInvoicing");
        billinginvoicing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                billinginvoicingActionPerformed(evt);
            }
        });

        reportspage.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        reportspage.setText("ReportsPage");
        reportspage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportspageActionPerformed(evt);
            }
        });

        back.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });

        logout.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        logout.setText("Logout");
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });

        clientinformation.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        clientinformation.setText("Client Information");
        clientinformation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientinformationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(title, javax.swing.GroupLayout.PREFERRED_SIZE, 422, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(188, 188, 188)
                .addComponent(close3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(billinginvoicing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(taskmanagement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dailyprogress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(designproposal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(clientinformation))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(deadlinemanagement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(projecttracking, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(staffmanagement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(57, 57, 57))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reportspage, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(vendormanagement, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(milestonespage, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(materialplanning, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(close3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(title)
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(designproposal)
                    .addComponent(projecttracking)
                    .addComponent(materialplanning))
                .addGap(56, 56, 56)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(milestonespage)
                    .addComponent(deadlinemanagement)
                    .addComponent(taskmanagement))
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dailyprogress)
                    .addComponent(staffmanagement)
                    .addComponent(vendormanagement))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(logout)
                    .addComponent(billinginvoicing)
                    .addComponent(reportspage))
                .addGap(68, 68, 68)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(back)
                    .addComponent(clientinformation))
                .addGap(38, 38, 38))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void close3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_close3ActionPerformed
    
          this.setVisible(false);
    }//GEN-LAST:event_close3ActionPerformed

    private void designproposalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_designproposalActionPerformed
       new Design_proposal().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_designproposalActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
       new Home().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_backActionPerformed

    private void taskmanagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_taskmanagementActionPerformed
        new Task_Management().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_taskmanagementActionPerformed

    private void dailyprogressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dailyprogressActionPerformed
        new Daily_progress().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_dailyprogressActionPerformed

    private void billinginvoicingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_billinginvoicingActionPerformed
        new Billing_Invoicing().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_billinginvoicingActionPerformed

    private void projecttrackingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_projecttrackingActionPerformed
        new Project_Tracking().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_projecttrackingActionPerformed

    private void deadlinemanagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deadlinemanagementActionPerformed
        new Deadline_management().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_deadlinemanagementActionPerformed

    private void staffmanagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staffmanagementActionPerformed
        new Staff_management().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_staffmanagementActionPerformed

    private void reportspageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportspageActionPerformed
         new Reports_generation().setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_reportspageActionPerformed

    private void materialplanningActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_materialplanningActionPerformed
         new Material_Planning().setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_materialplanningActionPerformed

    private void milestonespageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_milestonespageActionPerformed
     new Milestones_page().setVisible(true);
     this.setVisible(false);
    }//GEN-LAST:event_milestonespageActionPerformed

    private void vendormanagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vendormanagementActionPerformed
         new vendor_management().setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_vendormanagementActionPerformed

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
      new Login().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_logoutActionPerformed

    private void clientinformationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientinformationActionPerformed
      new Client_information().setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_clientinformationActionPerformed

 
    public static void main(String args[]) {
 
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashBoard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton billinginvoicing;
    private javax.swing.JButton clientinformation;
    private javax.swing.JButton close3;
    private javax.swing.JButton dailyprogress;
    private javax.swing.JButton deadlinemanagement;
    private javax.swing.JButton designproposal;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton logout;
    private javax.swing.JButton materialplanning;
    private javax.swing.JButton milestonespage;
    private javax.swing.JButton projecttracking;
    private javax.swing.JButton reportspage;
    private javax.swing.JButton staffmanagement;
    private javax.swing.JButton taskmanagement;
    private javax.swing.JLabel title;
    private javax.swing.JButton vendormanagement;
    // End of variables declaration//GEN-END:variables
}
