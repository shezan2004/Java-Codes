public class Book {
    private String isbn;
    private String bookTitle;
    private String aurthorName;
    private double price;
    private int availableQuantity;
    public Book( String isbn,  String aurthorName ,String bookTitle, double price, int availableQuantity){
        this.isbn = isbn;
        this.bookTitle = bookTitle;
        this.aurthorName= aurthorName;

        if( price>0 ){
            this.price =price;
        }
        else{
            System.out.println("Price can't be negetive ;");
        }
        if(availableQuantity>0){
            this.availableQuantity = this.availableQuantity+ availableQuantity;
        }
        else {
            System.out.println("Quantity can't be positive");
        }
    }
    public void setIsbn( String isbn){ this.isbn = isbn ;}
    public void setBookTitle(String bookTitle){ this.bookTitle = bookTitle ;}
    public  void setAurthorName(String aurthorName){ this.aurthorName= aurthorName;}

    public void setPrice(double price){ this.price =price;}
    public  void setAvailableQuantity(int availableQuantity) {
        if (availableQuantity > 0) {
            this.availableQuantity =  availableQuantity;
        }
        else{
            System.out.println("negative can't be taken");
        }
    }

    public String getIsbn() {return this.isbn;}
    public String getBookTitle(){ return this.bookTitle ;}
    public String getAurthorName() { return this.aurthorName;}
    public double getPrice(){ return  this.price ;}
    public int getAvailableQuantity(){ return this.availableQuantity ;}
   public void addQuantity( int amount){
        if(amount> 0){
            this.availableQuantity = this.availableQuantity + amount;
        }
        else{
            System.out.println(" negative amount can't be taken");
        }
  }
   public void  sellQuantity(int amount){
        if(amount>0){this.availableQuantity -= amount;}
        else{
            System.out.println("Quantities not available");
        }
   }
   public void showDetails(){
        System.out.println("ISBN : " + this.getIsbn());
       System.out.println("Book Title : " +this.getBookTitle());
       System.out.println(" Aurthor Name : " +this.getAurthorName());
       System.out.println("Price : " + this.getPrice());
       System.out.println("Available Quantity : " +this.getAvailableQuantity());
   }
}

