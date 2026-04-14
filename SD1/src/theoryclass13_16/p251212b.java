package theoryclass13_16;
import java.util.Date;
import java.util.Scanner;

public class p251212b {

	public static void main(String[] args) {
		Account act0 = new Account();
		System.out.println(act0.getId());
		System.out.println(act0.getBalance());
		System.out.println(act0.getAnnualInterestRate());
		System.out.println(act0.getDate());
		System.out.println(act0.getMonthlyInterestRate());
		Account act1 = new Account(001,10000,4,new Date());
		System.out.println(act1.getId());
		System.out.println(act1.getBalance());
		System.out.println(act1.getAnnualInterestRate());
		System.out.println(act1.getDate());
		System.out.println(act1.getMonthlyInterestRate());

	}

}
