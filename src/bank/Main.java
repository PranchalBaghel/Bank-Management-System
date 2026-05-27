package bank;

import bank.controller.BankController;
import bank.dao.BankDao;
import bank.views.BankView;

public class Main {
public static void main(String[] args) {
	BankView bv = new BankView();
	BankDao bd = new BankDao();
	BankController controller = new BankController(bd,bv);
	controller.run();
	
}
}
