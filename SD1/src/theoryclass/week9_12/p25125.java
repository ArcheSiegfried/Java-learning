package theoryclass.week9_12;
import java.util.Scanner;

public class p25125 {

	public static void main(String[] args) {
		//3 5
		Scanner sc = new Scanner(System.in);
		int grades[][] = new int[3][5];
		for (int i = 0 ; i < 3 ; i ++) {
			System.out.println("enter #" + (i+1));
			for (int j = 0 ; j < 5 ; j ++) {
				int grade = sc.nextInt();
				if (grade >= 0 && grade <= 100)
				{
					grades[i][j] = grade;
				}
				else
				{
					System.out.println("wrong!");
					j--;
				}
			}
			System.out.println("all #" + (i+1)+ "is" +calAll(grades[i]));
			System.out.println("avr #" + (i+1)+ "is" +calAv(grades[i]));
			ifPas(calAv(grades[i]));
		}
		}
	
	public static int calAll(int arr[]) {
		int sum = 0;
		for (int i = 0 ; i < arr.length; i ++) {
			sum += arr[i];
		}
		return sum;
	}
	public static double calAv(int arr[]) {
		int sum = 0;
		for (int i = 0; i < arr.length ; i++)
		{
			sum += arr[i];
		}
		return sum/5.0;
	}
	public static void ifPas(double avr) {
		if (avr >= 60) {
			System.out.println("pass!");
		}
		
		else {
			System.out.println("Fail!!");
		}
	}
}
