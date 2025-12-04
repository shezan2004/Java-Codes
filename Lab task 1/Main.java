import java.lang.*;

public class Main {
  public static void main(String[] args) {
    
    StoryBook sb1 = new StoryBook("756845", "ULLA", "SHEZAN", 499.99, 10, "Friction");
    sb1.showDetails();
    sb1.addQuantity(2);
	sb1.sellQuantity(5);
    sb1.showDetails();
	StoryBook sb2 = new StoryBook("75667", "Fraiming", "Boom", 40.99, 14, "Imaginery");
    sb2.showDetails();
    sb2.addQuantity(9);
	sb2.sellQuantity(5);
    sb2.showDetails();
	StoryBook sb3 = new StoryBook("756679", "Training", "Boom", 409.99, 19, "Motivation");
    sb3.showDetails();
    sb3.addQuantity(8);
	sb3.sellQuantity(8);
    sb3.showDetails();
	StoryBook sb4 = new StoryBook("756679", "BHUUT", "Ahem", 809.99, 9, "Horror");
    sb4.showDetails();
    sb4.addQuantity(8);
	sb4.sellQuantity(8);
    sb4.showDetails();
	StoryBook sb5 = new StoryBook("756679", "TUTUT", "TUTUL", 809.99, 9, "Horror");
    sb5.showDetails();
    sb5.addQuantity(8);
	sb5.sellQuantity(8);
    sb5.showDetails();
	
	
	 TextBook tb1 = new TextBook("4567", " ENERGY", "Ummed", 99.99, 80, 57);
    tb1.showDetails();
    tb1.addQuantity(9);
	tb1.sellQuantity(4);
    tb1.showDetails();
	 TextBook tb2 = new TextBook("4567", "English", "LIAN", 99.99, 80, 57);
    tb2.showDetails();
    tb2.addQuantity(5);
	tb2.sellQuantity(7);
    tb2.showDetails();
	 TextBook tb3 = new TextBook("9876", " English", "uwu", 166.90, 56, 7);
    tb3.showDetails();
    tb3.addQuantity(5);
	tb3.sellQuantity(7);
    tb3.showDetails();
	TextBook tb4 = new TextBook("98765", " Math", "Uraaa", 146.99, 70, 12);
    tb4.showDetails();
    tb4.addQuantity(5);
	tb4.sellQuantity(7);
    tb4.showDetails();
	TextBook tb5 = new TextBook("987654", " Bio", "AUraaa", 146.99, 70, 12);
    tb5.showDetails();
    tb5.addQuantity(5);
	tb5.sellQuantity(7);
    tb5.showDetails();
	
	
    

  }
}