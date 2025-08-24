package com.kodnest.oop.intro;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
BankAccount ba=new BankAccount(1000);

ba.setAccountNumber(1234);
System.out.println("Account number: "+ba.getAccountNumber());
ba.checkBalance();
ba.withDraw(100);
ba.deposite(200);//this performed based on bankAccount class basic info


SavingsAccount sa=new SavingsAccount(500, 4);
	sa.addInterest();
	sa.withDraw(600); //it is exceed the balance so cant overdraft in savings account
	
	
CurrentAccount ca=new CurrentAccount(100, 500);
	ca.withDraw(400);//is i give i can fetch 100 from balance and 400 from overdraft limit 
	ca.withDraw(700);//if i give this it will exceed the overdraftlimit
	
	
//	polymorphism checking
	BankAccount savings=new SavingsAccount(2000,5);
	savings.deposite(500);
	savings.withDraw(1000);
	((SavingsAccount) savings).addInterest();//typecast to access extra methods performing polymorphism
//	
BankAccount current=new CurrentAccount(1000,500);
current.withDraw(1200); //allow (bcz within draft)
current.withDraw(500);//exceed
	}
}
