public class BookShop{
    private String shopName;
    StoryBook [] storyBook = new StoryBook[100];
    TextBook [] textBook = new TextBook[100];
    BookShop(String shopName){
        this.shopName = shopName;
    }
    public void setShopName( String shopName){
        this.shopName = shopName;
    }
    public String getShopName(){ return this.shopName ; }
    public void insertStoryBook(StoryBook sb){
        boolean flag = false;
        for(int i =0; i<storyBook.length; i++){
            if(storyBook[i] == null){
                storyBook[i]=sb;
                flag = true;
                break;
            }
            if(flag == true){
                System.out.println("  Story books Added Successfully");
            }
            else{
                System.out.println(" Story Books Added Unsuccessful");
            }

        }
    }
    public void removeStoryBook( StoryBook sb){
        boolean flag = false;
        for(int i=0; i<storyBook.length; i++){
            if(storyBook[i] !=null){
                storyBook[i]=null;
                flag= true;
            }
            if(flag==true){
                System.out.println("Story Books removed successfully");
            }
            else{
                System.out.println(" Story Books Removed unsuccessfully");
            }
        }
    }
    public void insertTextBook(TextBook tb){
        boolean flag = false;
        for(int i =0; i < textBook.length; i++){
            if(textBook[i]==null){
                textBook[i]=tb;
                flag = true;
                break;
            }
        }
        if(flag==true){
            System.out.println("Text book added successfully");
        }
        else{
            System.out.println("Text book added unsuccessful");
        }
    }
    public void removeTextBook(TextBook tb){
        boolean flag = false;
        for(int i=0; i< textBook.length; i++){
            if(textBook[i]!=null){
                textBook=null;
                flag = true;
                break;
            }
        }
        if(flag==true){
            System.out.println("book removed successfully");
        }
        else {
            System.out.println("Book remove unsuccessfull");
        }
    }
    public void showAllDetails(){
        for (int i=0; i<storyBook.length; i++){
            if (storyBook[i] !=null){
     storyBook[i].showDetails();
            }
        }
    }

}