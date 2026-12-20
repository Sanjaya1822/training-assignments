package com.bank.entity;

import java.math.BigDecimal;

public class Account {
    private final long accountId;
    private final String accountHolder;
    private final BigDecimal balance;

    public Account(long accountId, String accountHolder, BigDecimal balance) {
        this.accountId = accountId;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public long getAccountId() {
        return accountId;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account{id=" + accountId + ", holder='" + accountHolder
                + "', balance=" + balance + "}";
    }
}
