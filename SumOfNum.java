import java.util.*;
 public class SumOfNum{
	 public static void main(String [] args){
		 Scanner sc = new Scanner(System.in);
		 System.out.print("How many number you want to take : ");
		 int num = sc.nextInt();
		 int sum=0;
		 for(int i=1; i<=num; i++){
			 sum+=i;
		 }
		 System.out.println("Sum : "+ sum);
	 }
 }