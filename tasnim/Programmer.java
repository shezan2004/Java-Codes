import java.lang.*;
import java.util.*;

public class Programmer{
	private String name;
	private int id;
	private double salary;
	private String email;
	
	public Programmer(){
	System.out.println("Default");}
	
	public Programmer(String name,int id,double salary,String email){
		this.name=name;
		this.id=id;
		this.salary=salary;
		this.email=email;
	}
	public void Display(){
		System.out.println("Name"+name);
		System.out.println("Id"+id);
		System.out.println("Salary"+salary);
		System.out.println("Email"+email);
	}
}