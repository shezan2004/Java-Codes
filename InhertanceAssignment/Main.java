import java.lang.*;
public class Main {
    public static void main(String[] args) {
        FullTimeEmployee F1 = new FullTimeEmployee(123 , "Peter" , 20000);
        F1.showFullTimeEmployee();
		F1.yearlySalary();

        PartTimeEmployee P1 = new PartTimeEmployee();
        P1.setEmployeeId(456);
        P1.setEmployeeName("Jhon");
		P1.setPaymentPerHour(24.56);
		P1.showPartTimeEmployee();
		P1.dailyIncome(8)
        ;

    }
}