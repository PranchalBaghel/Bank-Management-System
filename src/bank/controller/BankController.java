package bank.controller;

import bank.dao.BankDao;
import bank.model.Account;
import bank.views.BankView;

public class BankController {
	
private BankDao model;
private BankView view;

public BankController(BankDao model, BankView view) {
    this.model = model;
	this.view = view;
}

public void run() {
	while(true) {
		int choice = view.ShowMenu();
		switch(choice) {
		case 1 :{
			String Accnum = view.getAccountNumber();
			String AccHolder = view.getAccountHolder();
			String AccType = view.getAccountType();
			double balance = view.getAccountBalance();
			String PhoneNo = view.getPhoneNo();
			String Email = view.getEmail();
			
			Account a = new Account(Accnum, AccHolder, AccType, balance, PhoneNo, Email);
		    model.insert(a);
		}
		break;
		
		case 2 :
		{
			double balance = view.getAccountBalance();
			String Accnum = view.getAccountNumber();
			Account a = new Account(Accnum,balance);
			model.deposit(a);
		}
		break;	
			
		case 3 :{
			double balance = view.getAccountBalance();
			String Accnum = view.getAccountNumber();
			model.withdraw(balance, Accnum);
		}
		break;
		
		case 4:{
			String Accnum = view.getAccountNumber();
			Account a = model.ViewAccountDetails(Accnum);
			if(a!=null) {
				System.out.println(a);
			}else {
				System.out.println("Account not found");
			}
		}
		break;
		
		case 5:{
			double balance = view.getAccountBalance();
			String senderAcc = view.getSenderAccount();
			String receiverAcc = view.getReceiverAccount();
			model.TransferMoney(balance, senderAcc, receiverAcc);
		}
		break;
		
		case 6:{
			String Accnum = view.getAccountNumber();
			model.checkBalance(Accnum);
		}
		break;
		
		case 7:{
			model.viewAll();
		}
		break;
		
		case 8:{
			String Accnum = view.getAccountNumber();
			model.delete(Accnum);
		}
		break;
		
		case 9:
			System.out.println("Exited");
			return;
		
		default:
			System.out.println("Invalid choice");
		break;
	}
}

}
}
