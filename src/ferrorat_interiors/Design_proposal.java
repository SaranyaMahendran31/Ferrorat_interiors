package ferrorat_interiors;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import ferrorat_interiors.project_support.JDBC;
import java.awt.Image;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Design_proposal extends javax.swing.JFrame {

  

    public Design_proposal() {
        initComponents();
          loadTableData();
          dpmtable.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int selectedRow = dpmtable.getSelectedRow();

            if (selectedRow >= 0) {
                String title = dpmtable.getValueAt(selectedRow, 0).toString();
                String desc = dpmtable.getValueAt(selectedRow, 1).toString();
                String clientName = dpmtable.getValueAt(selectedRow, 2).toString();
                String designType = dpmtable.getValueAt(selectedRow, 3).toString();
                String budget = dpmtable.getValueAt(selectedRow, 4).toString();
                String dateStr = dpmtable.getValueAt(selectedRow, 5).toString();
                String statusStr = dpmtable.getValueAt(selectedRow, 6).toString();
                String fileName = dpmtable.getValueAt(selectedRow, 7).toString();

                // Set to form fields
                proposaltitle.setText(title);
                description.setText(desc);
                client.setText(clientName);
                selectdesign.setSelectedItem(designType);
                estimatebudget.setText(budget);
                status.setSelectedItem(statusStr);
                Imageshow1.setText(fileName);

                try {
                    java.util.Date date = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
                    proposaldate.setDate(date);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        add = new javax.swing.JButton();
        update = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        pdf = new javax.swing.JButton();
        proposaltitle = new javax.swing.JTextField();
        selectdesign = new javax.swing.JComboBox<>();
        estimatebudget = new javax.swing.JTextField();
        status = new javax.swing.JComboBox<>();
        close = new javax.swing.JButton();
        client = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        dpmtable = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        description = new javax.swing.JTextArea();
        proposaldate = new com.toedter.calendar.JDateChooser();
        Imageshow1 = new javax.swing.JLabel();
        back = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel1.setText("DESIGN PROPOSAL MANAGEMENT");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 439, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel2.setText("Proposal Title");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel3.setText("Description");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 127, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setText("Client");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, 90, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setText("Design Type");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, 130, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel6.setText("Estimated Budget");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 470, 170, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel7.setText("Proposal Date");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 530, 140, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel8.setText("Status");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 580, 80, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel9.setText("Upload Design File");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 630, 180, -1));

        add.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        add.setText("Add");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        getContentPane().add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 710, -1, -1));

        update.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        update.setText("Update");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        getContentPane().add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 710, -1, -1));

        clear.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        clear.setText("Clear");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 710, -1, -1));

        delete.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        delete.setText("Delete");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        getContentPane().add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 710, -1, -1));

        pdf.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        pdf.setText("Pdf");
        pdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdfActionPerformed(evt);
            }
        });
        getContentPane().add(pdf, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 710, -1, -1));

        proposaltitle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                proposaltitleActionPerformed(evt);
            }
        });
        getContentPane().add(proposaltitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(241, 219, 214, -1));

        selectdesign.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        selectdesign.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Design", "Kitchen Renovation", "Living Room Interior", "Office Setup" }));
        selectdesign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectdesignActionPerformed(evt);
            }
        });
        getContentPane().add(selectdesign, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 420, 210, -1));

        estimatebudget.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                estimatebudgetActionPerformed(evt);
            }
        });
        getContentPane().add(estimatebudget, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 480, 210, -1));

        status.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Status", "Submitted", "Approved", "Rejected" }));
        getContentPane().add(status, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 570, 210, -1));

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close.png"))); // NOI18N
        close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeActionPerformed(evt);
            }
        });
        getContentPane().add(close, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 20, 20));
        getContentPane().add(client, new org.netbeans.lib.awtextra.AbsoluteConstraints(241, 368, 214, -1));

        dpmtable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(dpmtable);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 450, 90));

        description.setColumns(20);
        description.setRows(5);
        jScrollPane4.setViewportView(description);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 260, -1, -1));
        getContentPane().add(proposaldate, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 530, 210, -1));

        Imageshow1.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        getContentPane().add(Imageshow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 630, 210, 30));

        back.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 710, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void closeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeActionPerformed
        this.dispose();
    }//GEN-LAST:event_closeActionPerformed

    private void estimatebudgetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_estimatebudgetActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_estimatebudgetActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
          String Title = proposaltitle.getText().trim();

    if (Title.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the Proposal Title to delete.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this proposal?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        Connection con = JDBC.get_connection();
        String sql = "{call sp_Delete_DesignProposal(?)}";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, Title);

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Deleted successfully!");
            // Optionally clear fields
            proposaltitle.setText("");
            description.setText("");
            client.setText("");
            estimatebudget.setText("");
            proposaldate.setDate(null);
            Imageshow1.setText("");
            loadTableData();

        } else {
            JOptionPane.showMessageDialog(this, "No matching record found with the given title.");
        }

        pst.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }

    }//GEN-LAST:event_deleteActionPerformed

    private void selectdesignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectdesignActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_selectdesignActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png", "gif"));

        int result = fileChooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(this, "No image selected.");
            return;
        }

        File selectedFile = fileChooser.getSelectedFile();
        String fileName = selectedFile.getName();
        Imageshow1.setText(fileName); // show in text field

        // ✅ Create 'images' folder if not exists
        File imageFolder = new File("src/Images");
        if (!imageFolder.exists()) {
            imageFolder.mkdirs();
        }

        // ✅ Copy selected image to 'src/images' folder
        Path from_path = selectedFile.toPath();
        Path to_path = Paths.get("src/Images/" + fileName);
        try {
            Files.copy(from_path, to_path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to copy image: " + e.getMessage());
            return;
        }

      ImageIcon icon = new ImageIcon(to_path.toString());
      int width = Imageshow1.getWidth();
      int height = Imageshow1.getHeight();
      Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
      Imageshow1.setIcon(new ImageIcon(image));


        String Title = proposaltitle.getText().trim();
        String Description = description.getText().trim();
        String Client = client.getText().trim();
        String Designtype = selectdesign.getSelectedItem().toString();
        String Estimatebudget = estimatebudget.getText().trim();
        java.util.Date utilDate = proposaldate.getDate();
        String Status = status.getSelectedItem().toString();
        String Uploaddesignfile = fileName; // only the file name is stored

        if (Title.isEmpty() || Description.isEmpty() || Client.isEmpty() || Designtype.equals("Select Design")
                || Estimatebudget.isEmpty() || utilDate == null || Status.equals("Select Status")) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields properly.");
            return;
        }

        try {
            Connection con = JDBC.get_connection();
            String sql = "{call sp_Insert_DesignProposal (?, ?, ?, ?, ?, ?, ?, ?)}";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, Title);
            pst.setString(2, Description);
            pst.setString(3, Client);
            pst.setString(4, Designtype);
            pst.setDouble(5, Double.parseDouble(Estimatebudget));
            pst.setDate(6, new java.sql.Date(utilDate.getTime()));
            pst.setString(7, Status);
            pst.setString(8, Uploaddesignfile); // store only the file name

            int insert = pst.executeUpdate();
            if (insert > 0) {
                JOptionPane.showMessageDialog(this, "Design proposal added successfully!");
                loadTableData();

            } else {
                JOptionPane.showMessageDialog(this, "Failed to insert proposal.");
            }

            pst.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }

    }//GEN-LAST:event_addActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
        String Title = proposaltitle.getText();
        String Description = description.getText();
        String Client = client.getText();
        String Designtype = selectdesign.getSelectedItem().toString();
        String Estimatebudget = estimatebudget.getText();
        java.util.Date utilDate = proposaldate.getDate();
        String Status = status.getSelectedItem().toString();
        String Uploaddesignfile = Imageshow1.getText();

        if (Title.isEmpty() || Description.isEmpty() || Client.isEmpty() || Designtype.equals("Select Design")
                || Estimatebudget.isEmpty() || utilDate == null || Status.equals("Select Status")) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields properly.");
            return;
        }

        try {
            Connection con = JDBC.get_connection();
            String sql = "{call sp_Update_DesignProposal_ByDetails(?, ?, ?, ?, ?, ?, ?, ?)}";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, Title);
            pst.setString(2, Client);
            pst.setDate(3, new java.sql.Date(utilDate.getTime()));
            pst.setString(4, Description);
            pst.setString(5, Designtype);
            pst.setDouble(6, Double.parseDouble(Estimatebudget));
            pst.setString(7, Status);
            pst.setString(8, Uploaddesignfile);

            int result = pst.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Proposal updated successfully!");
                loadTableData();

            } else {
                JOptionPane.showMessageDialog(this, "No matching proposal found.");
            }

            pst.close();
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_updateActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        clearForm();
    }//GEN-LAST:event_clearActionPerformed

    private void pdfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdfActionPerformed
        String Title = proposaltitle.getText();
        String Description = description.getText();
        String Client = client.getText();
        String Designtype = selectdesign.getSelectedItem().toString();
        String Estimatebudget = estimatebudget.getText();
        java.util.Date utilDate = proposaldate.getDate();
        String Status = status.getSelectedItem().toString();
        String Uploaddesignfile = Imageshow1.getText(); // or show image name

        // ✅ Input Validation
        if (Title.isEmpty() || Description.isEmpty() || Client.isEmpty() || Designtype.equals("Select Design")
                || Estimatebudget.isEmpty() || utilDate == null || Status.equals("Select Status")) {
            JOptionPane.showMessageDialog(this, "Please fill all fields before generating PDF.");
            return;
        }

        try {
            // ✅ Format date
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(utilDate);

            // ✅ Create PDF Document
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream("Design_Proposal_" + Title + ".pdf"));
            document.open();

            // ✅ Add content to PDF
            document.add(new Paragraph("DESIGN PROPOSAL REPORT"));
            document.add(new Paragraph("--------------------------------------------------"));
            document.add(new Paragraph("Title: " + Title));
            document.add(new Paragraph("Description: " + Description));
            document.add(new Paragraph("Client: " + Client));
            document.add(new Paragraph("Design Type: " + Designtype));
            document.add(new Paragraph("Estimated Budget: ₹" + Estimatebudget));
            document.add(new Paragraph("Proposal Date: " + formattedDate));
            document.add(new Paragraph("Status: " + Status));
            document.add(new Paragraph("Uploaded File: " + Uploaddesignfile));

            document.close();

            JOptionPane.showMessageDialog(this, "PDF generated successfully!");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating PDF: " + ex.getMessage());
        }

    }//GEN-LAST:event_pdfActionPerformed

    private void proposaltitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_proposaltitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_proposaltitleActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        new DashBoard().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_backActionPerformed
    private void clearForm() {
        proposaltitle.setText("");
        description.setText("");
        client.setText("");
        estimatebudget.setText("");
        selectdesign.setSelectedIndex(0);
        status.setSelectedIndex(0);
        Imageshow1.setIcon(null);
        Imageshow1.setText("");    
        proposaldate.setDate(null);
    }
    private void loadTableData() {
    try {
        Connection con = JDBC.get_connection();
        String query = "SELECT proposal_title, description, client_name, design_type, estimated_budget, proposal_date, status, upload_design_file FROM design_proposal";
        PreparedStatement pst = con.prepareStatement(query);
        java.sql.ResultSet rs = pst.executeQuery();

        // Set column names
        String[] columnNames = {"Title", "Description", "Client", "Design Type", "Budget", "Date", "Status", "File"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columnNames, 0);
        
        while (rs.next()) {
            String title = rs.getString("proposal_title");
            String desc = rs.getString("description");
            String client = rs.getString("client_name");
            String design = rs.getString("design_type");
            double budget = rs.getDouble("estimated_budget");
            java.sql.Date date = rs.getDate("proposal_date");
            String status = rs.getString("status");
            String file = rs.getString("upload_design_file");

            Object[] row = {title, desc, client, design, budget, date, status, file};
            model.addRow(row);
        }

        dpmtable.setModel(model);
        rs.close();
        pst.close();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading table: " + e.getMessage());
    }
}


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Design_proposal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Imageshow1;
    private javax.swing.JButton add;
    private javax.swing.JButton back;
    private javax.swing.JButton clear;
    private javax.swing.JTextField client;
    private javax.swing.JButton close;
    private javax.swing.JButton delete;
    private javax.swing.JTextArea description;
    private javax.swing.JTable dpmtable;
    private javax.swing.JTextField estimatebudget;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JButton pdf;
    private com.toedter.calendar.JDateChooser proposaldate;
    private javax.swing.JTextField proposaltitle;
    private javax.swing.JComboBox<String> selectdesign;
    private javax.swing.JComboBox<String> status;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables

   
}
