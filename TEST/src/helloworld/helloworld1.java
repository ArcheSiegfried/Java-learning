package helloworld;

public class helloworld1 {

	public static void main(String[] args) {
				   
		        Scanner scan = new Scanner(System.in);
		        int min = scan.nextInt();
		        int max = scan.nextInt();
		        
		        for (int i = 0; i< 10; i++) {
		            countUpOrDown(min, max, false);
		        }
		        
		        scan.close();

		    }

		    static void countUpOrDown(int minValue, int maxValue, boolean up) {
		        for (int i = minValue; i <= maxValue; i++) {
		            if (up) {
		                System.out.print(i + " ");
		            } else {
		                System.out.print(maxValue - i + " ");
		            }
		            //System.out.print((up ? i : (maxValue - 1 - i)) + " ");

		        }
		    }
		

	}


