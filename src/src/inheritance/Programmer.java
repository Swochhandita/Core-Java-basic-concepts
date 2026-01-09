package src.inheritance;

public class Programmer extends Employee {
String prolang;
String project;
int bonus;

void print() {
	super.print();// (If the name of the methid in parent and child class is same then
	//               we use super the to differentiate between child and parent method.)
	
	System.out.println("Programming language="+ prolang);
	System.out.println("Project="+ project);
	System.out.println("Bonus="+ bonus);
}
}
