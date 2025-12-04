public class Student{
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	public Student(){
		
	}
	public Student(int accountNumber,String accountHolderName, double balance){
		this.accountNumber= accountNumber;
		this.accountHolderName= accountHolderName;
		this.balance =balance;
	}
	
	public void setAccountNumber(int accountNumber){
		this.accountNumber = accountNumber;
	}
	public void setAccountHolderName(String accountHolderName){
		this.accountHolderName = accountHolderName;
	}
	public void setBalance( double balance){
		this.balance = balance;
	}
	public int getAccountNumber(){
		return this.accountNumber;
	}
	public String getAccountHolderName(){
		return this.accountHolderName;
	}
	public double getBalance(){
		return this.balance;
	}
	public void showDetails(){
		System.out.println("Account Number : " + this.getAccountNumber());
		System.out.println("Account Holder  Name : " + this.getAccountHolderName());
		System.out.println("Account Name : " + this.getBalance());
		
	}
}