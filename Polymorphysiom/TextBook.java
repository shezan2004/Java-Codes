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
            System.out.println("Standard can't be negative");
        }
    }

    public void setStandard(int standard){
        if(standard >= 0){
            this.standard = standard;
        }else{
            System.out.println("Standard can't be negative");
        }
    }
    public int getStandard(){
        return this.standard;
    }

    public void showDetails(){
        super.showDetails();
        System.out.println("Book Standard:" + this.getStandard());
    }
        
}
