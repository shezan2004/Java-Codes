import java.lang.*;
public abstract class Book implements BookOperations{
   protected String isbn;
   protected String bookTitle;
   protected String authorName;
   protected double price;
   protected int availableQuantity;


   public Book(){

   }
   public Book(String isbn , String bookTitle , String authorName , double price , int availableQuantity){
      this.isbn = isbn;
      this.bookTitle = bookTitle;
      this.authorName = authorName;

      if(price > 0){
        this.price = price;
      }else{
        System.out.println("Invalid Book Price");
      }

      if(availableQuantity > 0){
         this.availableQuantity = availableQuantity;
      }else{
        System.out.println("Invalid Quantity");
      }
   }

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
      }else{
        System.out.println("Invalid Book Price");
      }   
   }

   public void setAvailableQuantity(int availableQuantity){
    
    if(availableQuantity > 0){
        this.availableQuantity = availableQuantity;
     }else{
       System.out.println("Invalid Quantity");
     }
   }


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

   public abstract void showDetails();

   public void addQuantity(int amount){
    if(amount > 0){
        this.availableQuantity += amount;
     }else{
       System.out.println("Invalid Quantity");
     }
   }

   public void sellQuantity(int amount){
     if(this.availableQuantity >= amount){
        System.out.println(amount + "Sell Successful");
     }
   }
}