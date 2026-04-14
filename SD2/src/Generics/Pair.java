package Generics;

public class Pair<A,B> {
	private A x;
	private B y;
	
	public Pair(A x,B y) {
		this.x = x;
		this.y = y;
	}
	
	public void setFirst(A value_a) {
		this.x = value_a;
	}
	
	public void setSnd(B value_b) {
		this.y = value_b;
	}
	
	public void show() {
		System.out.print(x+ " ");
		System.out.print(y);
	}

}
