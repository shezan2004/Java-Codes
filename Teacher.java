public class Teacher {
    String name;
    String gender;
    int age;
    void setInfo(String n, String m,int a ){
        name= n;
        gender=m;
        age =a;
    }
    public void getName(String n){
        name = n;
    }
    public void displayInfo(){
        System.out.println("Name : "+ name);
        System.out.println("Name : "+ gender);
        System.out.println("Name : "+ age);
    }
   public static void main(String []args){
        Teacher teacher1 = new Teacher();
        teacher1.setInfo("Shezan","Male", 18);
    /* teacher1.name="Shezan";
     teacher1.gender="Male";
     teacher1.age=18; */
     teacher1.displayInfo();
     Teacher t2 = new Teacher();
     t2.setInfo("Ahoo","Male",18);
     /* t2.name= "Shez";
     t2.gender="Male";
     t2.age=18; */
     t2.displayInfo();
   }
}
