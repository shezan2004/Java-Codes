public class Account {
    private String  accountNumber;
    private String accountHolderName;
    private double balance;
    public Account( String accountNumber, String AccountHolderName,double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountNumber;
        this.balance = balance;
    }
    public void setAccountNumber( String accountNumber){
        this.accountNumber = accountNumber;
    }
    public void setAccountHolderName( String accountHolderName){
        this.accountHolderName = accountHolderName;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public double getBalance() {
        return balance;
    }

}
