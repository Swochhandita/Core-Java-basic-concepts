package src.methodoverriding;

public class NMBBank extends Centralbank {
@Override
void getBankName() {
	System.out.println("NMB Bank");
}

@Override
	void getInterestRate() {
	System.out.println("15%");
	}
}
