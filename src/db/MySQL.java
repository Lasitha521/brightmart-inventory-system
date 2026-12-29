package db;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQL {

    private static final String URL = "jdbc:mysql://localhost:3306/brightmart_retail_shop_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Lasid@k#521#";
    private static Connection c;

    static {
        try {
            c = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static Connection getConnection(){
        return c;
    }

    public static int iud(String query) {

        try {

            Statement s = c.createStatement();
            int i = s.executeUpdate(query);
            return i;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static ResultSet search(String query) {
        try {
            Statement s = c.createStatement();
            ResultSet i = s.executeQuery(query);
            return i;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
