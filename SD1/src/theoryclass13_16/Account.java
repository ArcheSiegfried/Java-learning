package theoryclass13_16;
import java.util.Date;

public class Account {
	private int id;
	private double balance;
	private double annualInterestRate;
	private Date dateCreated;
	
	public Account(int id,double balance,double annualIntersetRate,Date dateCreated) {
		setId(id);
		setBalance(balance);
		setAnnualInterestRate(annualIntersetRate);
		setDateCreated(dateCreated);
	}
	
	public Account() {
		this.id = 0;
		this.balance = 0;
		this.annualInterestRate = 0;
		this.dateCreated = new Date();
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
		
	public void setAnnualInterestRate(double annualInterestRate) {
		this.annualInterestRate = annualInterestRate;
	}
	
	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}
	
	/*
	 * getMonthlyInterestRate()：返回每月的利率。
withdraw(double amount)：提现指定金额。
deposit(double amount)：存入指定金额。
	 */
	
	public double getMonthlyInterestRate() {
		return (annualInterestRate/12);
	}
	
	public void withdraw(double amount) {
		balance -= amount;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public int getId() {
		return id;
	}
	
	public double getAnnualInterestRate() {
		return annualInterestRate;
	}
	
	public Date getDate() {
		return dateCreated;
	}
	

}
