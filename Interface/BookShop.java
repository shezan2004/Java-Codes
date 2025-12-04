public class BookShop implements BookShopOperations {
    private String name;

    private Book listOfBook[] = new Book[100];

    public BookShop(){

    }
    public BookShop(String name){
        this.name = name;
    }

    public boolean insertBook(Book b){
       for(int i = 0; i < this.listOfBook.length; i++){
          if(this.listOfBook[i] == null){
             this.listOfBook[i] = b;
             return true;
          }
       }
      return false;
    }

    public boolean removeBook(Book b){
        for(int i = 0; i < this.listOfBook.length; i++){
            if(this.listOfBook[i].equals(b)){
                this.listOfBook[i] = null;
                return true;
            }
        }

    return false;
    }

    public Book searchBook(String isbn){
        for(int i = 0; i < this.listOfBook.length; i++){
           if(this.listOfBook[i] != null){
              if(this.listOfBook[i].isbn.equals(isbn)){
                
                 return this.listOfBook[i];
              }
           }
        }
     Book b = new StoryBook(isbn , "Not Found" , "Not Found" , 0.00 , 0 , "Not Found");
     return b;
    }

    public void showAllBook(){
       System.out.println("------------All Books Of BookShop------------");

       for(int i = 0; i < this.listOfBook.length; i++){
          if(this.listOfBook[i] != null){
             listOfBook[i].showDetails();
          }
       }
    }
    
}
