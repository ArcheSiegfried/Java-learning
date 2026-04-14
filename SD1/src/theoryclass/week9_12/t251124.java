package theoryclass.week9_12;
import java.util.Arrays;
import java.util.Scanner;

public class t251124 {
    int a;
    String b;
    
    public void student()
    {
    	System.out.println(a);
    	System.out.println(b);
    }

	public static void main(String[] args) {
		}
	
	
	public static int[] copyArray(int oldA[],int newA[])
	{
		newA = Arrays.copyOf(oldA, oldA.length);
		return newA;
	}
}
