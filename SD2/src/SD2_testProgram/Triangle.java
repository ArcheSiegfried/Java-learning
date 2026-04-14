package SD2_testProgram;

public class Triangle extends Shape{
	public double a;
	public double b;
	public double c;
	
	public Triangle(double a,double b,double c) {
		this.a = a;
		this.b = b;
		this.c = c;
		
		if ((a+b>c && b+c >a && a+c >b) && (a>0 && b>0 && c>0)) {
			perimeter = a + b + c;
			double p = (a + b + c)/2;
			area = Math.sqrt(p*(p-a)*(p-b)*(p-c));
		}
		else
		{
			throw new IllegalArgumentException("its not a triangle!!");
		}
	}
	
	public boolean isRightAngled() {
		if ((a*a + b*b == c*c) || (a*a + c*c == b*b) || (b*b + c*c == a*a)) {
			return true;
		}
		else {	return false ;}
	}
}
