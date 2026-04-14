package theoryclass13_16;

public class Circle2D {
	public double x;
	public double y;
	public double radius;
	
	public Circle2D() {
		x = 0;
		y = 0;
		radius = 1;
	}
	
	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public double getRadius() {
		return radius;
	}
	
	public Circle2D(double x,double y,double radius) {
		this.x = x;
		this.y = y;
		this.radius = radius;
	}

	public double getArea(double radius) {
		return (radius*radius*3.14);
	}
	
	public double getPerimeter(double radius) {
		return (radius*2*3.14);
	}
	
	public boolean contains(double x,double y) {
		if ( (this.x - x)*(this.x - x)+(this.y - y)*(this.y - y) < radius*radius) {
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public boolean contains(Circle2D cir) {
		if (radius < cir.radius) {
			if (Math.sqrt(((this.x - cir.x)*(this.x - cir.x)+(this.y - cir.y)*(this.y - cir.y))) + radius < cir.radius) {
				return true;
			}
			else
			{
				return false;
			}
		}
		else
			if (radius == cir.radius) {
				if ((x == cir.x) && (y == cir.y)) {
					return true;
				}
				else
				{
					return false;
				}
			}
			else {
				if (Math.sqrt(((this.x - cir.x)*(this.x - cir.x)+(this.y - cir.y)*(this.y - cir.y))) + cir.radius < radius) {
					return true;
				}
				else
				{
					return false;
				}
		}
	}
	
	//public boolean overlaps
	public boolean overlaps(Circle2D cir) {
		if (Math.sqrt(((this.x - cir.x)*(this.x - cir.x)+(this.y - cir.y)*(this.y - cir.y))) > radius + cir.radius){
			return true;
		}
		else
		{
			return false;
		}
	}

	
	
	
}
