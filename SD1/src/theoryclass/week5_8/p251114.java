package theoryclass.week5_8;
import java.util.Arrays;

public class p251114 {


	public static void main(String[] args) {
		
		int[] ch = {5,2,7,5,9,7,1,4,5,2,3};
		int[] even = new int[11];
		int sum = 0;
		int i = 0;
		for (i = 0 ; i < ch.length ; i ++)
		{
			sum = sum + ch[i];
			if (ch[i] %2 == 0)
			{
				even[i] = ch[i];
			}
		}
		double avr = sum / 11;
		System.out.println(avr);
		System.out.println(Arrays.toString(even));
		

		for (int r = 0 ; r < ch.length ; r ++)
		{
			if (ch[r] > ch[r + 1])
			{
				System.out.println(ch[r]);
			}
			else
				ch[r] = 0;
		}
		
		for (int s = 0 ; s < ch.length ; s ++)
		{
			
		}
		
		
		


}
}
