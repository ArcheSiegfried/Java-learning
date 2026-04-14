package theoryclass.week5_8;
import java.util.Scanner;
public class p25117 {

	public static void main(String[] args) {
    
	/*	
    System.out.println("year : ");
    Scanner sc = new Scanner(System.in);
    int yea = sc.nextInt();
    System.out.println("month : ");
    int mon = sc.nextInt();
    System.out.println("date : ");
    int dat = sc.nextInt();
    int pastD = 0;
    */
    
    /*
    if (mon <= 2)
    {
    	switch (mon)
    	{
    	case 1 :
    		pastD = dat;break;
    	case 2 :
    		pastD = 31 + dat;break;
    		
    	}
    }
    else // >= 2 
    {
    	if ((yea % 4 == 0) && (yea % 100 != 0) || (yea % 400 == 0)) // 闰年 2 = 29
    	{
    		switch (mon)
    		{
    		case 3 :
    			pastD = 60 + dat;break;
    		case 4 :
    			pastD = 91 + dat;break;
    		case 5 : 
    			pastD = 121 + dat;break;
    		case 6 :
    			pastD = 152 + dat;break;
    		case 7 : 
    			pastD = 182 + dat;break;
    		case 8 :
    			pastD = 213 + dat;break;
    		case 9 :
    			pastD = 244 + dat;break;
    		case 10 :
    			pastD = 274 + dat;break;
    		case 11 :
    			pastD = 305 + dat;break;
    		case 12 :
    			pastD = 335 + dat;break;
    		default :
    			break;
    		}
    	}
    	else  // 不是闰年，2 = 28
    	{
    		switch (mon)
    		{
    		case 3 :
    			pastD = 59 + dat;break;
    		case 4 :
    			pastD = 90 + dat;break;
    		case 5 : 
    			pastD = 120 + dat;break;
    		case 6 :
    			pastD = 151 + dat;break;
    		case 7 : 
    			pastD = 181 + dat;break;
    		case 8 :
    			pastD = 212 + dat;break;
    		case 9 :
    			pastD = 243 + dat;break;
    		case 10 :
    			pastD = 273 + dat;break;
    		case 11 :
    			pastD = 304 + dat;break;
    		case 12 :
    			pastD = 334 + dat;break;
    		default :
                break;
    		}
    		
    	}
    	
    }
    System.out.println(pastD);
    */
    
    
    
    
    
    /*
    switch (im)
    {
    case 4 :
    case 6 :
    case 9 :
    case 11 :
    	System.out.println("30");break;
    case 1 :
    case 3 : 
    case 5 : 
    case 7 :
    case 8 :
    case 10 : 
    case 12 :
    	System.out.println("31");break;
    case 2 : 
    	System.out.println("28");break;
    default :
    	System.out.println("not valuable");break;
    	}
    */
    
    /*
    if (im == 4 || im == 6 || im == 9|| im == 11)
    {
    	i = 30;
    	System.out.println(i);
    }
    else
    	if (!(im == 4 || im == 6 || im == 9|| im == 11) && !(im == 2))
    {
    	i = 31;
    	System.out.println(i);
    } 
    	else 
    	{
    		i = 28;
    		System.out.println(i);
    	}
    */

	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int mul = 0;
	if (a < b)
	{
	for (int i = a;i <= b;i ++)
	{
		mul = i * i ;
		System.out.println(mul);
	}
	}
	else 
		if (a > b)
		{
			for (int i = b;i <= a;i ++)
			{
				mul = i * i ;
				System.out.println(mul);
			}
		}
	
    
    
	}

}
