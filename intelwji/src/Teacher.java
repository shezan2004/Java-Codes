public class Teacher {
    private String name;
    private String gender;
    private int id;
    //Default constuctor
    Teacher(){
        System.out.println("now value");
    }

    Teacher(String n, String g, int i){
        name=n;
        gender=g;      //peramitarise constractor
        id=i;
    }
    void displayInfo(){
        System.out.println("Name : " + name);
        System.out.println("Gender: "+ gender);
        System.out.println("Id : "+id);
    }
    public static void main(String [] args){
        Teacher teacher1 = new Teacher("Shezan", "male",4558576);
        teacher1.displayInfo();
        Teacher teacher2 = new Teacher("Toxic", "Bisexual", 578659);
        teacher2.displayInfo();
        Teacher teacher3= new Teacher();
        teacher3.displayInfo();
        MultiplicationTable.multiTable(6);
    }
}
