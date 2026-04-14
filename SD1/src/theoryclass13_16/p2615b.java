package theoryclass13_16;
import java.util.Scanner;

public class p2615b {
	    public static int bin2Dec(String binaryString) {
	        if (binaryString == null || binaryString.length() == 0) {
	            throw new NumberFormatException("Empty string");
	        }

	        int result = 0;
	        for (int i = 0; i < binaryString.length(); i++) {
	            char c = binaryString.charAt(i);
	            if (c != '0' && c != '1') {
	                throw new NumberFormatException("Not binary: " + binaryString);
	            }
	            result = result * 2 + (c - '0');
	        }
	        return result;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a binary string: ");
	        String s = sc.nextLine().trim();

	        try {
	            int dec = bin2Dec(s);
	            System.out.println("Decimal: " + dec);
	        } catch (NumberFormatException e) {
	            System.out.println("Not a binary string.");
	        }

	        sc.close();
	    }
	}


