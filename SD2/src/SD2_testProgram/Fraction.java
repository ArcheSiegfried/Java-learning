package SD2_testProgram;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Fraction {
    private int numerator;
    private int denominator;
    
    public Fraction(int num, int den) {
        numerator = num;
        denominator = den;
    }
    
    public Fraction(int num) {
        numerator = num;
        denominator = 1;
    }
    
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }
    
    public int getNumerator() {
        return numerator;
    }
    
    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }
    
    public int getDenominator() {
        return denominator;
    }
    
    public String toString() {
    	if (denominator < 0) {
    		return "-" + numerator + "/" + denominator*(-1);   //excer1
    	}
    	else {
        	return numerator + "/" + denominator;
    	}
    }
    
    private static int gcd(int m, int n) {
        int a = m;
        int b = n;
        int remainder;
        while (b != 0) {
            remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
    
    private static void gcd2(int m, int n) {  //excer2
    	int a = m;
    	int b = n;
    	ArrayList<Integer> divisors = new ArrayList<>();
    	if (a >= b) {
    		for (int i = 1 ; i <= Math.sqrt(a) ; i ++) {
    			if (a % i == 0) {
    				if (b % i == 0) {
    					divisors.add(i);
    				}
    			}
    			if (a % (a/i) == 0) {
    				if (b % (a/i) == 0) {
    					divisors.add(a/i);
    				}
    			}
    		}
    	}
    	else {
    		for (int j = 1 ; j <= Math.sqrt(b) ; j ++) {
    			if (b % j == 0) {
    				if (a % j == 0) {
    					divisors.add(j);
    				}
    			}
    			if (b % (b/j) == 0) {
    				if (a % (b/j) == 0) {
    					divisors.add((b/j));
    				}
    			}
    		}
    	}
    	int gcd = Collections.max(divisors);
    	System.out.println(divisors);
    	System.out.println(gcd);
    }
    
    private void simplify() {
        int g = gcd(numerator,denominator);
        numerator = numerator/g;
        denominator = denominator/g;
    }
    
    public Fraction multiply(Fraction f) {
        int num = this.numerator * f.getNumerator();
        int den = this.denominator * f.getDenominator();
        Fraction g = new Fraction(num,den);
        g.simplify();
        return g;
    }
    
    public Fraction multiply(int b) { //excer4
    	Fraction B = new Fraction(b,b);
        int num = this.numerator * B.getNumerator();
        int den = this.denominator * 1;
        Fraction g = new Fraction(num,den);
        g.simplify();
        return g;
    }
    
    public Fraction add(Fraction f) {
        int num = this.numerator * f.getDenominator() + f.getNumerator() * this.denominator;
        int den = this.denominator * f.getDenominator();
        Fraction g = new Fraction(num,den);
        g.simplify();
        return g;
    }
    
    public Fraction add(int a) {  //excer4
    	Fraction A = new Fraction(a,a);
        int num = this.numerator * A.getDenominator() + A.getNumerator() * this.denominator;
        int den = this.denominator * A.getDenominator();
        Fraction g = new Fraction(num,den);
        g.simplify();
        return g;
    }
    
    public static Fraction parseString2Fraction(String str) {
    	int numerator = 0;
		int denominator = 0;
		
    	String fractions[] = str.split("/");
    	if (fractions.length != 2) {
    		throw new IllegalArgumentException("Invalid input : doesn't hava only one '/' !!!");
    	}
    	
    	try {
    		numerator = Integer.parseInt(fractions[0]);
    		denominator = Integer.parseInt(fractions[1]);
    		
    	}
    	catch (NumberFormatException e) {
    		System.out.println("input must be numbers!!");
    		return null;
    	}
    	return new Fraction(numerator,denominator);
    }
    
    public static Fraction parseString2Fraction_2(String str) { //excer5  111111111
        int numerator = 0;
        int denominator = 0;

        // 1. 先尝试处理分数格式（包含 "/"）
        if (str.contains("/")) {
            String[] fractions = str.split("/");
            
            // 校验格式：必须有且仅有一个 "/"，且前后不能为空
            if (fractions.length != 2 || fractions[0].trim().isEmpty() || fractions[1].trim().isEmpty()) {
                throw new IllegalArgumentException("格式错误：必须为 '数字/数字' (例如 5/2)");
            }

            try {
                numerator = Integer.parseInt(fractions[0].trim());
                denominator = Integer.parseInt(fractions[1].trim());
                
                if (denominator == 0) {
                    throw new ArithmeticException("分母不能为零！");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("错误：分数中的分子或分母不是有效的整数！");
            }
        } 
        // 2. 如果没有 "/"，尝试将其作为纯整数处理
        else {
            try {
                numerator = Integer.parseInt(str.trim());
                denominator = 1; // 自动补齐为 整数/1
                System.out.println("检测到纯整数，自动补全分母为 1");
            } catch (NumberFormatException e) {
                // 如果既没有 "/"，又不是整数（比如是 "abc" 或 "1.2"）
                throw new IllegalArgumentException("无效输入：'" + str + "' 既不是整数也不是有效的分数格式！");
            }
        }

        // 最终打印结果
        System.out.println("解析结果为: " + numerator + "/" + denominator);
        
        return new Fraction(numerator, denominator);
    }
    
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1,4);
        Fraction f2 = new Fraction(1,-4);
        System.out.println(f2);
        Fraction.gcd2(18,36);
        System.out.println(f1.add(1));
        System.out.println(f1.multiply(2));
        System.out.println(Fraction.parseString2Fraction_2("-7"));
    }
}
