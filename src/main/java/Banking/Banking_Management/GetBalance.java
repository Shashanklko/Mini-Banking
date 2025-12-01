package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;
import java.util.Scanner;

public class GetBalance {

    static Connection con = ConnectionDB.getConnection();

   // just shows balance
    public void getBalance(int accNo) {
        try {
            String sql = "SELECT acc_no, Holder_Name, balance FROM customer WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nAccount Number: " + rs.getInt("acc_no"));
                System.out.println("Name: " + rs.getString("Holder_Name"));
                System.out.println("Balance: " + rs.getInt("balance"));
            } else {
                System.out.println("Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
