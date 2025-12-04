public class BookShop{
	private String name;
	TextBook textBooks[]=new TextBook[100];
	StoryBook storyBooks[]=new StoryBook[100];
	
	public BookShop(String name){
		this.name=name;
	}
	public void setName(String name){
		this.name=name;
	}
	public String getName(){
		return name;
	}
	public boolean insertTextBook(TextBook tb){
		boolean flag=false;
		int i=0;
		for(;i<this.textBooks.length;i++){
    if(this.textBooks[i]==null){
flag=true;
break;
 }
}
if(flag==true){
this.textBooks[i]=tb;
}
else{
System.out.println("Text book section is full");

}
return flag;
	}
	public boolean removeTextBook(TextBook tb){
		boolean flag=false;
		int i=0;
		for(;i<this.textBooks.length;i++){
    if(this.textBooks[i]==tb){
flag=true;
break;
 }
}
if(flag==true){
this.textBooks[i]=null;
return flag;
}

else{
System.out.println("Book not found!");
return flag;
}

	}
	TextBook searchTextBook(String isbn){
	boolean flag= false;
		int i=0;
		for(;i<this.textBooks.length;i++){
    if(textBooks[i].getIsbn()==isbn){
flag=true;
break;
 }
}
if(flag==true){
return textBooks[i];
}
else{
System.out.println("Book not found!");
return null;

}
	}
	public void showAllTextBooks(){
		for(int i=0;i<this.textBooks.length;i++){
			if(textBooks[i]==null){
				continue;
			}
			textBooks[i].showDetails();
			System.out.println("Category: "+textBooks[i].getCategory());
			System.out.println();
		}
	}


//Story Book
public boolean insertStoryBook(StoryBook sb){
	boolean flag=false;
	int i=0;
	for(;i<this.storyBooks.length;i++){
if(this.storyBooks[i]==null){
flag=true;
break;
}
}
if(flag==true){
this.storyBooks[i]=sb;
}
else{
System.out.println("Text book section is full");

}
return flag;
}
public boolean removeStoryBook(StoryBook sb){
	boolean flag=false;
	int i=0;
	for(;i<this.storyBooks.length;i++){
if(this.storyBooks[i]==sb){
flag=true;
break;
}
}
if(flag==true){
this.storyBooks[i]=null;
return flag;
}

else{
System.out.println("Book not found!");
return flag;
}

}
StoryBook searchStoryBook(String isbn){
boolean flag= false;
	int i=0;
	for(;i<this.storyBooks.length;i++){
if(storyBooks[i].getIsbn()==isbn){
flag=true;
break;
}
}
if(flag==true){
return storyBooks[i];
}
else{
System.out.println("Book not found!");
return null;

}
}
public void showAllStoryBooks(){
	for(int i=0;i<this.storyBooks.length;i++){
		if(storyBooks[i]==null){
			continue;
		}
		storyBooks[i].showDetails();
		System.out.println("Standard: "+storyBooks[i].getStandard());
		System.out.println();
	}
}

}