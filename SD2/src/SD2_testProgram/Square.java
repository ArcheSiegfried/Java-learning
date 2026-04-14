package SD2_testProgram;

public class Square extends Shape{
	public double a;
	
	public Square(double a) {
		this.a =a ;
		
		if (a > 0) {
			perimeter = 4*a;
			area = a*a;
		}
		else {
			throw new IllegalArgumentException("radius need > 0");
		}
			
		}
	}

