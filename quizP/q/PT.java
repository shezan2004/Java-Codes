import java.lang.*;
public class PT extends Em{
	double paymentPerHour;
	public PT(){
		
	}
	public PT(int id, String name, double paymentPerHour){
		super(id, name);
		this.paymentPerHour = paymentPerHour;
	}
	public void setPaymentPerHour(double paymentPerHour){
		this.paymentPerHour = paymentPerHour;
	}
	public double getPaymentPerHour(){
		return this.paymentPerHour;
	}
	public void PTshowDetails(){
		this.showEmployeeDetails();
		System.out.println(" Payment per hour : "+ this.getPaymentPerHour());
	}
	public void dailyIncome( int hour){
	System.out.println("Daily Income : "+ this.getPaymentPerHour()* hour);	
	}
}