public class Start{
	public static void main(String [] args){
		Book b1 = new Book("978-3-16-14" , "Java Book" , "Shezan" , 1024.75 , 15);
		b1.addQuantity(10);
		b1.showDetails();
		b1.sellQuantity(5);
		b1.showDetails();
	   
		
	}
}