package theoryclass.week9_12;

import java.util.Arrays;

public class t251117 {

	public static void main(String[] args) 
	{
		int z = 9;
        sub1(0);
         // int ans = square(z);
         //System.out.println(ans);
        int[] s1 = {1,2,3};
        int[] s2 = Arrays.copyOf(s1, s1.length);  //对数组在堆上直接复制内容，直接新建一个索引。
        String h = new String("jihaitao");
        String hh = h;
        System.out.println(h);
        hh = "jiji";
        System.out.println(h);
	}
	
	public static int[] sub1(int x)  //利用返回一个数组实现返回多个值
	{
		int y = 99;
		x = 10;
		int[] go = {x,y};
		return go;
		
	}
	
	public static String square(int x)
	{
        return "" + x * x;
        
	}

}
