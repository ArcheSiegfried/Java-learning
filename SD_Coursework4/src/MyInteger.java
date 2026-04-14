
public class MyInteger {
	 private int value;

	    public MyInteger(int value) { //constructor with parameter
	        this.value = value;
	    }

	    public int getValue() {//getter method
	        return value;
	    }
	    
	    public boolean isEven() { //instance method isEven()
	    	return value % 2 == 0;
	    }
	    
	    public boolean isOdd() { //instance method isOdd()
	    	return value % 2 != 0;
	    }
	    
	    public boolean isPrime() { //instance method isPrime()
	    	if (value <= 1) return false;
	    	if (value == 2) return true;
	    	if (value % 2 == 0) return false;
	    	
	    	for (int i = 3 ; i * i <= value ; i += 2) { // negetive number, 0,1,2 are judged
	    		if (value % i == 0) return false;
	    	}
	    	return true; // if the before for loop can be fully execute, value must be prime value,because value don't have any divisor
	    }

	    public static boolean isEven(int a) { //static method isEven(int)
	        return a % 2 == 0;
	    }

	    public static boolean isOdd(int a) { //static method isOdd(int)
	        return a % 2 != 0;
	    }

	    public static boolean isPrime(int a) { //static method isPrime(int)
	    	if (a <= 1) return false;
	    	if (a == 2) return true;
	    	if (a % 2 == 0) return false;
	    	
	    	for (int i = 3 ; i * i <= a ; i += 2) { // negetive number, 0,1,2 are judged
	    		if (a % i == 0) return false;
	    	}
	    	return true; // if the before for loop can be fully execute, value must be prime value,because value don't have any divisor
	    }
	    
	    public static boolean isEven(MyInteger in) { //static method isEven(MyInteger)
	    	return (in != null) && (isEven(in.getValue()));
	    }
	    
	    public static boolean isOdd(MyInteger in) { //static method isOdd(MyInteger)
	    	return (in != null) && isOdd(in.getValue());
	    }
	    
	    public static boolean isPrime(MyInteger in) { //static method isPrime(MyInteger)
	    	
	    	return (in != null) && isPrime(in.getValue());
	    }
	    
	    public boolean equals(int value) {
	    	return this.value == value;
	    }
	    
	    public boolean equals(MyInteger in) {
	    	return (in != null) && (in.value == this.value); //can protect the program if the input is null
	    }
	    
	    public static int parseInt(char[] ch) {
	    	int ans = 0;
	    	for (int i = 0 ; i < ch.length ; i ++) {
	    		ans = (ans * 10 + (ch[i] - '0')); //put the char's ASCII code minus 0's ASCII code to get the real value.Then translate it into integer. 
	    	}
	    	return ans;
	    }
	    
	    public static int parseInt(String str) {
	    	int ans = 0;
	    	for (int j = 0 ; j < str.length() ; j ++) {
	    		ans = (ans * 10 + (str.charAt(j) - '0'));//put the char's ASCII code minus 0's ASCII code to get the real value.Then translate it into integer. 
	    	}
	    	return ans;
	    }
	    

}
