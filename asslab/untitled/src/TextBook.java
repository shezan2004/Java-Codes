public class TextBook extends Book{
    private int  standard;
    public TextBook(String isbn, String aurthorName , String bookTitle , double price, int availableQuantity, int standard){
        super(isbn,aurthorName, bookTitle,price, availableQuantity);
        this.standard =standard;
    }
    public void setStandard(int standard){
        this.standard = standard;
    }
    public int getStandard(){ return this.standard ;}
  public   void showDetails(){
        super.showDetails();
        System.out.println(" Standard : " + this.getStandard());
    }
}