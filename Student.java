public class Student {
    private int id;
    private String name;
    private double cgpa;
    public void setId(int i) {
        id = i;
    }

    public void setName(String n) {
        name = n;
    }

    public void setCgpa(double cg) {
        cgpa = cg;
    }

   
    public int getId() {return id;}
    public String getName() { return name;}
     public double getCgpa() {return cgpa; }

    public static void main(String[] args) {
        
        Student s = new Student();


  
        s.setId(23537483);
        s.setName("Shezan");
        s.setCgpa(3.92);

       
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("CGPA: " + s.getCgpa());
    }
}
