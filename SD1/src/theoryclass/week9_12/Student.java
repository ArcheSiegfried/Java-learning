package theoryclass.week9_12;

public class Student {
	public String id ;
	public int age ;
	
	public void showinfo()
	{
		System.out.println(id);
		System.out.println("" + age);
	}
	
	public static void main(String[] Args) {
		Student s1 = new Student();
		s1.age = 10;
		s1.id = "123";
		 //Student s2 = new Student("234" , 11);
		
	}
	

}
