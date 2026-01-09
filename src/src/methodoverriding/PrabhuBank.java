package src.methodoverriding;

public class PrabhuBank extends Centralbank{
@Override
void getBankName() {

	System.out.println("Prabhu Bank");
	
}
@Override
	void getInterestRate() {
		System.out.println("10%");
	}
}
