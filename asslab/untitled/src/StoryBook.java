public class StoryBook extends Book{
    private String catagory;
    public StoryBook(String isbn,String aurthorName, String bookTitle,  double price, int availableQuantity, String catagory){
        super(isbn ,aurthorName, bookTitle, price, availableQuantity );

        this.catagory = catagory;
    }
    public void setCatagory( String catagory){ this.catagory = catagory ;}
    public String getCatagory(){ return this.catagory;}
    public void showDetails(){
        super.showDetails();
        System.out.println("Catagory : " + this.getCatagory());
    }

}