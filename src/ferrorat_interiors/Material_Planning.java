
package ferrorat_interiors;

import ferrorat_interiors.project_support.JDBC;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Material_Planning extends javax.swing.JFrame {

    public Material_Planning() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        close = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        show = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        back = new javax.swing.JButton();
        quantityrequired = new javax.swing.JTextField();
        unit = new javax.swing.JComboBox<>();
        project = new javax.swing.JComboBox<>();
        estimatecost = new javax.swing.JTextField();
        materialname = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        material_table = new javax.swing.JTable();
        vendor = new javax.swing.JComboBox<>();
        save = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel1.setText(" MATERIAL PLANNING");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 277, -1));

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeActionPerformed(evt);
            }
        });
        getContentPane().add(close, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 0, 20, 20));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel2.setText("Material Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 109, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel3.setText("Quantity Required");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 164, 199, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setText("Unit");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 221, 62, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setText("Required For Project");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 281, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel6.setText("Vendor");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 341, 95, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel7.setText("Estimate Cost");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 394, 142, -1));

        show.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        show.setText("Show");
        show.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showActionPerformed(evt);
            }
        });
        getContentPane().add(show, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 680, -1, -1));

        clear.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        clear.setText("Clear");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 680, -1, -1));

        back.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 680, -1, -1));
        getContentPane().add(quantityrequired, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 168, 229, -1));

        unit.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        unit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Requirements", "Unit ", "Kg ", "Bag ", "Cubic.Feet", "Sheet", "Square. Feet", "Litre", "Piece ", "Box", "Metre", " Roll", " " }));
        getContentPane().add(unit, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 218, -1, -1));

        project.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        project.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Project", "Kitchen Renovation", "Living Room Interior", "Office Setup" }));
        getContentPane().add(project, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 278, 229, -1));

        estimatecost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                estimatecostActionPerformed(evt);
            }
        });
        getContentPane().add(estimatecost, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 398, 229, -1));

        materialname.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        materialname.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Requirements", "Cement", "Sand", "Plywood Sheet", "Paint (White)", "Granite Slab", "Floor Tiles", "Wall Putty", "LED Strip Lights", "Ceiling Fan", "Glass Panel" }));
        getContentPane().add(materialname, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 106, -1, -1));

        material_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6"
            }
        ));
        jScrollPane2.setViewportView(material_table);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 470, 480, 185));

        vendor.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        vendor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Requirements", "UltraTech Cement", "Nila Building Supplies", "Greenply Industries", "Asian Paints", "StoneMart Granite", "Kajaria Tiles", "Birla WallCare", "Philips Lighting", "Havells", "Saint-Gobain Glass" }));
        getContentPane().add(vendor, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 341, 229, -1));

        save.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        save.setText("Save");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });
        getContentPane().add(save, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 680, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        quantityrequired.setText("");
        estimatecost.setText("");
        materialname.setSelectedIndex(0);
        unit.setSelectedIndex(0);
        project.setSelectedIndex(0);
        vendor.setSelectedIndex(0);

        // Optional: Clear table selection
        material_table.clearSelection();
    }//GEN-LAST:event_clearActionPerformed

    private void estimatecostActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_estimatecostActionPerformed

    }//GEN-LAST:event_estimatecostActionPerformed

    private void showActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showActionPerformed
        try {
            String[] columnNames = {
                "Material Name", "Quantity", "Unit", "Project", "Vendor", "Estimated Cost"
            };

            DefaultTableModel model = new DefaultTableModel(columnNames, 0);
            material_table.setModel(model); // Set table model with headers

            Connection con = JDBC.get_connection();
            String sql = "SELECT material_name, quantity, unit, project, vendor, estimated_cost FROM materials_planning";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String materialName = rs.getString("material_name");
                String quantity = rs.getString("quantity");
                String unit = rs.getString("unit");
                String project = rs.getString("project");
                String vendor = rs.getString("vendor");
                String estimatedCost = rs.getString("estimated_cost");

                model.addRow(new Object[]{
                    materialName, quantity, unit, project, vendor, estimatedCost
                });
            }

            rs.close();
            pst.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }//GEN-LAST:event_showActionPerformed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        String Materialname = (String) materialname.getSelectedItem();
        String Quantity = quantityrequired.getText().trim();
        String Unit = (String) unit.getSelectedItem();
        String Project = (String) project.getSelectedItem();
        String Vendor = (String) vendor.getSelectedItem();
        String Estimatecost = estimatecost.getText().trim();

    if (Materialname == null || Materialname.equals("Select Requirements")) {
        JOptionPane.showMessageDialog(this, "Please select a material.");
        return;
    }
    if (Quantity.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter quantity required.");
        return;
    }
    if (Unit == null || Unit.equals("Select unit")) {
        JOptionPane.showMessageDialog(this, "Please select a unit.");
        return;
    }
    if (Project == null || Project.equals("Select Project")) {
        JOptionPane.showMessageDialog(this, "Please select a project.");
        return;
    }
    if (Vendor == null || Vendor.equals("Select Requirements")) {
        JOptionPane.showMessageDialog(this, "Please select a vendor.");
        return;
    }
    if (Estimatecost.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Estimated cost cannot be empty.");
        return;
    }

    try {
        Connection con = JDBC.get_connection();

        // First check if record exists
        String checkSQL = "SELECT COUNT(*) FROM materials_planning WHERE material_name = ? AND project = ? AND vendor = ?";
        PreparedStatement checkPst = con.prepareStatement(checkSQL);
        checkPst.setString(1, Materialname);
        checkPst.setString(2, Project);
        checkPst.setString(3, Vendor);
        ResultSet rs = checkPst.executeQuery();
        rs.next();
        if (rs.getInt(1) > 0) {
            JOptionPane.showMessageDialog(this, "This material entry already exists for the selected project and vendor.");
            rs.close();
            checkPst.close();
            con.close();
            return;
        }

        // Insert new record
        String sql = "INSERT INTO materials_planning (material_name, quantity, unit, project, vendor, estimated_cost) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, Materialname);
        pst.setString(2, Quantity);
        pst.setString(3, Unit);
        pst.setString(4, Project);
        pst.setString(5, Vendor);
        pst.setString(6, Estimatecost);

        pst.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data saved successfully.");

        // Add row to table
        DefaultTableModel m = (DefaultTableModel) material_table.getModel();
        m.addRow(new Object[]{Materialname, Quantity, Unit, Project, Vendor, Estimatecost});

        pst.close();
        con.close();


    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Quantity and Estimated Cost must be numeric.");
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error saving data: " + e.getMessage());
    }



    }//GEN-LAST:event_saveActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
                 new DashBoard().setVisible(true);
                 this.setVisible(false);       
    }//GEN-LAST:event_backActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Material_Planning().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton clear;
    private javax.swing.JButton close;
    private javax.swing.JTextField estimatecost;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable material_table;
    private javax.swing.JComboBox<String> materialname;
    private javax.swing.JComboBox<String> project;
    private javax.swing.JTextField quantityrequired;
    private javax.swing.JButton save;
    private javax.swing.JButton show;
    private javax.swing.JComboBox<String> unit;
    private javax.swing.JComboBox<String> vendor;
    // End of variables declaration//GEN-END:variables
}
