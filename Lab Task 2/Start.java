import java.lang.*;
public class Start {
  public static void main(String[] args) {
        StoryBook stb1 = new StoryBook("1234", "Harry Potter", "JK Rowling", 1200, 10, "Children's film");

        BookShop aiubBookShop = new BookShop("aiubBookShop");
        
        boolean insertBook = aiubBookShop.insertBook(stb1);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }

        Book b = aiubBookShop.searchBook("123");
        b.showDetails();

        
    }   
}