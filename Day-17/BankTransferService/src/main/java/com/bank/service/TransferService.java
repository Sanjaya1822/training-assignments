package com.bank.service;

import com.bank.exception.TransferException;
import com.bank.util.DBConnection;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class TransferService {

    public void transfer(long fromAccount, long toAccount, BigDecimal amount)
            throws TransferException {
        validate(fromAccount, toAccount, amount);

        String debitSql = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_id = ? AND balance >= ?";
        String creditSql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int debited;
                try (PreparedStatement debit = connection.prepareStatement(debitSql)) {
                    debit.setBigDecimal(1, amount);
                    debit.setLong(2, fromAccount);
                    debit.setBigDecimal(3, amount);
                    debited = debit.executeUpdate();
                }
                if (debited != 1) {
                    throw new TransferException(
                            "Source account not found or insufficient balance.");
                }

                int credited;
                try (PreparedStatement credit = connection.prepareStatement(creditSql)) {
                    credit.setBigDecimal(1, amount);
                    credit.setLong(2, toAccount);
                    credited = credit.executeUpdate();
                }
                if (credited != 1) {
                    throw new TransferException("Destination account not found.");
                }

                connection.commit();
            } catch (Exception e) {
                rollback(connection, e);
                if (e instanceof TransferException transferException) {
                    throw transferException;
                }
                throw new TransferException("Transfer failed; transaction rolled back.", e);
            }
        } catch (SQLException e) {
            throw new TransferException("Database error during transfer.", e);
        }
    }

    public String transferUsingStoredProcedure(long fromAccount, long toAccount,
                                               BigDecimal amount)
            throws TransferException {
        validate(fromAccount, toAccount, amount);
        String call = "{CALL transfer_funds(?, ?, ?, ?)}";

        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (CallableStatement statement = connection.prepareCall(call)) {
                statement.setLong(1, fromAccount);
                statement.setLong(2, toAccount);
                statement.setBigDecimal(3, amount);
                statement.registerOutParameter(4, Types.VARCHAR);

                statement.execute();
                String status = statement.getString(4);
                connection.commit();
                return status;
            } catch (SQLException e) {
                rollback(connection, e);
                throw new TransferException(
                        "Stored-procedure transfer failed; transaction rolled back: "
                                + e.getMessage(), e);
            }
        } catch (SQLException e) {
            throw new TransferException("Database error during stored-procedure transfer.", e);
        }
    }

    private static void validate(long fromAccount, long toAccount, BigDecimal amount)
            throws TransferException {
        if (fromAccount == toAccount) {
            throw new TransferException("Source and destination accounts must differ.");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new TransferException("Amount must be greater than zero.");
        }
    }

    private static void rollback(Connection connection, Exception original) {
        try {
            connection.rollback();
            System.out.println("ROLLBACK completed.");
        } catch (SQLException rollbackError) {
            original.addSuppressed(rollbackError);
        }
    }
}
