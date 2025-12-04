import java.util.*;
public class Factorial{
	public static int Facto(int a){
		int fact=1;
		for(int i=1; i<=a; i++ ){
			
			fact= fact * i;
		
	}return fact;
	}
	 public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
System.out.print("Take Number : ");
int a = sc.nextInt();
System.out.println(a+" factorial is : "+ Facto(a));
	
	}
}