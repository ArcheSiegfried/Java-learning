package practice26316;

public class Employee extends Person{
	public int salary;
	
	public Employee() {
		super();
		this.salary = 0;
	}
	
	public Employee(String name,int s) {
		super(name);
		this.salary = s;
	}
	
	public int getSalary() {
		return this.salary;
	}
}
