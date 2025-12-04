public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    
    public void setAccountNumber(int an) {
        accountNumber = an;
    }

    public void setAccountHolderName(String ahn) {
        accountHolderName = ahn;
    }

    public void setBalance(double b) {
        balance = b;
    }

 
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    
    public void showDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }


    public static void main(String[] args) {
      
        Account myAccount = new Account();

       
        myAccount.setAccountNumber(123456);
        myAccount.setAccountHolderName("shezan");
        myAccount.setBalance(1000.0);

       
        myAccount.showDetails();
    }
}

