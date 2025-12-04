public class TextBook extends Book{
private String category;
public TextBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity,String category){
	super( isbn, bookTitle, authorName, price, availableQuantity);
	this.category=category;
}
public void setCategory(String category){
	this.category=category;
}
public String getCategory(){
	return category;
}
}