import java.lang.*;
public class TextBook extends Book{
    private int standard;

    public TextBook(){

    }
    public TextBook(String isbn , String bookTitle , String authorName , double price , int availableQuantity , int standard){
        super(isbn , bookTitle , authorName , price , availableQuantity);
       
        if(standard >= 0){
            this.standard = standard;
        }else{
            System.out.println("Invalid standard");
        }
    }

    public void setStandard(int standard){
        if(standard >= 0){
            this.standard = standard;
        }else{
            System.out.println("Invalid standard");
        }
    }
    public int getStandard(){
        return this.standard;
    }


    public void showDetails(){
        System.out.println("-------------Stroy Book Details------------");
        System.out.println("Isbn : " + this.isbn);
        System.out.println("Book Title : " + this.bookTitle);
        System.out.println("Book standard : " + this.standard);
        System.out.println("Author Name: " + this.authorName);
        System.out.println("Book Price: "  + this.price);
        System.out.println("Available Quantity: "  + this.availableQuantity);
    }
}
