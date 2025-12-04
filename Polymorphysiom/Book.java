import java.lang.*;

public class Book {
    protected String isbn;
    protected String bookTitle;
    protected String authorName;
    protected double price;
    protected int availableQuantity;

    public Book(){
        this.availableQuantity = 0;
    }

    public Book(String isbn , String bookTitle , String authorName , double price , int availableQuantity){
        this.isbn = isbn;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        if(price > 0){
            this.price = price;
        }
        else{
            System.out.println("Price can't be Negative");
        }
        if(availableQuantity > 0){
            
            this.availableQuantity = this.availableQuantity + availableQuantity;
        }
        else{
            System.out.println("availableQuantity can't be Negative");
        }
    }

    public void setIsbn(String isbn){
        this.isbn = isbn;
    }
    public String getIsbn(){
        return this.isbn;
    }
    
    public void setBookTitle(String bookTitle){
        this.bookTitle = bookTitle;
    }
    public String getBookTitle(){
        return this.bookTitle;
    }
    public void setAuthorName(String authorName){
        this.authorName = authorName;
    }
    public String getAuthorName(){
        return this.authorName;
    }

    public void setPrice(double price){
        if(price > 0){
            this.price = price;
        }
        else{
            System.out.println("Price can't be Negative");
        }
    }
    public double getPrice(){
        return this.price;
    }

    public void setAvailableQuantity(int availableQuantity){
        if(availableQuantity > 0){
            this.availableQuantity += availableQuantity;
        }
        else{
            System.out.println("availableQuantity can't be Negative");
        }
    }

    public int getAvailableQuantity(){
        return this.availableQuantity;
    }

    public void addQuantity(int amount){
        if(amount > 0){
            this.availableQuantity = this.availableQuantity + amount;
            System.out.println(amount + " Books added successful");
        }
        else{
            System.out.println("Adding Failed");
        }
    }

    public void sellQuantity(int amount){
        if(this.availableQuantity >= amount){
            this.availableQuantity -= amount;
            System.out.println(amount + " Books sold Successful");
            System.out.println("Now available book is" + this.getAvailableQuantity());
        }else{
            System.out.println(amount + "Books are not available");
            System.out.println("We have " + this.getAvailableQuantity() + " numbers of book");
        }
    }

    public void showDetails(){
        System.out.println("---------Book Info---------");
        System.out.println("Isbn : " + this.getIsbn());
        System.out.println("Book Title: " + this.getBookTitle());
        System.out.println("Author name:" + this.getAuthorName());
        System.out.println("Book Price: " + this.getPrice());
        System.out.println("Available Quantity :" + this.getAvailableQuantity());
    }
}
