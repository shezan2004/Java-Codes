import java.lang.*;
import java.util.*;

public class Start{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Name: ");
		String name=sc.nextLine();
		
		System.out.print("Id :");
		int id=sc.nextInt();
		
		System.out.print("Salary :");
		double salary=sc.nextDouble();
		
		System.out.print("Email :");
		String email=sc.nextLine();
		
		Programmer P1=new Programmer(name,id,salary,email);
		
		P1.Display();
	}
}