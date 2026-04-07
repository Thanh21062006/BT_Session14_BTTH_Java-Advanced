package kiemtra_ss14.dao.impl;

import kiemtra_ss14.dao.AccountDAO;
import kiemtra_ss14.model.account.Account;
import kiemtra_ss14.utility.DBUtility;

import java.math.BigDecimal;
import java.sql.*;

public class AccountDAOImpl implements AccountDAO {
    @Override
    public boolean tranferMoney(String accountFrom, String accountTo, double amount) {
        String sqlCheck = "SELECT Balance FROM Accounts WHERE AccountId = ?";
        String call = "{CALL sp_UpdateBalance(?, ?)}";

        try (Connection connection = DBUtility.createConnection()) {
            connection.setAutoCommit(false);

            // Kiểm tra số dư
            try (PreparedStatement ps = connection.prepareStatement(sqlCheck)) {
                ps.setString(1, accountFrom);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) throw new Exception("Tài khoản không tồn tại");
                double balance = rs.getDouble("Balance");
                if (balance < amount) throw new Exception("Số dư không đủ");
            }

            // Gọi procedure
            try (CallableStatement cs = connection.prepareCall(call)) {
                cs.setString(1, accountFrom);
                cs.setBigDecimal(2, BigDecimal.valueOf(-amount));
                cs.executeUpdate();

                cs.setString(1, accountTo);
                cs.setBigDecimal(2, BigDecimal.valueOf(amount));
                cs.executeUpdate();
            }

            connection.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }


    }

    @Override
    public void displayAccounts() {
        String sql = "SELECT AccountId, FullName, Balance FROM Accounts";

        try (Connection connection = DBUtility.createConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("hien thi danh sach tai khoan");
                while (rs.next()) {
                    System.out.printf("%-10s | %-20s | %-10.2f%n",
                            rs.getString("AccountId"),
                            rs.getString("FullName"),
                            rs.getDouble("Balance"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
