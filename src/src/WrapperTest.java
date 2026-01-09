package src;

public class WrapperTest {
public static void main(String[] args) {
	/* Every primitive datatypes has their respective class in java is known as Wrapper class. Wrapper class
	 * consists of the methods so that it will be easier for programmer for using the methods which are already
	 * inside it.
	 */
	int a =500;// here a is just a variable.
	Integer k= 900;// here the k is a class of integer so when we write k. then we can get many methods.
	//auto-boxing= converting primitive types into wrapper type
	int p= 1234;
	Integer m= p;//auto-boxing.
	//auto-unboxing= converting wrapper types into primitive type
	Double v= 3453.34333;
	double b= v;//auto-unboxing
	 //	For converting the decimal numbers into binary
	System.out.println(Integer.toBinaryString(93929));
	System.out.println(Integer.toString(300));
	float c= 10.5f;
	Float z= 668.7f;
	System.out.println(Integer.toOctalString(1282));
	
	
	
	
	
}
}
