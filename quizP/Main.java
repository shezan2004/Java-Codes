import java.lang.*;
 public class Main{
	 public static void main(String [] args){
		 FullTimeEmployee F1 = new FullTimeEmployee(123,"Peter",4567);
		 F1.showFullTimeEmployeeInfo();
		 F1.yearlySalary();
		 PartTimeEmployee P1 = new PartTimeEmployee();
		 P1.setId(456);
		 P1.setName("Jhon");
		 P1.setPaymentPerHour(50.90);
		 P1.showPartTimeEmployeeInfo();
		 P1.dailyIncome(8);
	 }
 }