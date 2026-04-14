package theoryclass.week1_4;

import java.util.Scanner;

public class t251020 {

	final int E = 3;

	public static void main(String[] args) {
		String h = "abcd";
		int a = 1;
		String name = h.toUpperCase();
		System.out.println(name.toLowerCase());
		System.out.println("" + a);

		String x, y;
		Scanner sc = new Scanner(System.in);
		// x = sc.next();
		// y = sc.next();
		// System.out.println(x);
		String m = sc.next();
		System.out.println(m);

		if (m.equalsIgnoreCase("bianzr")) //&& and , || or , ! not
		{
			System.out.println("yes");
		} 
		
		else 
		{
			if (m.equals("bianXian"))
			{
				System.out.println("ohno");
			}
			else 
				{
				System.out.println("no");
				}
		}
		
		

	}

}
