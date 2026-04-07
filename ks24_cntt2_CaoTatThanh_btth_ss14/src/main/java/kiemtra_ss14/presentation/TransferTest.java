package kiemtra_ss14.presentation;

import kiemtra_ss14.dao.impl.AccountDAOImpl;

public class TransferTest {
    private final static AccountDAOImpl accountDAO = new AccountDAOImpl();
    static void main(String[] args) {
        accountDAO.tranferMoney("ACC01" , "ACC02", 100);
        accountDAO.displayAccounts();
    }
}
