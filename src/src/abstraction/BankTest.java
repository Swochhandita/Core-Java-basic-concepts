package src.abstraction;

public class BankTest {
public static void main(String[] args) {
	Centralbank bank = new NabilBank();// up-casting
	bank.getBankName();
	bank.getInterestRate();
	
	UserService us= new UserServiceImpl();
	us.addUser();
	us.deleteUser();
	us.print();
//	CommonService cs= new UserServiceImpl();
//	cs.print();
}
}
