package theoryclass13_16;

public abstract class abstractClass {
	int age;
	String name;
	
	public abstractClass(int age,String name) {
		this.name = name;
		this.age = age;
	}
	
	public abstractClass() {
		age = 0;
		name = "null";
		System.out.println("new!");
	}
	
	public void speak() {
		System.out.println("i am " + name + " , and " + age + "years old!");
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
