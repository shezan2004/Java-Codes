public class FullTimeEmployee extends Employee{
    private double salary;

    public FullTimeEmployee(){

    }

    public FullTimeEmployee(int id , String name , double salary){
        super(id , name);
        this.salary = salary;
    }
    
    public double getFullTimeEmployeeSalary(){
        return this.salary;
    }
    public void setFullTimeEmployeeSalary(double salary){
        this.salary = salary;
    }
    public void yearlySalary(){
         System.out.println("Full Time Employee Yearly Salary:" +this.getFullTimeEmployeeSalary()*12);;
    }
    public void showFullTimeEmployee(){
        System.out.println("Full Time Employee Name:" + this.getEmployeeName());
        System.out.println("Full Time Employee Id:" + this.getEmployeeId());
        System.out.println("Full Time Employee Salary:" + this.getFullTimeEmployeeSalary());
    }
    
}
