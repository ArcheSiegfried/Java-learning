import java.util.Scanner;
public class RegularShapeArea {

	public static void main(String[] args) {
    System.out.println("How many sides does the shape have (between 3 and 6)");
    Scanner sc = new Scanner(System.in);
    double slide = sc.nextDouble();//normally,the number of slide should be a integral.but in order to make sure if we entered a decimal,the program will tell us it's a invalid input,not just report error.This function will be achieved in followed lines.
    if (slide != (int)slide)
    {
    	System.out.println("The number of edges you entered is not a valid value!");
    	return;
    }

    if (slide >= 3 && slide <= 6)
    {
        System.out.println("How long is each side?");
        double slideLength = sc.nextDouble(); // we have read all parameters we need to calculate the area!
        double area;
        if (slide == 3)
        {
        	area = (Math.sqrt(3.0)/4)*(Math.pow(slideLength,2));
        }
        else
        	if (slide == 4)
        	{
        		area = Math.pow(slideLength, 2);
        	}
        	else
        		if (slide == 5)
        		{
        			area = (0.25*Math.sqrt(((5 + 2*Math.sqrt(5.0))*5)))*Math.pow(slideLength, 2);
        		}
        		else //slide == 6
        		{
        			area = ((3*Math.sqrt(3.0))/2)*Math.pow(slideLength, 2);
        		}
        if (slideLength == (int)slideLength)//as we make slide is a float(because we achieved the function at line7 describe.),if length is integral,make the length and slide in answer is not a decimal.
        {
        	System.out.println("The surface area of a shape with " + (int)slide + " sides, each of length " + (int)slideLength + ", is " + area);
        }
        else//as slide is also a float,if length is not a integral,keep it still be decimal.
        {
        	System.out.println("The surface area of a shape with " + (int)slide + " sides, each of length " + slideLength + ", is " + area);
        }
    }
    else//if someone entered a slides number is a not valid value like 'a' '9.4',execute this!
    {
    	System.out.println("The number of edges you entered is not a valid value!");
    	return;
    }
	}

}

