public class PartTimeEmployee extends Employee{
    private double paymentPerHour;
    public PartTimeEmployee(){
        
    }

    public PartTimeEmployee(int id , String name , double paymentPerHour){
        super(id , name);
        this.paymentPerHour = paymentPerHour;
    }

    public void setPaymentPerHour(double paymentPerHour){
        this.paymentPerHour = paymentPerHour;
    }

    public double getPaymentPerHour(){
        return this.paymentPerHour;
    }

    public void dailyIncome(int hour){
        System.out.println("Daily Income : " + this.getPaymentPerHour()*hour); 
    }

    public void showPartTimeEmployee(){
		this.showEmployeeInfo();
		System.out.println("Payment pere hour : " + this.getPaymentPerHour());
        /*System.out.println("Part Time Employee Name:" + this.getEmployeeName());
        System.out.println("Part Time Employee Id:" + this.getEmployeeId()); */
		
       
    }
}
