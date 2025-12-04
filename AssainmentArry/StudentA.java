import java.lang.*;

public class StudentA
{
	
	private String name ;
	private double id;
	private double cgpa;
	
	public void setName(String n)
	{
		name=n;
	}
	public void setId(double i)
	{
		id=i;
	}
	public void setCgpa(double c)
	{
		cgpa=c;
	}
	
	public String getName(){return name;}
	public double getId(){return id;}
	public double getCgpa(){return cgpa;}	
}