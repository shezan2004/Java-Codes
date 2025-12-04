import java.lang.*;
 public class Start{
	 public static void main(String [] args)
	 {
		 StudentA Students[] = new StudentA[10];
		 StudentA b1 = new StudentA();
		b1.setName("Shezan");
		b1.setId(23537483);
		b1.setCgpa(3.93);
		StudentA b2 = new StudentA();
		b2.setName("Shifat");
		b2.setId(23537484);
		b2.setCgpa(3.9);
		StudentA b3 = new StudentA();
		b3.setName("Shifa");
		b3.setId(23537485);
		b3.setCgpa(3.4);
		Students[0]=b1;
		Students[2]=b3;
		Students[4]=b3;
		for(int i=0; i<Students.length; i++)
		{
			if(Students[i] != null)
			{
				System.out.println("------------------");
				System.out.println("Student["+i+"] Name : "+Students[i].getName());
				System.out.println("Boxes["+i+"] Width: "+Students[i].getId());
				System.out.println("Boxes["+i+"] Height: "+Students[i].getCgpa());
				System.out.println();
			}
			else
			{
				System.out.println("------------------");
				System.out.println("There is No Object in Students["+i+"]");
			}
	 }
 } }