package theoryclass13_16;
import java.util.Scanner;

public class p251212 {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			rectangle rc = new rectangle();
			System.out.println("enter the length");
			rc.setLength(sc.nextInt());
			System.out.println("enter the width");
			rc.setWidth(sc.nextInt());
			rc.showInfo();
			System.out.println(rc.getArea());
			
			
		}
		


	}


