package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;
import java.util.Scanner;

public class ViewAccountDetails {

    static Connection con = ConnectionDB.getConnection();

    // Display account details and optionally reset password
    public void viewDetails(int accNo, Scanner sc) {
        try {
            String sql = "SELECT acc_no, Holder_Name, balance FROM customer WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n=========== Account Details ===========");

            if (rs.next()) {
                System.out.println("Account Number : " + rs.getInt("acc_no"));
                System.out.println("Holder Name    : " + rs.getString("Holder_Name"));
                System.out.println("Balance        : " + rs.getInt("balance"));
            } else {
                System.out.println("Account not found!");
                return;
            }

            System.out.println("======================================");

            // Offer password reset option
            System.out.print("\nDo you want to reset your password? (y/n): ");
            String ch = sc.nextLine();

            if (ch.equalsIgnoreCase("y")) {
                resetPassword(accNo, sc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Reset password securely
    public void resetPassword(int accNo, Scanner sc) {
        System.out.print("Enter new password: ");
        int newPass = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        try {
            String sql = "UPDATE customer SET pass_code = ? WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, newPass);
            ps.setInt(2, accNo);

            int rows = ps.executeUpdate();
            if (rows == 1) {
                System.out.println("Password updated successfully!");
            } else {
                System.out.println("Error updating password.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
