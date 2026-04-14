package theoryclass13_16;

public class animal {
	
	public static int count = 0;
	public int age;
	public String size;
	
	public animal() { // no parameter
		age = 0;
		size = "middle";
	}
	
	public animal(int age,String size) { // all parameter
		this.age = age;
		this.size = size;
	}
	
	public void move() {
		System.out.println("i can movvveeeeee!!!");
	}
	
	public static void resetCount() {
		count = 0;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}
	
	

}
