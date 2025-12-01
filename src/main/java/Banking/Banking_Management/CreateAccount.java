package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;

public class CreateAccount {

    static Connection con = ConnectionDB.getConnection();

    // Create Account
    public boolean createAccount(String name, int passCode, int initialBalance) {

        if (name.isEmpty() || passCode == 0 || initialBalance < 0) {
            System.out.println("All fields are required!");
            return false;
        }

        try {
            String sql = "INSERT INTO customer(Holder_Name, balance, pass_code) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, initialBalance);
            ps.setInt(3, passCode);

            int rows = ps.executeUpdate();
            if (rows == 1) {
                System.out.println("Account created successfully!");
                return true;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username already exists! Try another one.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
