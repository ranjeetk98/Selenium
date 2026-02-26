package db.connection;

import java.sql.*;

public class DBConnectionManager {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url="jdbc: mysql://localhost:3306/testdb";
        String username="root";
        String password="root";

        Connection con = DriverManager.getConnection(url,username,password);
        Statement stmt = con.createStatement (ResultSet. TYPE_SCROLL_INSENSITIVE, ResultSet. CONCUR_READ_ONLY);
        int value = stmt.executeUpdate("INSERT INTO testdb. login VALUES ('java', 'java123#');");
        ResultSet rs = stmt.executeQuery("Select * from testdb.login");

        rs.last();
        int rows = rs.getRow();
        System.out.println("Number of rows" + rows);
        ResultSetMetaData rsmd = rs.getMetaData();
        int cols = rsmd.getColumnCount();
        System.out.println("Number of cols: "+ cols);
        String data[][] = new String[rows] [cols];

    }
}
