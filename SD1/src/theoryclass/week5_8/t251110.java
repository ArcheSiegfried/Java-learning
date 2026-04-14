package theoryclass.week5_8;

import java.util.Arrays;
import java.util.Scanner;

public class t251110 {
	
	static int[][] arr0 = new int[2][2];  //arr0 被定义为静态的全局变量，是一个类
	static int j = 0;
	
	public static void subprogram01()
	{
		int g = 0;
		arr0 [0][0] = 2;
		arr0 [1][1] = 1;
	}
	
	public static void subprogram02()
	{
		for (int i = 0; i < 2; i ++)
		{
		System.out.println(arr0[i][i]);
		}
	}
	
	public static void input()
	{
		Scanner sc = new Scanner(System.in);
		int A = sc.nextInt();
		int B = sc.nextInt();
		for (int i = 0 ; i < 2 ; i ++ )
		{
			//judge(A,B);
		}
	}
	
	public static void judge()
	{
		
	}

	public static void main(String[] args) 
	    {
		//arr0 不冲突,也就是arr0 是一个局部变量，作用域只在自己程序内部.
		subprogram01();
		subprogram02();
		
		
		
		/*
		int[] input = {1,2,3,4,5};
		int[] output = new int[input.length - 1];
		for (int i = 0 ; i < input.length - 1 ; i ++ )
		{
			output[i] = input[i] + input[i+1];
		}
		System.out.println(Arrays.toString(output));
        */
		
		/*
		int[][] xy = new int[2][2];
		int[][] XY = {{1,1},{1,2},{2,1},{2,2}};
		int[][][] arr = new int[2][3][4];  //多维数组，最小的维数其实是数组。二维的，是数组里面还有数组。
		                                   // {{{1,2,3,4},{2,2,3,4},{3,2,3,4}},{{4,2,3,4},{5,2,3,4},{6,2,3,4}}} 每组四个，三组一个，一共两个。
		
		for (int i = 0 ; i < XY.length ; i ++)
		{
			for (int j = 0 ; j < XY[i].length ; j ++)
			{
				System.out.println(XY[i][j] + " ");
			}
		}
		*/
	    }

}
