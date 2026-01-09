package src;

public class Typecasting {
public static void main(String[] args) {
//	Typecasting:
//		1. Implicit typecasting(Auto-casting)
//		char ->byte-> int-> short-> long->float->double
//		
//		2. Explicit Typecasting(by force casting):
//			double-> float-> long->int-> byte-> char
//			syntax:
//				data_type variablename= (datatype)value;
//		
	byte k= 123;
	short p= k;// auto-casting
	System.out.println(p);
	double d= 2039.18222920;
	int v= (int)d;
	System.out.println(v);
	byte n= (byte)d;
	System.out.println(n);
	int a=(int)10.5;
	System.out.println(a);
	float x= 10.5f;
	int y=(int) x;
	System.out.println(y);
		
	}
}

