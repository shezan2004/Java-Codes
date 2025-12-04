public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    public void setAccountNumber( int an){
        accountNumber=an;
    }
    public void setAccountHolderName(String ahn){
        accountHolderName=ahn;
    }
    public void setBalance( double b){
        balance=b;
    }
    public int getAccount(){return accountNumber;}
    public String getAccountHolderName(){return accountHolderName; }
    public double getBalance(){return balance;
    }
    void showDetails(){
        System.out.println("Account Number : "+ accountNumber);
        System.out.println("Account Holder Name : "+ accountHolderName);
        System.out.println("Account Balance : "+ balance +"$");
    }
    public static void main(String [] args){
        Account n = new Account();
        n.setAccountNumber(1234);
        n.setAccountHolderName("Shezan");
        n.setBalance(67.87);
        n.showDetails();
    }
}
