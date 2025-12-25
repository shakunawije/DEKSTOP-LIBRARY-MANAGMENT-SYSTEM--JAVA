package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;


public class database {
    
       private static Connection con;

    public static Connection getconn() {
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            
          
          con = DriverManager.getConnection("jdbc:mysql://localhost:3306/slibrary?useUnicode=true&characterEncoding=UTF-8", "root", "");
       

        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    public static void putData(String s) throws SQLException {
        if (con == null) {
            getconn();

            System.out.println(s);
        }
        con.createStatement().executeUpdate(s);

    }

    public static ResultSet getData(String s) throws SQLException {
        if (con == null) {
            getconn();

        }

        return con.createStatement().executeQuery(s);

    }
    
}

