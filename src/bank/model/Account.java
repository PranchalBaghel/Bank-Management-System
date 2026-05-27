package bank.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Account {
	
private int AccountId;
private String AccountNumber;
private String AccountHolder;
private String AccountType;
private double balance;
private String PhoneNo;
private String email;

public Account(String accountNumber, String accountHolder, String accountType, double balance, String phoneNo,
		String email) {
	super();
	AccountNumber = accountNumber;
	AccountHolder = accountHolder;
	AccountType = accountType;
	this.balance = balance;
	PhoneNo = phoneNo;
	this.email = email;
}

public Account(String accountNumber, double balance) {
	super();
	AccountNumber = accountNumber;
	this.balance = balance;
}


}
