import java.lang.*;
public class Start {
  public static void main(String[] args) {
	  //first
        StoryBook stb1 = new StoryBook("1234", "Harry Potter", "JK Rowling", 1200, 10, "Children's film");

        BookShop aiubBookShop = new BookShop("aiubBookShop");
        
        boolean insertBook = aiubBookShop.insertBook(stb1);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book b = aiubBookShop.searchBook("1234");
		//stb1.showDetails();
        b.showDetails();
		//second
		   StoryBook stb2 = new StoryBook("12345", "Bissosahitto", "robindronath", 1289, 19, "Culture");
        
        boolean insertBook2 = aiubBookShop.insertBook(stb2);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book b1 = aiubBookShop.searchBook("12345");
        b1.showDetails();
		//third
		
		 StoryBook stb3 = new StoryBook("123456", "someone there", "Will", 189, 79, "Horror");
        
        boolean insertBook3 = aiubBookShop.insertBook(stb3);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book b2 = aiubBookShop.searchBook("123456");
        b2.showDetails();
		
		//Fourth
		 StoryBook stb4 = new StoryBook("1234567", " there", "Willam", 1989, 9, "Horror");
        
        boolean insertBook4 = aiubBookShop.insertBook(stb4);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book b3 = aiubBookShop.searchBook("1234567");
        b3.showDetails();
		//Fifth
		 StoryBook stb5 = new StoryBook("1234568", "xy", "Wial", 19, 7, "Friction");
        
        boolean insertBook5 = aiubBookShop.insertBook(stb5);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book b5 = aiubBookShop.searchBook("1234568");
        b5.showDetails();
		//1st textbook
		TextBook tb1 = new TextBook("98", "fundamental physics", "Shezan", 169.90, 9, 10);
        
        boolean insertBook6 = aiubBookShop.insertBook(tb1);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book t1 = aiubBookShop.searchBook("98");
        t1.showDetails();
		//Second TextBook
		TextBook tb2 = new TextBook("987", " physics", "Shezan", 16.90, 9, 8);
        
        boolean insertBook7 = aiubBookShop.insertBook(tb2);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book t2 = aiubBookShop.searchBook("987");
        t2.showDetails();
		//Third
		TextBook tb3 = new TextBook("9876", " English", "uwu", 166.90, 56, 7);
        
        boolean insertBook8 = aiubBookShop.insertBook(tb3);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book t3 = aiubBookShop.searchBook("9876");
        t3.showDetails();
		//Fourth
			TextBook tb4 = new TextBook("98765", " Math", "Uraaa", 146.99, 70, 12);
        
        boolean insertBook9 = aiubBookShop.insertBook(tb4);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book t4 = aiubBookShop.searchBook("98765");
        t4.showDetails();
		//Fifth
		TextBook tb5 = new TextBook("987654", " Bio", "AUraaa", 146.99, 70, 12);
        
        boolean insertBook10 = aiubBookShop.insertBook(tb5);
        if(insertBook){
            System.out.println("Book Added Successfull");
        }
        else{
            System.out.println("Book Added Failed");
        }
        Book t5 = aiubBookShop.searchBook("987654");
        t5.showDetails();

        
    }   
}