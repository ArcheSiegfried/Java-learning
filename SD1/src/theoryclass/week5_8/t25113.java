package theoryclass.week5_8;
import java.util.Scanner;
import java.util.*;

public class t25113 {

	public static void main(String[] args) {
		
		 /*
		char[] ca = {'a','b','c','d','e'};//0 1 2 3 4
		 for (int i = 0;i < 5;i = i + 1)
		 {
			 if (i % 2 != 0) {
				 break;//continue 只跳出这一次i，回到for进行下一次的i；break 直接跳出for。
			 }
			 System.out.println(ca[i]);
		 }
		 */
		
		/*
		int i;
		int j;
		for (i= 100,j = 1; i > 0 ;i = i - j,j++)//多变量的for
		{
			System.out.println(i);
		}
		*/
		
		/*
		 for (i : chart) //冒号前面是序号变量，而冒号后面是需要遍历的集合，可以是数组表格。
		 */
		
		//创建数组： 1声明数组变量 2分配数组的存储空间/直接赋值
        
		int[] ch = {0,1,2,3,4};
        String[] ch2 = {"aaa","nnn"};
        System.out.println(ch[3]);
        
        Scanner sc = new Scanner(System.in);        
        int[] ch3 = new int[10];//为实际数组分配存储空间(10个int型的空间)
        for (int i = 0;i <= 9;i ++)
        {
        	int grade = sc.nextInt();
        	ch3[i] = grade;
        	System.out.println(i);
        }
        System.out.println(Arrays.toString(ch3));//必须用Arrays.toString(ch3)才能书橱列表的内容，否则println（ch3）只会输出列表本身;
        
		
		
	}

}
