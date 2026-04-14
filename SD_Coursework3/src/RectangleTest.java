public class RectangleTest {

	public static void main(String[] args) {
		Rectangle r1 = new Rectangle(4,40);
		Rectangle r2 = new Rectangle(3.5,35.9);
		System.out.println("The width of r1 is " + r1.width + ", and the height of r1 is " + r1.height + ", area is " + r1.getArea() + ", perimeter is " + r1.getPerimeter()); 
		System.out.println("The width of r2 is " + r2.width + ", and the height of r2 is " + r2.height + ", area is " + r2.getArea() + ", perimeter is " + r2.getPerimeter());
		System.out.println("The minimum bounding rectangle area is " + Rectangle.findBoundingRectangleArea(r1,r2));
	}

}
