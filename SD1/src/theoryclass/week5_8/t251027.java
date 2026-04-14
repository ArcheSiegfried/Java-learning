package theoryclass.week5_8;

import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;
import java.util.Date;

public class t251027 {

	public static void main(String[] args) {
		
		/*
		char i;
		for (i='(';i<='z';i++)
		{
			System.out.println((int)i + " " + i);
		}
		//键盘上的按键都对应一个ASCII码，char就是整数！！
		*/
		
		int line;
		int j;
		for (line = 1;line <= 4;line++)
		{
			for (j = 0;j < line;j++)
			{
			System.err.print("*");
			}
			System.err.println("\n");
			j = 0;
		}
		
		/* 疯狗日期输出
		 int a = ThreadLocalRandom.current().nextInt(3); 
		 boolean Cond = true; 
		 a = Cond? 10 : 100; 
		 System.out.println(a); 
		 String strA = "" + a;
		 int intA = Integer.valueOf(a);
		 System.out.println((new Date()).toLocaleString());
		 */

		/*
		int line = 1;
		int number_of_0= 1;
		while (line < 6) {
			while (number_of_0 < line + 1) {
				System.out.print("0");
				number_of_0++;
			}
			System.out.println("\n");
			line++;
			number_of_0 = 1;
		}
		*/

		/*
		 * Scanner sc = new Scanner(System.in); String b = sc.next(); switch
		 * (b.toUpperCase()) { case "A": case "B": System.out.println(b); break;
		 * default: System.out.println(0); }
		 */
	}

}
