public class Customer {
    private String phoneNumber;
    private Account account;
    public Customer(){}
    public Customer( String phoneNumber , Account account){
        this.phoneNumber = phoneNumber;
        this.account = account;
    }
    public void setPhoneNumber( String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    public void setAccount( Account account){
        this.account= account;
    }
    public String getPhoneNumber(){ return phoneNumber;}
    public Account getAccount(){ return account;}
    public void showDetails(){
        System.out.println("Phone NUmber : " + phoneNumber);
        account.showDetails();
    }
}
