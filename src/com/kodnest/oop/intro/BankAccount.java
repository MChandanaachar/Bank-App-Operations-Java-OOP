package com.kodnest.oop.intro;

public class BankAccount {
private int accountNumber;
int balance;

public BankAccount(int balance) {
	this.balance=balance;
}
public void setAccountNumber(int accountNumber) {
	this.accountNumber=accountNumber;
}
public int getAccountNumber() {
	return accountNumber;
}
void deposite(int amount) {
	balance=balance+amount;
	System.out.println("deposited amount:"+amount);
	System.out.println("Total balance: "+balance);
}
void withDraw(int amount) {
	if(balance>amount) {
		balance=balance-amount;
		System.out.println("withdrawed amount:"+amount+" |  remaining balance: "+balance);
	}else {
		System.out.println("insufficient balance");
	}
}
 void checkBalance() {
		System.out.println("balance checked successfully: "+balance);
	}


}



