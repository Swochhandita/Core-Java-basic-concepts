package src.methods;

import java.util.Scanner;

public class ATMcashwithdrawlogic {
//	ATM Cash Withdrawal Logic*
//
//	*Scenario*: Ask user for withdrawal amount and account balance. Print a message if:
//
//	* Amount exceeds balance.
//	* Amount is not a multiple of 100.
//	* Otherwise, allow transaction.

public static void main(String[] args) {
	withdraw();
}
static void withdraw() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the balance of the account=");
	int balance= sc.nextInt();
	System.out.println("Enter the withdrawal amount=");
	int withdrawamt= sc.nextInt();
	if(withdrawamt> balance) {
		System.out.println("Amount exceed balance");
	}else if(withdrawamt%100!=0) {
		System.out.println("Amount is not a multiple of 100");
	}else {
		System.out.println("Transaction allowed");
	}
}

}
