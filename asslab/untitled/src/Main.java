public class Main{
    public static void main ( String[] args){
//        StoryBook s1 = new StoryBook("345666","shezan", "Urra", 45.99, 10, "War");
//        s1.addQuantity(3);
//        s1.showDetails();
//        TextBook t1 = new TextBook("34563", "BOOM", "Physics", 34.99, 34, 6);
//        t1.showDetails();
//    }
        StoryBook S1=new StoryBook("0006","Horror Stories","Sanjay Kamble",400,100,"f");
        StoryBook S2=new StoryBook("0007","Moral Stories","Rakesh Hassan",350,12,"f");
        StoryBook S3=new StoryBook("0008","Short Stories","Akash Gupta",310,5,"f");
        StoryBook S4=new StoryBook("0009",",Tregedy","Kalam Chowdhury",320,40,"f");
        StoryBook S5=new StoryBook("0010","Native Stories","Rashedul Islam",500,30,"G");
        StoryBook storyBooks[]=new StoryBook[]{S1,S2,S3,S4,S5};
        TextBook T1=new TextBook("0001","Opekkha","Humayun Ahmed",300,10,10);
        TextBook T2=new TextBook("0002","Anandopath","Mannan Hossen",120,7,10);
        TextBook T3=new TextBook("0003","Bangla Sahitto","Unknown",200,8,10);
        TextBook T4=new TextBook("0004","KrishiShikkha","Abdul Kalam",170,9,10);
        TextBook T5=new TextBook("0005","Bangladesh Studies","Biplob Hossen",180,12,10);
        TextBook textBooks[]=new TextBook[] {T1,T2,T3,T4,T5};
        BookShop B = new BookShop ("HEllO ");
        for(int i =0; i<5; i++){
            B.insertStoryBook(storyBooks[i]);
            B.insertTextBook(textBooks[i]);
        }
        System.out.println("!!!!!!!!!!!!After Insert!!!!!!!!!!!!!");
        B.showAllDetails();
        B.showAllDetails();

    }}