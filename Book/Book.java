public class Book{
	private String isbn;
	private String bookTitle;
	private String aurthorName;
	private double price;
	private int availableQuantity;
	public Book(){
		
	}
	 public Book(String isbn,String bookTitle,String aurthorName, double price, int availableQuantity){
		this.isbn= isbn;
		this.bookTitle=bookTitle;
		this.aurthorName=aurthorName;
		this.price= price;
		this.availableQuantity = availableQuantity;
	}
	public void setIsbn(String isbn){
		this.isbn=isbn;
	}
	public void setBookTitle(String bookTitle){
		this.bookTitle= bookTitle;
	}
	public void setAurthorName(String aurthorName){
		this.aurthorName=aurthorName;
	}
	public void setPrice(double price){
		this.price = price;
	}
	public void setAvailableQuantity(int availableQuantity){
		this.availableQuantity= this.availableQuantity + availableQuantity;
	}
	public String getIsbn(){
		return this.isbn;
	}
	public String getBookTitle(){
		return this.bookTitle;
	}
	public String getAurthorName(){
		return this.aurthorName;
	}
	public double getPrice(){
		return this.price;
	}
	public int getAvailableQuantity(){
		return this.availableQuantity;
	}
	public void addQuantity(int amount){
		this.availableQuantity = this.availableQuantity + amount;
		System.out.println(amount + "Books added successfully");
	} 
	public void sellQuantity(int amount){
		if(this.getAvailableQuantity()>amount){
		 this.availableQuantity = this.availableQuantity -amount; 
		System.out.println( amount + "books are sold sucessfully."); }
		else{
			System.out.println(amount + "Of books are not avaiable!");
			System.out.println(this.availableQuantity + "books are available");
		}
	}
	public void showDetails(){
		System.out.println(" ISBN : " + this.getIsbn());
		System.out.println( "Book Title : "+ this.getBookTitle());
		System.out.println("Aurthor Name : "+ this.getAurthorName());
		System.out.println("Price : "+ this.getPrice());
		System.out.println("Available Quantity : " + this.getAvailableQuantity());
	}
}