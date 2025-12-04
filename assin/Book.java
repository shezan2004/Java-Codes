public class Book{
	
    private String isbn;
	private String bookTitle;
	private String authorName;
	private double price;
	private int  availableQuantity = 0 ;
	
	//Non Parameterized constructor:
	public Book(){
		
	}
	// Parameterized constructor:
	public Book(String isbn , String bookTitle , String authorName , double price , int availableQuantity){
		this.isbn = isbn;
		this.bookTitle = bookTitle;
		this.authorName = authorName;
		if(price > 0){
			this.price = price;
		}else{
			System.out.println("provided price is invalid");
		}
		
		if(availableQuantity > 0){
			this.availableQuantity = availableQuantity;
		}
		else{
			System.out.println("provided quantity is invalid");
		}
		
	}
	
	// Setter methods:
	public void setIsbn(String isbn){
		this.isbn = isbn;
	}
	public void setBookTitle(String bookTitle){
		this.bookTitle = bookTitle;
	}
	
	public void setAuthorName(String authorName){
		this.authorName = authorName;
	}
	public void setPrice(double price){
		if(price > 0){
			this.price = price;
		}
		else{
			System.out.println("provided price is invalid");
		}
	}
	
	public void setAvailableQuantity(int availableQuantity){
		if(availableQuantity > 0){
			this.availableQuantity = this.availableQuantity + availableQuantity;
		}
		else{
			System.out.println("provided quantity is invalid");
		}
	}
	
	// Getter Methods:
	public String getIsbn(){
		return this.isbn;
	}
	
	public String getBookTitle(){
		return this.bookTitle;
	}
	
	public String getAuthorName(){
		return this.authorName;
	}
	
	public double getPrice(){
		return this.price;
	}
	
	public int getAvailableQuantity(){
		return this.availableQuantity;
	}
	
	//addQuantity Method:
	public void addQuantity(int quantity){
		if(quantity > 0){
			this.availableQuantity = this.availableQuantity  + quantity;
		}
		else{
			System.out.println("provided quantity is invalid");
		}
	}
	
	//sell Quantity Method:
	public void sellQuantity(int amount){
		if(this.getAvailableQuantity() > amount){
			this.availableQuantity = this.availableQuantity - amount;
			System.out.println(amount + "  books sold successful");
		}else{
			System.out.println(amount + " of book is not available.");
			System.out.println("Available Books are:" + this.getAvailableQuantity());
		}
	}
	
	public void showDetails(){
		System.out.println("Isbn No: " + this.getIsbn());
		System.out.println("Book Title is: " + this.getBookTitle());
		System.out.println("Author name is: " + this.getAuthorName());
		System.out.println("Price is: " + this.getPrice());
		System.out.println("Available Quantity is: " + this.getAvailableQuantity());
	}
	
	
}