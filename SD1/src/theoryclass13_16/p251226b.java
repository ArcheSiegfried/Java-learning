package theoryclass13_16;

public class p251226b {
	public static void main(String[] args) {
		Circle2D cir1 = new Circle2D(0,0,4);
		Circle2D cir2 = new Circle2D(70,0,10);
		
		if (cir1.contains(10,10)) {
			System.out.println("this point is in the circle!");
		}
		if (cir1.contains(cir2)) {
			System.out.println("this circle is in the circle!");
		}
		if (cir1.overlaps(cir2)) {
			System.out.println("this circle is out the circle!");
		}
	}

}