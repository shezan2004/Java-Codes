import java.lang.*;
public class Em{
	private int id;
	private String name;
	public Em(){
		
	}
	public Em(int id, String name){
		this.id = id;
		this.name = name;
	}
	public void setId(int id){
		this.id = id;
	}
	public void setName(String name){
		this.name = name;
	}
	public int getId(){
		return this.id;
	}
	public String getName(){
		return this.name;
	}
	public void showEmployeeDetails(){
		System.out.println(" Employee Id : "+ this.getId());
		System.out.println(" Employee Name : " + this.getName());
	}
}