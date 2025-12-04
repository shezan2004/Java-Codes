import java.lang.*;
public class Start
{
	public static void main(String args[])
	{
	String[] str = {"Salt" , "Sugar" , "Rice"};
	Food f = new Food("Food" , str , 499.99 , 299.99f);
	f.showDetails();
    System.out.println("After adding");
	f.addIngredians("Water");
	f.showDetails();
    System.out.println("After Removing");
	f.removeIngredians("Water");
	f.showDetails();


	}
}