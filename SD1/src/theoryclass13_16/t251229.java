package theoryclass13_16;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class t251229 {

	public static void main(String[] args) {
		
		ArrayList ar1 = new ArrayList(); 
		ArrayList<Integer> ar2 = new ArrayList<Integer>();
		ar1.add(1);
		ar1.add(0, 2);
		ar1.remove(0);
		//System.out.println(ar1.toString());
		String[] arr1 = {"dog","gou"};
		ArrayList<String> ar3 = new ArrayList<String>(Arrays.asList(arr1));
		//System.out.println(ar3);
		
		Integer[] arr2 = {9,4,5,0};
			ArrayList<Integer> ar4 = new ArrayList<Integer>(Arrays.asList(arr2));
			//System.out.println(Collections.max(ar4));
			
			 
			
		StackDemo stk = new StackDemo();
		for (int i = 0 ; i <= 5 ; i ++) {
			stk.push("" + i);
			System.out.println("we push" + stk.peek() + " ");
		}
		
		//System.out.println(stk.getSize());
		
		for (int j = 0 ; j <= 5 ; j ++) {
			//System.out.print(" " + stk.getIndexOf(j));
		}
		
	}

}
