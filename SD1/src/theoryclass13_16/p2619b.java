package theoryclass13_16;
import java.util.*;

public class p2619b {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("you ji wei");
		int time = sc.nextInt();
		int[] number = new int[time];
		int ans = 0;
		for (int j = 0 ; j < time ; j ++) {
			System.out.println("enter the " + (j + 1) + " position, from left to right");
			number[j] = sc.nextInt();
			ans = ans * 10 + number[j];
		}
		
		System.out.println(ans);
		//if ()
		}
	}


