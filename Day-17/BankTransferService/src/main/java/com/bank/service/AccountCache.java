package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.entity.Account;

import java.sql.SQLException;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class AccountCache {
    private final AccountDAO accountDAO;
    private final ConcurrentHashMap<Long, Account> cache = new ConcurrentHashMap<>();

    public AccountCache(AccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }

    public Optional<Account> findById(long accountId) throws SQLException {
        Account cached = cache.get(accountId);
        if (cached != null) {
            return Optional.of(cached);
        }

        Optional<Account> loaded = accountDAO.findById(accountId);
        loaded.ifPresent(account -> cache.putIfAbsent(accountId, account));
        return loaded;
    }

    public void clear() {
        cache.clear();
    }
}
