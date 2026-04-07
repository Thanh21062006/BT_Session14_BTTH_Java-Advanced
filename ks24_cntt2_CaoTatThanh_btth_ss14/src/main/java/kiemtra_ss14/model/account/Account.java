package kiemtra_ss14.model.account;

public class Account {
    private String AccountId;
    private String FullName;
    private double Balance;

    @Override
    public String toString() {
        return "Account{" +
                "AccountId='" + AccountId + '\'' +
                ", FullName='" + FullName + '\'' +
                ", Balance=" + Balance +
                '}';
    }

    public void setAccountId(String accountId) {
        AccountId = accountId;
    }

    public void setFullName(String fullName) {
        FullName = fullName;
    }

    public void setBalance(double balance) {
        Balance = balance;
    }

    public String getAccountId() {
        return AccountId;
    }

    public String getFullName() {
        return FullName;
    }

    public double getBalance() {
        return Balance;
    }

    public Account(String accountId, String fullName, double balance) {
        AccountId = accountId;
        FullName = fullName;
        Balance = balance;
    }
}
