package bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import bank.model.Account;

public class BankDao {
   //create account   
   public void insert(Account a ) {
	   try {
	    Connection con = DButil.makeConnection();
		PreparedStatement pst = con.prepareStatement("insert into account(AccountNumber,AccountHolder,AccountType,balance,PhoneNo,email) values(?,?,?,?,?,?)");
		pst.setString(1, a.getAccountNumber());
		pst.setString(2, a.getAccountHolder());
		pst.setString(3, a.getAccountType());
		pst.setDouble(4, a.getBalance());
		pst.setString(5, a.getPhoneNo());
		pst.setString(6, a.getEmail());
		
		int i = pst.executeUpdate();
		
		if(i>0) {
			System.out.println("Account created Successfully..");
		}
		else {
			System.out.println("Failed");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   //deposit amount
   
   public void deposit(Account a) {
	  
	   try {
	    Connection con = DButil.makeConnection();
		con.setAutoCommit(false);
		
		PreparedStatement pst = con.prepareStatement("update account set balance = balance + ? where AccountNumber = ?");
		pst.setDouble(1, a.getBalance());
		pst.setString(2, a.getAccountNumber());
		
		int i = pst.executeUpdate();
		
		if(i>0) {
			con.commit();
			System.out.println("Amount Deposit");
		}
		else {
			con.rollback();
			System.out.println("Account not found");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   
   //withdraw Amount
   
   public void withdraw(double amount ,String accountno ) {
		  
	   try {
	    Connection con = DButil.makeConnection();
		con.setAutoCommit(false);
		
		PreparedStatement pst = con.prepareStatement("update account set balance = balance - ? where AccountNumber = ? and balance >= ?");
		pst.setDouble(1, amount);
		pst.setString(2, accountno);
		pst.setDouble(3, amount);
		
		int i = pst.executeUpdate();
		
		if(i>0) {
			con.commit();
			System.out.println("Amount Withdraw");
		}
		else {
			con.rollback();
			System.out.println("Insufficient balance or account not found");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   // view Account Details 
   public Account ViewAccountDetails(String accountno) {
	   Account a = null;
	   try {
	    Connection con = DButil.makeConnection();

		PreparedStatement pst = con.prepareStatement("select * from account where AccountNumber = ?");
		pst.setString(1, accountno);
		
		ResultSet rs = pst.executeQuery();
		
		if(rs.next()) {
			a = new Account(rs.getInt("AccountId") , rs.getString("AccountNumber") , rs.getString("AccountHolder") , rs.getString("AccountType") , rs.getDouble("balance"), rs.getString("PhoneNo") , rs.getString("Email"));
			//System.out.println("Current balance : " + rs.getDouble("balance"));
		}
		else {
			System.out.println("Account not found");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
	   return a;
   }
   
   //transfer money
   public void TransferMoney(double amount ,String senderAcc , String receiverAcc) {
		  
	   try {
	    Connection con = DButil.makeConnection();
		con.setAutoCommit(false);
		
		PreparedStatement pst = con.prepareStatement("update account set balance = balance - ? where AccountNumber = ? and balance >= ?");
		pst.setDouble(1, amount);
		pst.setString(2, senderAcc);
		pst.setDouble(3, amount);
		
		int withdraw = pst.executeUpdate();
		
		if(withdraw >0) {
			PreparedStatement pst1 = con.prepareStatement("update account set balance = balance + ? where AccountNumber = ?");
			pst1.setDouble(1, amount);
			pst1.setString(2, receiverAcc);
		
			int deposit = pst1.executeUpdate();
			
			if(deposit >0) {
				con.commit();
				System.out.println("Money Transfer");
			}
			else {
				con.rollback();
				System.out.println("Receiver account not found");
			}
		}
		else {
			con.rollback();
			System.out.println("Insufficient balance");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   //check balance
   
   public void checkBalance(String accountno ) {
		  
	   try {
	    Connection con = DButil.makeConnection();
		
		PreparedStatement pst = con.prepareStatement("select balance from account where AccountNumber = ?");
		pst.setString(1, accountno);
		
		ResultSet rs = pst.executeQuery();
		
		if(rs.next()) {
			System.out.println("Balance : " +rs.getDouble("balance"));
		}
		else {
			System.out.println("Insufficient balance or account not found");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   //view all account
   
   public void viewAll() {
		  
	   try {
	    Connection con = DButil.makeConnection();
		
		PreparedStatement pst = con.prepareStatement("select * from account");
		
		ResultSet rs = pst.executeQuery();
		while(rs.next()) {
			System.out.println("AccountId : " + rs.getInt("AccountId") + "\t" +
					" AccountNumber : " +rs.getString("AccountNumber") +"\t" +
					" AccountHolder : " +rs.getString("AccountHolder") +"\t" +
					" AccountType : " +rs.getString("AccountType")+"\t" +
					" Balance : " + rs.getDouble("balance")+"\t" +
					" PhoneNo : " +rs.getString("PhoneNo")+"\t" +
					" Email : " +rs.getString("Email"));
			
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
   }
   
   //delete account 
   
   public void delete(String accountno) {
		  
	   try {
	    Connection con = DButil.makeConnection();
		con.setAutoCommit(false);
		
		PreparedStatement pst = con.prepareStatement("delete from account where AccountNumber = ?");
	    pst.setString(1, accountno);
		
		int i = pst.executeUpdate();
		
		if(i>0) {
			con.commit();
			System.out.println("Account Deleted");
		}
		else {
			con.rollback();
			System.out.println("Account not found");
		}
	} catch (SQLException e) {
	    e.printStackTrace();
	}   
	   
   }
   
   
}
