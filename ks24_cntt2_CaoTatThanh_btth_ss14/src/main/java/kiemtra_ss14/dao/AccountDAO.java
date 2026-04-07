package kiemtra_ss14.dao;

import kiemtra_ss14.model.account.Account;

public interface AccountDAO {
    boolean tranferMoney(String accountId1, String accountID2, double amount);
    void displayAccounts();
}
