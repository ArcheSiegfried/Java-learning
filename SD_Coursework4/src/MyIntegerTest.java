
public class MyIntegerTest {

	public static void main(String[] args) {
		MyInteger a = new MyInteger(10);
		MyInteger b = new MyInteger(13);
		MyInteger c = new MyInteger(10);//test same value with a but different instance
		
		char[] charArray1 = {'1','2','3'};
		String string1 = "321";
		
		System.out.println("the value of a is " + a.getValue()); // test getValue
		System.out.println("the value of b is " + b.getValue());
		System.out.println("the value of c is " + c.getValue());
		System.out.println();

		System.out.println("Is b a even number? " + b.isEven()); // test instance method isEven()
		System.out.println("Is b a odd number? " + b.isOdd()); // test instance method isOdd()
		System.out.println("Is b a prime number? " + b.isPrime()); // test instance method isPrime()
		System.out.println();
		
		System.out.println("Is 10 a even number? " + MyInteger.isEven(10));//test static isEven(int value)
		System.out.println("Is 10 a odd number? " + MyInteger.isOdd(10));//test static isOdd(int value)
		System.out.println("Is 10 a prime number? " + MyInteger.isPrime(10));//test static isPrime(int value)
		System.out.println("Is 2 a prime number? " + MyInteger.isPrime(2));//test static isPrime(int value) with special integer
		System.out.println();
		
		System.out.println("Is a an even number? " + MyInteger.isEven(a)); // test static isEven(MyInteger)
		System.out.println("Is a an odd number? " + MyInteger.isOdd(a)); // test static isOdd(MyInteger)
		System.out.println("Is a a prime number? " + MyInteger.isPrime(a)); // test static isPrime(MyInteger)
		System.out.println();

		System.out.println("Is a equals 100? " + a.equals(100));//test equals(int value)
		System.out.println("Is a equals b? " + a.equals(b));//test equals(MyInteger)
		System.out.println("Is a equals c? " + a.equals(c)); //test same value but different instance
		System.out.println();
		
		System.out.print("the char array is "); // test parseInt(char[])
		for (int i = 0 ; i < charArray1.length ; i ++) {
			System.out.print(charArray1[i] + " ");
		}
		System.out.println(", after the transform the value is " + MyInteger.parseInt(charArray1));
		System.out.println();
		
		System.out.print("the string is " + string1); //test parseInt(String)
		System.out.print(", after the transform the value is " + MyInteger.parseInt(string1));
		System.out.println();
	}
}
