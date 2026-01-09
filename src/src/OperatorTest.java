package src;

public class OperatorTest {
public static void main(String[] args) {
	int a=10;
	int b=23;
	int c=36;
	System.out.println(a+=3);
	System.out.println(a++ +1);
	System.out.println(++a +1);
	System.out.println(a/=2);
	System.out.println(a==7 && b==23 && c==36);
	System.out.println(a==7 || b==20);
	System.out.println(!(a==7 && b==23));
	System.out.println(!(a==6 || b==3));
	System.out.println(a==7);
	System.out.println(a!=7);
	System.out.println(a<=7);
}
}
