import java.lang.*;
public class Person{
	 private String name;
	private int age;
	public void setName(String name){
		this.name=name;
	}
	public void setAge(int age){
		this.age=age;
	}
	public String getName(){
		return this.name;
	}
	public int getAge(){
		return this.age;
	}
	void showDetails(){
		System.out.println("Name : "+getName);
		System.out.println("Age : "+getAge);
	}
}