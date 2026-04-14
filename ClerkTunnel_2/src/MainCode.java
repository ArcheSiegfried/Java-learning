import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
public class MainCode {
	
	public static void main(String[] args) {
	   System.out.println("你复活在二号员工通道！！第一步干啥？");
       Scanner sc = new Scanner(System.in);
       String path,enermy3,yan;
       path = sc.nextLine();
       
       if (path.equals("刷卡过桥"))
       {
    	   System.out.println("是否封烟？  不封烟大概率被抽死！");
    	   Scanner sc_fengyan = new Scanner(System.in);
    	   yan = sc_fengyan.nextLine();
    	   if (yan.equals("封烟"))
    		   //准备开始生成出生点是否刷新的数据,八刷六，二员跟宿舍必刷，也就是除了玩家还剩5队，其中5队四队位置不确定，平均刷新在二员、
    		   //宿舍外的其余6个位置
    	     {
    		   
    	     }
    	   else
    	   {
    	   
    	   }
       }
       else
    	   if (path.equals("滑索过桥"))
    	   {
    		   int r3 = 
    				   ThreadLocalRandom.current().nextInt(101);
    		   if (r3 >50) System.out.println("撤离失败，被老太抽死了");
    		   else System.out.println("成功了！你进入了核心区，等着被挂和护一脚踢死吧！！");
    	   }
    	   else 
    		   //不走就一定被抽死，看看被谁抽死
    		   
    	   {
    		   int r4 =
    		     ThreadLocalRandom.current().nextInt(1,4);
    		   switch (r4) {
    		   case 1: 
    			   enermy3 = "中控沙地";break;
    		   case 2:
    			   enermy3 = "宿舍楼";break;
    		   case 3:
    			   enermy3 = "牢大";break;
    		   default:
    			   enermy3 = "? ";break;
    		                }
    		   System.out.println("撤离失败，被" + enermy3 + "抽死了");
    		   }
    		  
    	   }
}


