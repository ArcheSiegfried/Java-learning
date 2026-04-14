import java.util.Scanner;
import java.util.ArrayList;
public class CatRecogniser {

	public static void main(String[] args) {
		
	System.out.println("Welcome to the Cat Recognizer!\nHow many cats do you have?");
	Scanner sc = new Scanner(System.in);
	
	int num = sc.nextInt();
	sc.nextLine(); //Consuming line breaks
	String[] names = new String[num];
	String[] hairTypes = new String[num];
	int[] ages = new int[num];
	ArrayList<Integer> catsAfterHairCheck = new ArrayList<>();  // use dynamic arraylist to store cats' name which are after check.
	ArrayList<Integer> catsAfterAgeCheck = new ArrayList<>();

	for (int i = 0 ; i < num ; i ++) //reading the data
	{
		System.out.println("Please enter the name of cat #" + "" +(i+1) + ":");
		names[i] = sc.nextLine();
		System.out.println("Does "+ names[i] + " has 'long' or 'short' hair?");
		hairTypes[i] = sc.nextLine();
		System.out.println("How old is " + names[i] + "?");
		ages[i] = sc.nextInt();
		sc.nextLine(); //Consuming line breaks 
	}
	
	while (true) //setup a outer loop.
	{
		System.out.println("Do you wish to identify a cat?");
		String input = sc.nextLine();
		if (input.equals("no"))   //ask the user
		{
			System.out.println("Thanks for using Cat Recogniser! Goodbye.");
			break;
		}
		
		if (input.equals("yes"))
		{
			System.out.println("Does it has 'long' or 'short' hair?");  // read the hairtype
			String hairTypestd = sc.nextLine();
			for (int j = 0 ; j < hairTypes.length ; j ++)
			{
				if (hairTypes[j].equals(hairTypestd))
				{
					catsAfterHairCheck.add(j);// original numb j ,eg : catsAfterHairCheck = {3,6,7,8}
				}
			}
			
			System.out.println("Is it 'old' or 'young'?");   // read the ages
			String agesStd = sc.nextLine();
			if (agesStd.equals("young"))
			{
			    for (int k = 0 ; k < catsAfterHairCheck.size() ; k ++)
			        {
				    if (ages[catsAfterHairCheck.get(k)] < 10) // young ,after hair check,check the ages after the first check.
				    {
					    catsAfterAgeCheck.add(catsAfterHairCheck.get(k));// not original numb k eg :  catsAfterAgeCheck{3.6}
				    }
			}
			}
			else
				if (agesStd.equals("old"))
				{
					for (int m = 0 ; m < catsAfterHairCheck.size() ; m ++)
			            {
				            if (ages[catsAfterHairCheck.get(m)] >= 10) // old
				            { catsAfterAgeCheck.add(catsAfterHairCheck.get(m));}//  not original numb ；eg :  catsAfterAgeCheck{3.6}
			            }
	            }
			System.out.println("The following catsmeet this criteria:");
			for (int n = 0 ; n < catsAfterAgeCheck.size() ; n ++)
			{
				System.out.println(" - " + names[catsAfterAgeCheck.get(n)] + ", who is " + ages[catsAfterAgeCheck.get(n)]);
			}
	    }
	}
	sc.close();
}
}
