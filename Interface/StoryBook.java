import java.lang.*;
public class StoryBook extends Book{
    private String category;

    public StoryBook(){

    }
    public StoryBook(String isbn , String bookTitle , String authorName , double price , int availableQuantity , String category){
        super(isbn , bookTitle , authorName , price , availableQuantity);
        this.category = category;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public String getCategory(){
        return this.category;
    }

    public void showDetails(){
        System.out.println("-------------Stroy Book Details------------");
        System.out.println("Isbn : " + this.isbn);
        System.out.println("Book Title : " + this.bookTitle);
        System.out.println("Book Category : " + this.category);
        System.out.println("Author Name: " + this.authorName);
        System.out.println("Book Price: "  + this.price);
        System.out.println("Available Quantity: "  + this.availableQuantity);
    }
}
