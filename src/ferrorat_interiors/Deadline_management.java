package ferrorat_interiors;

import ferrorat_interiors.project_support.JDBC;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JFileChooser;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Deadline_management extends javax.swing.JFrame {

    public Deadline_management() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBox1 = new javax.swing.JCheckBox();
        jDayChooser1 = new com.toedter.calendar.JDayChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        back = new javax.swing.JButton();
        check_deadlines = new javax.swing.JButton();
        exportpdf = new javax.swing.JButton();
        print = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        close = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        show = new javax.swing.JButton();
        enddate = new com.toedter.calendar.JDateChooser();
        startdate = new com.toedter.calendar.JDateChooser();

        jCheckBox1.setText("jCheckBox1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DEADLINE MANAGEMENT PAGE");
        setMaximumSize(new java.awt.Dimension(800, 500));
        setMinimumSize(new java.awt.Dimension(800, 500));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel1.setText("DEADLINE MANAGEMENT PAGE");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel3.setText("Project");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel5.setText("FERROART  INTERIORS");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel6.setText("Start Date");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel7.setText("End Date");

        back.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });

        check_deadlines.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        check_deadlines.setText("Check Deadlines");
        check_deadlines.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                check_deadlinesActionPerformed(evt);
            }
        });

        exportpdf.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        exportpdf.setText("Export as pdf");
        exportpdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exportpdfActionPerformed(evt);
            }
        });

        print.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        print.setText("Print");
        print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printActionPerformed(evt);
            }
        });

        cancel.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        cancel.setText("Cancel");
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeActionPerformed(evt);
            }
        });

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(table1);

        show.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        show.setText("Show");
        show.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(197, 197, 197)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(enddate, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(startdate, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 803, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(show)
                        .addGap(43, 43, 43)
                        .addComponent(check_deadlines)
                        .addGap(61, 61, 61)
                        .addComponent(exportpdf)
                        .addGap(48, 48, 48)
                        .addComponent(print)
                        .addGap(44, 44, 44)
                        .addComponent(back)
                        .addGap(41, 41, 41)
                        .addComponent(cancel)))
                .addContainerGap(46, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 596, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(144, 144, 144))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(59, 59, 59)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6))
                    .addComponent(startdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(enddate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(show)
                    .addComponent(check_deadlines)
                    .addComponent(exportpdf)
                    .addComponent(print)
                    .addComponent(back)
                    .addComponent(cancel))
                .addGap(78, 78, 78))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        this.dispose(); 
    }//GEN-LAST:event_cancelActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
             new DashBoard().setVisible(true);
            this.setVisible(false);

    }//GEN-LAST:event_backActionPerformed

    private void showActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showActionPerformed

        java.util.Date startDateValue = startdate.getDate();
        java.util.Date endDateValue = enddate.getDate();

        if (startDateValue != null && endDateValue != null) {
            if (startDateValue.after(endDateValue)) {
                JOptionPane.showMessageDialog(null, "Start Date cannot be after End Date.");
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String STARTDATE = sdf.format(startDateValue);
            String ENDDATE = sdf.format(endDateValue);

            System.out.println("Start Date String: " + STARTDATE);
            System.out.println("End Date String: " + ENDDATE);

            try {
                Connection con = JDBC.get_connection(); // Make sure JDBC.get_connection() works properly

                String sql = "SELECT milestone_name, deadline, assigned_designers, status "
                        + "FROM deadline_management WHERE deadline BETWEEN ? AND ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setDate(1, java.sql.Date.valueOf(STARTDATE));
                pst.setDate(2, java.sql.Date.valueOf(ENDDATE));

                ResultSet rs = pst.executeQuery();
                //DefaultTableModel model = (DefaultTableModel) table1.getModel();
                DefaultTableModel model = new DefaultTableModel(
                        new Object[]{"Milestone Name", "Deadline", "Assigned Designers", "Status"}, 0);
                table1.setModel(model);

                model.setRowCount(0); // Clear table

                while (rs.next()) {
                    String name = rs.getString("milestone_name");
                    Date deadline = rs.getDate("deadline");
                    String designer = rs.getString("assigned_designers");
                    String status = rs.getString("status");

                    model.addRow(new Object[]{name, deadline, designer, status});
                }

                if (model.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(null, "No milestones found between selected dates.");
                }

                rs.close();
                pst.close();
                con.close();

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Please select both Start and End Dates.");
        }


    }//GEN-LAST:event_showActionPerformed

    private void check_deadlinesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_check_deadlinesActionPerformed

        try {
            Connection con = JDBC.get_connection();
            String sql = "SELECT milestone_name, deadline, assigned_designers, status "
                    + "FROM deadline_management WHERE  status = 'Pending'";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) table1.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                String name = rs.getString("milestone_name");
                Date deadline = rs.getDate("deadline");
                String designer = rs.getString("assigned_designers");
                String status = rs.getString("status");

                model.addRow(new Object[]{name, deadline, designer, status});
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No pending milestones found.");
            }

            rs.close();
            pst.close();
            con.close();
             new Material_Planning().setVisible(true);
                  this.setVisible(false);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }//GEN-LAST:event_check_deadlinesActionPerformed

    private void exportpdfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportpdfActionPerformed
 JFileChooser fileChooser = new JFileChooser();
fileChooser.setDialogTitle("Save CSV");
int userSelection = fileChooser.showSaveDialog(this);

if (userSelection == JFileChooser.APPROVE_OPTION) {
    File fileToSave = fileChooser.getSelectedFile();
    String filepath = fileToSave.getAbsolutePath();

    if (!filepath.toLowerCase().endsWith(".csv")) {
        filepath += ".csv";
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath))) {
        // Write column headers
        for (int i = 0; i < table1.getColumnCount(); i++) {
            writer.write(table1.getColumnName(i));
            if (i < table1.getColumnCount() - 1) {
                writer.write(",");
            }
        }
        writer.newLine();

        // Write table data
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
        for (int row = 0; row < table1.getRowCount(); row++) {
            for (int col = 0; col < table1.getColumnCount(); col++) {
                Object value = table1.getValueAt(row, col);
                writer.write(value == null ? "" : value.toString());
                if (col < table1.getColumnCount() - 1) {
                    writer.write(",");
                }
            }
            writer.newLine();
        }

        JOptionPane.showMessageDialog(this, "Data exported to CSV successfully");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error exporting data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}


    }//GEN-LAST:event_exportpdfActionPerformed

    private void printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printActionPerformed
         try {
            table1.print(JTable.PrintMode.NORMAL);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }//GEN-LAST:event_printActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Deadline_management().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton cancel;
    private javax.swing.JButton check_deadlines;
    private javax.swing.JButton close;
    private com.toedter.calendar.JDateChooser enddate;
    private javax.swing.JButton exportpdf;
    private javax.swing.JCheckBox jCheckBox1;
    private com.toedter.calendar.JDayChooser jDayChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton print;
    private javax.swing.JButton show;
    private com.toedter.calendar.JDateChooser startdate;
    private javax.swing.JTable table1;
    // End of variables declaration//GEN-END:variables
}
