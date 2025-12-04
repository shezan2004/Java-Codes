import java.sql.SQLOutput;

public class Book {
    private String isbn;
    private String bookTitle;
    private String authorName;
    private double price;
    private int availableQuantity;
    public Book(){

    }
   public Book(String isbn, String bookTitle, String authorName, double price, int availableQuantity){
       this.isbn = isbn;
        this.bookTitle = bookTitle;
        this.authorName= authorName;
        if(price>0){
            this.price =price;
        }
        else{
            System.out.println("This is invaild !");
        }
        if(availableQuantity>0){
            this.availableQuantity= availableQuantity;
        }
        else{
            System.out.println("This is invaild!");
        }
    }
    public void setIsbn( String isbn){
        this.isbn=isbn;
    }
    public void setBookTitle( String bookTitle ){
        this.bookTitle= bookTitle;
    }
    public void setAuthorName( String authorName){
        this.authorName = authorName;
    }
    public void setPrice( double price){
         if (price>0)
         {this.price= price;}
         else {
             System.out.println("Invaild price");
         }
    }
    public void setAvailableQuantity(int availableQuantity){
      if(availableQuantity>0) { this.availableQuantity= availableQuantity;}
      else {
          System.out.println("Invaild");
      }
    }
    public String getIsbn(){
        return this.isbn;
    }
    public String getBookTitle(){
        return this.bookTitle;
    }
    public String getAuthorName(){
        return authorName;
    }
    public double getPrice(){
        return this.price;
    }
    public int getAvailableQuantity(){
        return this.availableQuantity;
    }
     public void addQuantity( int n){
        if(this.availableQuantity>n){
        this.availableQuantity= this.availableQuantity +n);
    }
        else {
            System.out.println("Invaild");
        }
     }
     public void sellQuantity( int s){
        if(this.availableQuantity>s){
            this.availableQuantity= this.availableQuantity- s;
            System.out.println(s+ "books are sold sucessfully");
        } else{
            System.out.println(s + "amount of books are not available" );
            System.out.println("Amount of books are "+ this.availableQuantity );
        }
     }
     void showDetails(){
         System.out.println("ISBN : "+ this.isbn);
     }

    public static void main(String[] args) {


    }
}
