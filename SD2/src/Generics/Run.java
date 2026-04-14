package Generics;
import java.lang.*;

public class Run {
	public static void main(String[] args) {
		Pair p1 = new Pair(100,"i");
		p1.show();
		System.out.println(max("a","b"));
	}
	
public static <T extends Comparable<T>> T max(T a, T b){
	return a.compareTo(b) > 0? a : b;
}
}
	