package src.methodoverriding;

public class CentralTest {
public static void main(String[] args) {
	// static or early binding of objects
	NabilBank nb= new NabilBank();
	nb.getBankName();
	nb.getInterestRate();
	NMBBank nmb= new NMBBank();
	nmb.getBankName();
	nmb.getInterestRate();
	
	//up-casting(we can place object of child in parent class)
	Centralbank bank= new PrabhuBank();// reference is parent class but object is still of child class
	CentralTest t= new CentralTest();
	t.printBankInfo(bank);
}

// late or dynamic binding of object
//runtime polymorphism(Up-casting is done for this)
void printBankInfo(Centralbank bank) {
	bank.getBankName();
	bank.getInterestRate();
}
}
