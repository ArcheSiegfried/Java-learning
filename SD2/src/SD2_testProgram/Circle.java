package SD2_testProgram;

public class Circle extends Shape {
	double radius;
	
	public Circle(double radius){
		if (radius > 0) {
			this.perimeter = radius*6.28;
			this.area = radius*radius*3.14;
		}
		else {
			throw new IllegalArgumentException("radius need > 0");
		}
	}
}
