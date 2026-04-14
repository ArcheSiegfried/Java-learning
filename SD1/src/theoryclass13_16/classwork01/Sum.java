package theoryclass13_16.classwork01;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Sum {
	int a;
	int b;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = readInt(sc);
		int b = readInt(sc);
		System.out.println(a + b);		
	}
	
	public static int readInt(Scanner sc) {
		while (true) {
			try {
				System.out.println("enter a integer");
				return sc.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("enter again! last input is wrong!" + e);
				sc.next();
			}
		}
		
	}

}
