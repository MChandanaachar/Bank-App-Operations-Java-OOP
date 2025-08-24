package com.kodnest.oop.intro;

public class SavingsAccount extends BankAccount {
private double interestRate;

	public SavingsAccount(int balance,double interestRate) {
		super(balance);
		this.interestRate=interestRate;
		// TODO Auto-generated constructor stub
	}

	public void addInterest() {
		int interest=(int)(balance*interestRate/100);
		balance+=interest;
		System.out.println("interest added: "+interest+" and balance: "+balance);
	}
	
	@Override
	public void withDraw(int amount) {
		if(balance-amount<0) {//not contain -ve balance
			System.out.println("cannot withdraw insufficient balance");
		}else {
			super.withDraw(amount);
		}
	}
}


