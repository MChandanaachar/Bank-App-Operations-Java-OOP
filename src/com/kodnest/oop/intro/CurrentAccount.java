package com.kodnest.oop.intro;

public class CurrentAccount extends BankAccount {
private int overDraftLimit;
public CurrentAccount(int balance, int overDraftLimit) {
	super(balance);
	this.overDraftLimit=overDraftLimit;
}
@Override
public void withDraw(int amount) {
	if(balance-amount<-overDraftLimit) {//can have negative amount but for atht also there is a limit like -500 is limit we cant go less than that
		System.out.println("overdraft exceeded");
	}else {
		balance-=amount;
		System.out.println("withdraw:"+amount+" and balance: "+balance);
	}
}
}
