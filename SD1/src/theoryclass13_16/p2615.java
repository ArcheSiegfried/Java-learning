package theoryclass13_16;

public class p2615 {
	private double radius;

	public static void main(String[] args) {
		p2615 demo= new p2615();
	    demo.setRadius(5);
		
	}
	
	public void setRadius(double newRadius) 
		throws IllegalArgumentException {
			if (newRadius >= 0 )
				radius = newRadius;
			else
				throw new IllegalArgumentException(
						"Radius cannot be negative!");
		}
	}


