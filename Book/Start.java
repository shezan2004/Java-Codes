public class Start{
	public static void main(String [] args){
		Book b1 =new Book("234556", "Sucidical thoughts", "Great shezan", 234.67, 10);
		b1.showDetails();
		b1.addQuantity(5);
		b1.sellQuantity(10);
		b1.showDetails();
	}
	
}