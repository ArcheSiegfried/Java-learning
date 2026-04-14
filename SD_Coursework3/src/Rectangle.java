
public class Rectangle {
	public double width;
	public double height;
	
	public Rectangle() { //no-args constructor
		width = 1;
		height = 1;
	}
	
	public Rectangle(double width,double height) { //parameterized constructor
		this.height = height;
		this.width = width;
	}
	
	public double getArea() {
		return height*width;
	}
	
	public double getPerimeter() {
		return (height*2+width*2);
	}
	
	public static double findBoundingRectangleArea(Rectangle r1,Rectangle r2) { // the minimum bounding rectangle's height and width is the maximum height and maximum width of each rectangle.
		double maxHeight = Math.max(r1.height, r2.height);
		double maxWidth = Math.max(r1.width,r2.width);
		return maxWidth * maxHeight;
	}
}
