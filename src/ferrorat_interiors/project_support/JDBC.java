
package ferrorat_interiors.project_support;

import java.sql.*;
import javax.swing.JOptionPane;
  
public class JDBC {

    private static String user = "sa"; 
    private static String password = "3121"; 

    public static Connection get_connection() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=Ferrorat_interiors;encrypt=true;trustServerCertificate=true";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception ex) {
          
            System.err.println("Connection failed: " + ex.getMessage());
            return null;
        }
    }
}


