public class BookShop implements BookShopOperations{
	private String name;
	Book listOfBooks[]=new Book[90000];


	public BookShop(String name){
		this.name=name;
	}
	public void setName(String name){
		this.name=name;
	}
	public String getName(){
		return name;
	}
	public boolean insertBook(Book tb){
		boolean flag=false;
		int i=0;
		for(;i<listOfBooks.length;i++){
    if(this.listOfBooks[i]==null){
flag=true;
break;
 }
}
if(flag==true){
this.listOfBooks[i]=tb;
}
else{
System.out.println("Text book section is full");

}
return flag;
	}
	public boolean removeBook(Book tb){
		boolean flag=false;
		int i=0;
		for(;i<this.listOfBooks.length;i++){
    if(this.listOfBooks[i]==tb){
flag=true;
break;
 }
}
if(flag==true){
this.listOfBooks[i]=null;
return flag;
}

else{
System.out.println("Book not found!");
return flag;
}

	}
	
	public Book searchBook(String isbn){
	boolean flag= false;
		int i=0;
		for(;i<this.listOfBooks.length;i++){
    if(listOfBooks[i].getIsbn()==isbn){
flag=true;
break;
 }
}
if(flag==true){
return listOfBooks[i];
}
else{
System.out.println("Book not found!");
return null;

}
	}
	public void showAllBooks(){
		for(int i=0;i<this.listOfBooks.length;i++){
			if(listOfBooks[i]==null){
				continue;
			}
			listOfBooks[i].showDetails();
			System.out.println();
		}
	}

}