public class Boop{
	private String isbn;
	private String booktitle;
	private String aurthorname;
	private double price;
	private int availableQuantity;
	 public Boop(){
		 
	 };
	 public Boop(String isbn,  String booktitle, String aurthorname, double price, int availableQuantity){
		 this.isbn =isbn;
		 this.booktitle=booktitle;
		 this.aurthorname=aurthorname;
		 this.price=price;
		 this.availableQuantity = availableQuantity;
	 }
	 public void setIsbn(String isbn){
		 this.isbn= isbn;
	 }
	 public void setBooktitle( String booktitle){
		 this.booktitle= booktitle;
	 }
	 public void setAurthorName(String aurthorname){
		 this.aurthorname =aurthorname;
	 }
	 public void setPrice( double  price){
		 this.price = price;
	 }
	 public void setAvailableQuantity(int availableQuantity){
		 this.availableQuantity= this.availableQuantity + availableQuantity;
	 }
	 public String  getIsbn(){
		 return this.isbn;
	 }
	 public String getBooktitle(){
		return this.booktitle;
	 }
	public String getAurthorName(){
		return this.aurthorname;
	}
	public double getPrice(){
		return this.price;
	}
	public int getAvailableQuantity(){
		return this.availableQuantity;
	}
	public void addQuantity(int amount){
	 this.availableQuantity= availableQuantity+ amount;
	 System.out.println(amount+ " addded sucessfully");
	}
	public void sellQuantity(int amount){
		if(this.getAvailableQuantity()>amount){
			this.availableQuantity= this.availableQuantity - amount;
			System.out.println(amount+ " sold sucessfully");
		}
		else {
			System.out.println(amount +" are not available");
		}
	}
	public void showDetails(){
		System.out.println("ISBN : "+ this.getIsbn());
			System.out.println("Aurthor Name : "+ this.getBooktitle());
		System.out.println("Book Tittle : "+ this.getAurthorName());
		System.out.println("Book Price : "+ this.getPrice());
		System.out.println("Available Quantity : "+ this.getAvailableQuantity());
		
	}
}