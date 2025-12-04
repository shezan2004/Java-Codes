import java.lang.*;
public class Employee {
    private int id;
    private String name;

    public Employee(){

    }

    public Employee(int id , String name){
        this.id = id;
        this.name = name;
    }

    public void setEmployeeId(int id){
        this.id = id;
    }
    public void setEmployeeName(String name){
        this.name = name;
    }

    public int getEmployeeId(){
        return this.id;
    }
    public String getEmployeeName(){
        return this.name;
    }

    public void showEmployeeInfo(){
        System.out.println("Employee Id:" + this.getEmployeeId());
        System.out.println("Employee Name:" + this.getEmployeeName());
    }
}