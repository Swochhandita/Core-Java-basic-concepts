package src.oops;

public class ComplexTest {
public static void main(String[] args) {
	Complex c1= new Complex();
	Complex c2= new Complex();
	Complex resultadd = new Complex();
	Complex resultdiff = new Complex();
	Complex resultproduct = new Complex();
	c1.i=2;
	c1.r=3;
	c2.i=4;
	c2.r=13;
	resultadd.r= c1.r+c2.r;
	resultadd.i= c2.i+c2.i;
	String sum= resultadd.r+(resultadd.i+"i");
	resultdiff.r= c1.r-c2.r;
	resultdiff.i= c2.i-c2.i;
	String difference= resultdiff.r+(resultdiff.i+"i");
	resultproduct.r= c1.r*c2.r;
	resultproduct.i= c2.i*c2.i;
	String product= resultproduct.r+(resultproduct.i+"i");
	
	
	
	
}
}
