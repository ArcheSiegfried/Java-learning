package practice26316;

public class Staff extends Employee{
	String job_discription;
	
	public Staff() {}
	
	public Staff(String name,int s,String job) {
		super(name,s);
		this.job_discription = job;
	}
	
}
