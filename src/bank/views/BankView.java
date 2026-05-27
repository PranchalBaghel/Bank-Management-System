package bank.views;

import java.util.Scanner;

public class BankView {
private static Scanner sc = new Scanner(System.in);

public int ShowMenu() {
	System.out.println();
	System.out.println("------ Bank Management System -------");
	System.out.println();
	System.out.println("Enter 1 for Create Account");
	System.out.println("Enter 2 for Deposit amount");
	System.out.println("Enter 3 for Withdraw amount");
	System.out.println("Enter 4 for View Account Details ");
	System.out.println("Enter 5 for Transfer money");
	System.out.println("Enter 6 for check balance");
	System.out.println("Enter 7 for View all Account");
	System.out.println("Enter 8 for Delete Account");
	System.out.println("Enter 9 for Exit ");
	
	System.out.println("Enter your Choice : ");
	return sc.nextInt();
}

public int getAccountId() {
	System.out.println("Enter Account Id : ");
	return sc.nextInt();
}

public String getAccountNumber() {
	sc.nextLine();
	System.out.println("Enter your Account Number : ");
	return sc.nextLine();
}

public String getAccountHolder() {
	System.out.println("Enter your Account HolderName : ");
	return sc.nextLine();
}

public String getAccountType() {
	System.out.println("Enter your Account Type : ");
	return sc.nextLine();
}

public double getAccountBalance() {
	System.out.println("Enter your Balance : ");
	return sc.nextDouble();
}

public String getPhoneNo() {
	sc.nextLine();
	System.out.println("Enter your Phone Number : ");
	return sc.nextLine();
}

public String getEmail() {
	System.out.println("Enter your Email : ");
	return sc.nextLine();
}
 
public String getSenderAccount() {          //for transfer money taaki confusion dur ho accountnumber me
	sc.nextLine();
	System.out.println("Enter sender Account Number : ");
	return sc.nextLine();
}

public String getReceiverAccount() {
	System.out.println("Enter receiver Account Number : ");
	return sc.nextLine();
}
}
