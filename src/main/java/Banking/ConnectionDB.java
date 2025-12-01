package Banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {
    static Connection con;
    public static Connection getConnection(){
        try {
            String mysqlJDBCDriver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://127.0.0.1:3306/bank";
            String user = "root";
            String password = "123456789";

            Class.forName(mysqlJDBCDriver);
            con = DriverManager.getConnection(url, user, password);
        }catch (Exception e) {
            System.out.println("Connection Failed!" + e.getMessage());
        }
        return con;

        }
    }
