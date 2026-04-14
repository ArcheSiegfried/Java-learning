package SD2_testProgram;
import java.util.ArrayList;

public class Run {

	public static void main(String[] args) {
		ArrayList<Shape> shapes = new ArrayList<Shape>();
		
		shapes.add(new Circle(1));                // circles are constructed by providing the length of the radius to the constructor
		shapes.add(new Square(2.5));              // squares are constructed by providing the side length to the constructor
		shapes.add(new Rectangle(2, 3.5));        // rectangles are constructed by providing the length of two of its sides to the constructor
		shapes.add(new Triangle(1.8, 2.4, 3.55)); // triangles are constructed by providing the lengths of its three sides to the constructor
		shapes.add(new Circle(4.5));
		shapes.add(new Square(5));
		shapes.add(new Rectangle(2, 2));
		shapes.add(new Triangle(3, 4, 5));
		shapes.add(new Triangle(5, 12, 13));
		shapes.add(new Triangle(8, 8, 8));
		shapes.add(new Square(8));

		double total_area = 0;
		double total_perimeter = 0;
		for(Shape shape : shapes) {
		    total_area += shape.area();
		    total_perimeter += shape.perimeter();
		}
		System.out.println("Total area of the shapes in the list is " + total_area + ".");
		System.out.println("Total perimeter of the shapes in the list is " + total_perimeter + ".");
		
		Triangle t1 = new Triangle(12,13,5);
		if (t1.isRightAngled()) {
			System.out.println("yes");
			}	
		else {
			System.out.println("no!");
		}
	}

}
