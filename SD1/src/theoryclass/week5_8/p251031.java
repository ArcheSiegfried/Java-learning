package theoryclass.week5_8;
import java.util.Scanner;
public class p251031 {


	public static void main(String[] args) {
	/*Scanner sc = new Scanner(System.in);
		
	System.out.println("Name:");
    String name1 = sc.next();
    
    System.out.println("Height:");
    double height1 = sc.nextDouble();
    
    System.out.println("Siblings:");
    int sib1 = sc.nextInt();
    
    System.out.println(name1 + " " + height1 + " " + sib1);
    sc.close();*/
		
	/*Scanner sc = new Scanner(System.in);
	int temp = sc.nextInt();
	String weat = sc.next();
	if ((temp >= 10 && temp <= 50 && weat.equals("true")) || weat.equals("admin"))
	{
		System.out.println("1");
	}
	*/

	{
	Scanner sc = new Scanner(System.in);
	int year = sc.nextInt();
	int ans4 = year % 4;
	int ans100 = year % 100;
	int ans400 = year % 400;
	if ((ans4 == 0 && ans100 != 0) || ans400 == 0)
	{
		System.out.println("IT'S A leapyear");
	}
	else
		System.out.println("NOT A leapyear");
	}
}
}