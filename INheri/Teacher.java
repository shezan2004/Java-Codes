import java.lang.*;
public class Teacher extends Person{
 private String qualification;
 public void setQualification(String Qualification){
	 this.Qualification = Qualification;
 }
 public String getQualification(){
	 return this.Qualification;
 }
 
void showDetails2(){
	System.out.println(" Name : "+ getName);
	System.out.println("Age : "+ getAge);
	System.out.println(" Qualifiction : "+ getQualification);
} 
}