package practice26316;

public class UndergraduateStudent extends Student{
	public String major;
	
	public UndergraduateStudent() {
		super();
		this.major = "nothing";
	}
	
	public UndergraduateStudent(String name,int y,String major) {
		super(name,y);
		this.major = major;
	}
	
	
}
