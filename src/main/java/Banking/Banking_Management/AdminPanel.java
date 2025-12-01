package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;
import java.util.Scanner;

public class AdminPanel {

    static Connection con = ConnectionDB.getConnection();
    Scanner sc = new Scanner(System.in);

    public void adminMenu() {

        while (true) {
            System.out.println("\n============== Admin Panel ==============");
            System.out.println("1) View All Customers");
            System.out.println("2) Search Customer by Account No");
            System.out.println("3) Delete Customer");
            System.out.println("4) Update Customer Name");
            System.out.println("5) Reset Customer Password");
            System.out.println("6) View Total Bank Balance");
            System.out.println("7) View Transaction History");
            System.out.println("8) Logout");
            System.out.print("Enter Choice: ");

            int ch = safeIntInput();

            switch (ch) {

                case 1:
                    viewAllCustomers();
                    break;

                case 2:
                    searchCustomer();
                    break;

                case 3:
                    deleteCustomer();
                    break;

                case 4:
                    updateCustomerName();
                    break;

                case 5:
                    resetPassword();
                    break;

                case 6:
                    viewTotalBankBalance();
                    break;

                case 7:
                    viewTransactionHistory();
                    break;

                case 8:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Safe Integer Input Handling
    private int safeIntInput() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public void viewAllCustomers() {
        try {
            String sql = "SELECT acc_no, Holder_Name, balance FROM customer ORDER BY acc_no ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n------ Customer List ------");

            while (rs.next()) {
                System.out.println("A/C: " + rs.getInt("acc_no") +
                        " | Name: " + rs.getString("Holder_Name") +
                        " | Balance: " + rs.getInt("balance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchCustomer() {
        System.out.print("Enter Account Number: ");
        int ac = safeIntInput();

        try {
            String sql = "SELECT * FROM customer WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, ac);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nAccount Found:");
                System.out.println("Name: " + rs.getString("Holder_Name"));
                System.out.println("Balance: " + rs.getInt("balance"));
            } else {
                System.out.println("No customer found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCustomer() {
        System.out.print("Enter Account No to Delete: ");
        int ac = safeIntInput();

        try {
            String sql = "DELETE FROM customer WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, ac);

            if (ps.executeUpdate() == 1) {
                System.out.println("Customer Deleted Successfully!");
            } else {
                System.out.println("Account Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCustomerName() {
        System.out.print("Enter Account No: ");
        int ac = safeIntInput();
        sc.nextLine(); // clear buffer

        System.out.print("Enter New Name: ");
        String newName = sc.nextLine().trim();

        if (newName.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        try {
            String sql = "UPDATE customer SET Holder_Name = ? WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newName);
            ps.setInt(2, ac);

            if (ps.executeUpdate() == 1) {
                System.out.println("Name Updated Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void resetPassword() {
        System.out.print("Enter Account No: ");
        int ac = safeIntInput();
        System.out.print("Enter New Password: ");
        int newPass = safeIntInput();

        try {
            String sql = "UPDATE customer SET pass_code = ? WHERE acc_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, newPass);
            ps.setInt(2, ac);

            if (ps.executeUpdate() == 1) {
                System.out.println("Password Reset Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTotalBankBalance() {
        try {
            String sql = "SELECT SUM(balance) AS total FROM customer";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nTotal Balance in Bank: ₹" + rs.getLong("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewTransactionHistory() {

        try {
            String sql = "SELECT * FROM transactions ORDER BY date_time DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== Transaction History =====");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        " | A/C: " + rs.getInt("acc_no") +
                        " | Type: " + rs.getString("type") +
                        " | Amount: ₹" + rs.getInt("amount") +
                        " | Receiver: " + rs.getInt("receiver_acc") +
                        " | Time: " + rs.getTimestamp("date_time"));
            }

            System.out.println("===============================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
