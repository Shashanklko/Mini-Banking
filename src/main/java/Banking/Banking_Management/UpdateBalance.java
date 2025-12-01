package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;

public class UpdateBalance {

    static Connection con = ConnectionDB.getConnection();

    // Deposit
    public boolean deposit(int accNo, int amount) {
        if (amount <= 0) return false;

        try {
            String sql = "UPDATE customer SET balance = balance + ? WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, amount);
            ps.setInt(2, accNo);

            if (ps.executeUpdate() == 1) {
                // Track transaction
                TransactionHistory.addHistory(con, accNo, "deposit", amount, null);
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Withdraw
    public boolean withdraw(int accNo, int amount) {
        if (amount <= 0) return false;

        try {
            // Check balance
            String check = "SELECT balance FROM customer WHERE acc_no = ?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, accNo);
            ResultSet rs = ps1.executeQuery();

            if (rs.next() && rs.getInt("balance") >= amount) {
                String sql = "UPDATE customer SET balance = balance - ? WHERE acc_no = ?";
                PreparedStatement ps2 = con.prepareStatement(sql);
                ps2.setInt(1, amount);
                ps2.setInt(2, accNo);

                if (ps2.executeUpdate() == 1) {
                    // Track transaction
                    TransactionHistory.addHistory(con, accNo, "withdraw", amount, null);
                    return true;
                }
            } else {
                System.out.println("Insufficient Balance!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
