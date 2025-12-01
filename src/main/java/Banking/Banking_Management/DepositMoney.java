package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;

public class DepositMoney {

    static Connection con = ConnectionDB.getConnection();

    public boolean deposit(int accNo, int amount) {

        if (amount <= 0) {
            System.out.println("Amount must be greater than 0");
            return false;
        }

        try {
            String sql = "UPDATE customer SET balance = balance + ? WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, amount);
            ps.setInt(2, accNo);

            int rows = ps.executeUpdate();
            if (rows == 1) {
                System.out.println("Amount deposited successfully!");
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
