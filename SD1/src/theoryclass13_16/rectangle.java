package theoryclass13_16;

public class rectangle extends geometricObj{
	public String name;
	/*
	public int length;
	public int width;
	public String name;
	*/
	
	@Override
	public void speak() {
		System.out.println("i am a rectangle!");
	}
	
	public rectangle(int length,int width) {
		setLength(length);
		setWidth(width);
	}
	
	public rectangle() {
		setLength(0);
		setWidth(0);
	}
	
	public rectangle(int length,int width,String name) {
		this(length,width);
	}
	
	public int getArea() {
		return length * width ;
	}
	
	public void setLength(int length)
	{
		this.length = length;
	}
	
	public void setWidth(int width) {
		this.width = width;
	}
	
	public int getLength() {
		return length;
	}
	
	public int getWidth() {
		return width;
	}
	
	public void showInfo() {
		System.out.println(length);
		System.out.println(width);
	}
	
	@Override
	public void print() {
		System.out.println(width + 1);
	}
	
	protected void say() {
		System.out.println("111111");
	}
	
	
}
