package theoryclass13_16;

public class t251222 {
	public static void main(String[] args) {
		rectangle r1 = new rectangle();
		geometricObj g1 = new rectangle();
		useObj(g1);
		if (g1 instanceof rectangle) {
			System.out.println("ooooo");
		}
	}
	
	public static void useObj(geometricObj g0) {
		g0.speak();
	}

}
