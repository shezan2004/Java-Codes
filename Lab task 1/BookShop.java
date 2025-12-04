import java.lang.*;

public class BookShop {
   private String shopName;
   
   private TextBook[] textBook = new TextBook[100];
   private StoryBook[] storyBook = new StoryBook[100];

   public BookShop(){

   }
   public BookShop(String shopName){
    this.shopName = shopName;
   }
   
   public void setShopName(String shopName){
    this.shopName = shopName;
   }
   public String getShopName(){
    return this.shopName;
   }

   public void insertStoryBook(StoryBook sb){
      boolean flag = false;
      for(int i = 0; i < storyBook.length; i++){
        if(storyBook[i] == null){
            storyBook[i] = sb;
            flag = true;
            break;
        }
      }
      if(flag == true){
        System.out.println("Story Book Added Successfull");
      }
      else{
        System.out.println("Story Book added unsuccessfull");
        System.out.println("Book Shop is full for Story Book");
      }
   }

   public void removeStoryBook(StoryBook sb){
      boolean flag = false;

      for(int i = 0; i < storyBook.length; i++){
        if(storyBook[i].equals(sb)){
           flag = true;
           storyBook[i] = null;
           break;
        }
      }
      if(flag == true){
        System.out.println("Book Removed");
      }
      else{
        System.out.println("Book is not not found");
      }
   }

   public void showAllStoryBook(){
     for(int i = 0; i < storyBook.length; i++){
        if(storyBook[i] != null){
            storyBook[i].showDetails();
        }
     }
   }

}