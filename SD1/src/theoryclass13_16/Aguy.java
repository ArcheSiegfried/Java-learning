package theoryclass13_16;

public class Aguy extends abstractClass{
	String kind = "guy";
	
	public Aguy(int age,String name,String kind) {
		 super(age,name);
		 this.kind = kind;
	}
	
	public Aguy() {
		age = 0;
		name = "null";
		kind = "dog";
	}
	
	@Override
	public void speak() {
		System.out.println("i am a " + kind +" "+ name + ", and " + age + " years old!");
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}
		

}
