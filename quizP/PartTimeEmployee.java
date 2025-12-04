import java.lang.*;
public class PartTimeEmployee extends Employee{
	private double paymentPerHour;
	public PartTimeEmployee(){
		
	}
	public PartTimeEmployee(int id, String name, double paymentPerHour){
		super(id, name);
		this.paymentPerHour= paymentPerHour;
	}
	public void setPaymentPerHour(double paymentPerHour){
		this.paymentPerHour= paymentPerHour;
	}
	public double getPaymentPerHour(){
		 return this.paymentPerHour;
	}
	
	 public void showPartTimeEmployeeInfo(){
		 this.showEmployeeDetails();
		System.out.println( " Payment per hour : " + this.getPaymentPerHour());
	}
	public void dailyIncome(int hour){
		System.out.println(" Daily Income : " + this.getPaymentPerHour()*hour);
	}
	
	
}