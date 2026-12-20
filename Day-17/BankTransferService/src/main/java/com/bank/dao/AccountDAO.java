package com.bank.dao;

import com.bank.entity.Account;
import com.bank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class AccountDAO {

    public Optional<Account> findById(long accountId) throws SQLException {
        String sql = "SELECT account_id, account_holder, balance FROM accounts WHERE account_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, accountId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Account(
                            resultSet.getLong("account_id"),
                            resultSet.getString("account_holder"),
                            resultSet.getBigDecimal("balance")));
                }
                return Optional.empty();
            }
        }
    }
}
