import java.lang.*;
public class FullTimeEmployee extends Employee{
	private double salary;
	 public FullTimeEmployee(){
		 
	 }
	 public FullTimeEmployee(int id, String name, double salary){
		 super(id, name);
		 this.salary= salary;
	 }
	 public void setSalary(double salary){
		 this.salary = salary;
	 }
	 public double getSalary(){
		 return this.salary;
	 }
	   public void showFullTimeEmployeeInfo(){
		 this.showEmployeeDetails();
		 System.out.println("Salary : " + this.getSalary());
	 }
	 public void yearlySalary(){
		 System.out.println(" Annual Salary : "+ this.getSalary()*12);
	 }
}