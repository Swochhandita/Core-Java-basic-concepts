package src.methodoverriding;

public class NabilBank extends Centralbank{
@Override
void getBankName() {
	System.out.println("Nabil Bank");
}
@Override
	void getInterestRate() {
		System.out.println("12%");
	}
}
