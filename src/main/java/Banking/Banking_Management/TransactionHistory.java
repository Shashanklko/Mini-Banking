package Banking.Banking_Management;

import Banking.ConnectionDB;
import java.sql.*;

public class TransactionHistory {

    static Connection con = ConnectionDB.getConnection();

    // Overloaded method that accepts a connection (for use within transactions)
    public static void addHistory(Connection connection, int accNo, String type, int amount, Integer receiverAcc) throws SQLException {
        String sql = "INSERT INTO transactions(acc_no, type, amount, receiver_acc) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, accNo);
            ps.setString(2, type);
            ps.setInt(3, amount);

            if (receiverAcc == null)
                ps.setNull(4, Types.INTEGER);
            else
                ps.setInt(4, receiverAcc);

            ps.executeUpdate();
        }
    }

    // Original method for backward compatibility (uses static connection)
    public static void addHistory(int accNo, String type, int amount, Integer receiverAcc) {
        try {
            addHistory(con, accNo, type, amount, receiverAcc);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
