package theoryclass.week1_4;

import java.util.Scanner;
public class week3 {
  public static void main(String[] args) {
	  
	  Scanner sc1 = new Scanner(System.in);
	   System.out.println ("请输入价格 : ");
	  double price = sc1.nextDouble();
	  
	  Scanner sc2 = new Scanner(System.in);
	   System.out.println("请输入数量 ：");
	   int number = sc2.nextInt();
	  
	  double answer = price * number;
	  
	  System.out.println("总价格为 ：" + answer);
	  
	  
  }
}