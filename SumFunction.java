import java.util.*;
public class SumFunction{
	public static int sumOfDigit(int a, int b){
		int sum = a+b;
		return sum;
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("First number : ");
		int a = sc.nextInt();
		System.out.print("Second number : ");
		int b = sc.nextInt();
		System.out.println(sumOfDigit(a,b));
		
	}
}