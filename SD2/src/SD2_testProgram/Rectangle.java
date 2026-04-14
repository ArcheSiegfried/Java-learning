package SD2_testProgram;

public class Rectangle extends Shape{
	double a;
	double b;
	
	public Rectangle(double a,double b) {
		this.a = a;
		this.b = b;
		
		if (a > 0 && b > 0) {
			perimeter = 2*a + 2*b;
			area = a*b;
		}
		else {
			throw new IllegalArgumentException("both sides need > 0");
		}
		
	}
	
}
