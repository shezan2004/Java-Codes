public class Person {
    private String name;
    private int age;
    private double weight;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void displayPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight + " kg");
    }

    public static void main(String[] args) {
        Person person = new Person();
        person.setName("John Doe");
        person.setAge(25);
        person.setWeight(70.5);

        person.displayPersonInfo();

        person.setName("Jane Doe");
        person.setAge(30);
        person.setWeight(65.0);

        System.out.println("\nUpdated Person Information:");
        person.displayPersonInfo();
    }
}
