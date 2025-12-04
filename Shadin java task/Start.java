public class Start{
    public static void main(String args[]){
        TextBook T1=new TextBook("0001","Opekkha","Humayun Ahmed",300,10,"Novel");
        TextBook T2=new TextBook("0002","Anandopath","Mannan Hossen",120,7,"Novel");
        TextBook T3=new TextBook("0003","Bangla Sahitto","Unknown",200,8,"Short Story");
        TextBook T4=new TextBook("0004","KrishiShikkha","Abdul Kalam",170,9,"Farming");
        TextBook T5=new TextBook("0005","Bangladesh Studies","Biplob Hossen",180,12,"General Knowledge");
       TextBook textBooks[]=new TextBook[] {T1,T2,T3,T4,T5};

       
       
       // Story
    StoryBook S1=new StoryBook("0006","Horror Stories","Sanjay Kamble",400,100,10);
    StoryBook S2=new StoryBook("0007","Moral Stories","Rakesh Hassan",350,12,4);
    StoryBook S3=new StoryBook("0008","Short Stories","Akash Gupta",310,5,7);
    StoryBook S4=new StoryBook("0009",",Tregedy","Kalam Chowdhury",320,40,9);
    StoryBook S5=new StoryBook("0010","Native Stories","Rashedul Islam",500,30,10);
    StoryBook storyBooks[]=new StoryBook[]{S1,S2,S3,S4,S5};
    // Book Shop
BookShop B=new BookShop("........RIS Book House........");
for(int i=0;i<5;i++){
    B.insertTextBook(textBooks[i]);
    B.insertStoryBook(storyBooks[i]);
}
System.out.println("!!!!!!!!!!!!After Insert!!!!!!!!!!!!!");
B.showAllTextBooks();
B.showAllStoryBooks();
B.removeTextBook(T1);
B.removeStoryBook(S3);
System.out.println("!!!!!!!!!!!!After Removing!!!!!!!!!!!!!");
B.showAllTextBooks();
B.showAllStoryBooks();
    }
}