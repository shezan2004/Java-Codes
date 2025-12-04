import java.lang.*;
public interface BookShopOperations {

    public boolean insertBook(Book b);
    public boolean removeBook(Book b);
  
    public void showAllBook();
    Book searchBook(String isbn);
}