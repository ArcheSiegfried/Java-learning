package practice26316;

public class Student extends Person{
	public int study_years;
	
	public Student() {
		super();
		this.study_years = 0;
	}
	
	public Student(String name,int y) {
		super(name);
		this.study_years = y;
	}
}
