import java.lang.*;
public class Employee{
	private int id;
	private String name;
	Employee(){
		
	}
	 public Employee( int id, String name){
		 this.id = id;
		 this.name= name;
	 }
	 public void setId(int id){
		 this.id=id;
	 }
	 public void setName(String name){
		 this.name= name;
	 }
	 public int getId(){
		 return this.id;
	 }
	 public String getName(){
		 return this.name;
	 }
	 public  void showEmployeeDetails(){
		 System.out.println("Employee ID : " + this.getId());
		 System.out.println("Employee Name : "+ this.getName());
	 }
}